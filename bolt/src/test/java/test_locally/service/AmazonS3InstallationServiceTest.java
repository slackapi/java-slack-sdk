package test_locally.service;

import com.slack.api.bolt.model.builtin.DefaultBot;
import com.slack.api.bolt.model.builtin.DefaultInstaller;
import com.slack.api.bolt.service.builtin.AmazonS3InstallationService;
import org.junit.Test;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.core.sync.ResponseTransformer;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.*;

import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;

public class AmazonS3InstallationServiceTest {

    static S3Client setupMocks(S3Client s3) {
        when(s3.headBucket((HeadBucketRequest) notNull())).thenReturn(HeadBucketResponse.builder().build());
        when(s3.headObject((HeadObjectRequest) notNull())).thenReturn(HeadObjectResponse.builder().build());
        when(s3.getObject((GetObjectRequest) notNull(), (ResponseTransformer<GetObjectResponse, ResponseBytes<GetObjectResponse>>) notNull()))
                .thenReturn(ResponseBytes.fromByteArray(GetObjectResponse.builder().build(), "{}".getBytes(StandardCharsets.UTF_8)));
        when(s3.putObject((PutObjectRequest) notNull(), (RequestBody) notNull())).thenReturn(PutObjectResponse.builder().build());
        return s3;
    }

    @Test(expected = IllegalStateException.class)
    public void initializer_no_credentials() {
        S3Client s3 = setupMocks(mock(S3Client.class));
        AmazonS3InstallationService service = new AmazonS3InstallationService("test-bucket") {
            @Override
            protected AwsCredentials createCredentials(AwsCredentialsProvider provider) {
                return null;
            }

            @Override
            protected S3Client createS3Client() {
                return s3;
            }
        };
        service.initializer().accept(null);
    }

    @Test
    public void initializer() {
        AwsCredentials credentials = mock(AwsCredentials.class);
        when(credentials.accessKeyId()).thenReturn("valid key");
        S3Client s3 = setupMocks(mock(S3Client.class));

        AmazonS3InstallationService service = new AmazonS3InstallationService("test-bucket") {
            @Override
            protected AwsCredentials createCredentials(AwsCredentialsProvider provider) {
                return credentials;
            }

            @Override
            protected S3Client createS3Client() {
                return s3;
            }
        };
        service.initializer().accept(null);
    }

    @Test
    public void operations() throws Exception {
        AwsCredentials credentials = mock(AwsCredentials.class);
        when(credentials.accessKeyId()).thenReturn("valid key");
        S3Client s3 = setupMocks(mock(S3Client.class));

        AmazonS3InstallationService service = new AmazonS3InstallationService("test-bucket") {
            @Override
            protected AwsCredentials createCredentials(AwsCredentialsProvider provider) {
                return credentials;
            }

            @Override
            protected S3Client createS3Client() {
                return s3;
            }
        };
        service.initializer().accept(null);

        service.saveInstallerAndBot(new DefaultInstaller());
        service.deleteBot(new DefaultBot());
        service.deleteInstaller(new DefaultInstaller());
        service.findBot("E123", "T123");
        service.findInstaller("E123", "T123", "U123");
    }

    @Test
    public void operations_historical_data_enabled() throws Exception {
        AwsCredentials credentials = mock(AwsCredentials.class);
        when(credentials.accessKeyId()).thenReturn("valid key");
        S3Client s3 = setupMocks(mock(S3Client.class));

        AmazonS3InstallationService service = new AmazonS3InstallationService("test-bucket") {
            @Override
            protected AwsCredentials createCredentials(AwsCredentialsProvider provider) {
                return credentials;
            }

            @Override
            protected S3Client createS3Client() {
                return s3;
            }
        };
        service.setHistoricalDataEnabled(true);
        service.initializer().accept(null);

        service.saveInstallerAndBot(new DefaultInstaller());
        service.deleteBot(new DefaultBot());
        service.deleteInstaller(new DefaultInstaller());
        service.findBot("E123", "T123");
        service.findInstaller("E123", "T123", "U123");
    }

    @Test
    public void deleteAll_more_than_one_page() {
        List<String> keys = new ArrayList<>();
        for (int i = 0; i < 1500; i++) {
            keys.add(String.format("installer/E123-T123-U%04d", i));
        }
        S3Client s3 = mock(S3Client.class);
        when(s3.listObjectsV2Paginator((ListObjectsV2Request) notNull())).thenCallRealMethod();
        // Same as Amazon S3: at most 1,000 keys per ListObjectsV2 response
        when(s3.listObjectsV2((ListObjectsV2Request) notNull())).thenAnswer(invocation -> {
            ListObjectsV2Request request = invocation.getArgument(0);
            List<S3Object> matched = keys.stream()
                    .filter(key -> key.startsWith(request.prefix()))
                    .filter(key -> request.continuationToken() == null || key.compareTo(request.continuationToken()) > 0)
                    .map(key -> S3Object.builder().key(key).build())
                    .collect(Collectors.toList());
            boolean truncated = matched.size() > 1000;
            List<S3Object> page = truncated ? matched.subList(0, 1000) : matched;
            return ListObjectsV2Response.builder()
                    .contents(page)
                    .isTruncated(truncated)
                    .nextContinuationToken(truncated ? page.get(page.size() - 1).key() : null)
                    .build();
        });
        when(s3.deleteObject((DeleteObjectRequest) notNull())).thenAnswer(invocation -> {
            DeleteObjectRequest request = invocation.getArgument(0);
            keys.remove(request.key());
            return DeleteObjectResponse.builder().build();
        });

        AmazonS3InstallationService service = new AmazonS3InstallationService("test-bucket") {
            @Override
            protected S3Client createS3Client() {
                return s3;
            }
        };
        service.deleteAll("E123", "T123");

        assertEquals(Collections.emptyList(), keys);
    }

    static class MyService extends AmazonS3InstallationService {
        public MyService(String bucketName) {
            super(bucketName);
        }

        public S3Client s3() {
            return createS3Client();
        }
    }

    @Test
    public void s3() {
        MyService service = new MyService("test-bucket");
        try {
            S3Client s3 = service.s3();
            assertNotNull(s3);
        } catch (Exception ignored) {
        }
    }

    static AmazonS3InstallationService inMemoryService(Set<String> keys) {
        S3Client s3 = mock(S3Client.class);
        when(s3.listObjectsV2Paginator((ListObjectsV2Request) notNull())).thenCallRealMethod();
        when(s3.putObject((PutObjectRequest) notNull(), (RequestBody) notNull())).thenAnswer(invocation -> {
            keys.add(((PutObjectRequest) invocation.getArgument(0)).key());
            return PutObjectResponse.builder().build();
        });
        when(s3.listObjectsV2((ListObjectsV2Request) notNull())).thenAnswer(invocation -> {
            String prefix = ((ListObjectsV2Request) invocation.getArgument(0)).prefix();
            return ListObjectsV2Response.builder().contents(keys.stream()
                    .filter(key -> key.startsWith(prefix))
                    .map(key -> S3Object.builder().key(key).build())
                    .collect(Collectors.toList())).build();
        });
        when(s3.deleteObject((DeleteObjectRequest) notNull())).thenAnswer(invocation -> {
            keys.remove(((DeleteObjectRequest) invocation.getArgument(0)).key());
            return DeleteObjectResponse.builder().build();
        });
        return new AmazonS3InstallationService("test-bucket") {
            @Override
            protected S3Client createS3Client() {
                return s3;
            }
        };
    }

    static DefaultInstaller installer(String teamId, String userId) {
        DefaultInstaller installer = new DefaultInstaller();
        installer.setEnterpriseId("E123");
        installer.setTeamId(teamId);
        installer.setInstallerUserId(userId);
        installer.setInstalledAt(1700000000000L);
        return installer;
    }

    @Test
    public void deleteAll_does_not_delete_other_teams_with_the_same_prefix() throws Exception {
        Set<String> keys = new TreeSet<>();
        AmazonS3InstallationService service = inMemoryService(keys);
        service.saveInstallerAndBot(installer("T123", "U111"));
        service.saveInstallerAndBot(installer("T1234", "U222"));

        service.deleteAll("E123", "T123");

        Set<String> expected = new TreeSet<>();
        expected.add("bot/E123-T1234");
        expected.add("installer/E123-T1234-U222");
        assertEquals(expected, keys);
    }

    @Test
    public void deleteAll_does_not_delete_other_teams_with_the_same_prefix_historical_data() throws Exception {
        Set<String> keys = new TreeSet<>();
        AmazonS3InstallationService service = inMemoryService(keys);
        service.setHistoricalDataEnabled(true);
        service.saveInstallerAndBot(installer("T123", "U111"));
        service.saveInstallerAndBot(installer("T1234", "U222"));

        service.deleteAll("E123", "T123");

        Set<String> expected = new TreeSet<>();
        expected.add("bot/E123-T1234-1700000000000");
        expected.add("bot/E123-T1234-latest");
        expected.add("installer/E123-T1234-U222-1700000000000");
        expected.add("installer/E123-T1234-U222-latest");
        assertEquals(expected, keys);
    }

    @Test
    public void deleteAll_org_wide_installation_keeps_workspace_keys() throws Exception {
        Set<String> keys = new TreeSet<>();
        AmazonS3InstallationService service = inMemoryService(keys);
        service.saveInstallerAndBot(installer(null, "U333"));
        service.saveInstallerAndBot(installer("T123", "U111"));
        service.saveInstallerAndBot(installer("T1234", "U222"));
        assertTrue(keys.contains("installer/E123-none-U333"));
        assertTrue(keys.contains("bot/E123-none"));

        service.deleteAll("E123", null);

        Set<String> expected = new TreeSet<>();
        expected.add("bot/E123-T123");
        expected.add("bot/E123-T1234");
        expected.add("installer/E123-T123-U111");
        expected.add("installer/E123-T1234-U222");
        assertEquals(expected, keys);
    }

    @Test
    public void deleteAll_closes_s3_client() {
        S3Client s3 = mock(S3Client.class);
        when(s3.listObjectsV2Paginator((ListObjectsV2Request) notNull())).thenCallRealMethod();
        when(s3.listObjectsV2((ListObjectsV2Request) notNull())).thenReturn(ListObjectsV2Response.builder().build());
        AmazonS3InstallationService service = new AmazonS3InstallationService("test-bucket") {
            @Override
            protected S3Client createS3Client() {
                return s3;
            }
        };
        service.deleteAll("E123", "T123");
        verify(s3, times(1)).close();
    }

}
