package test_locally.service;

import com.slack.api.bolt.AppConfig;
import com.slack.api.bolt.model.Bot;
import com.slack.api.bolt.model.Installer;
import com.slack.api.bolt.model.builtin.DefaultBot;
import com.slack.api.bolt.model.builtin.DefaultInstaller;
import com.slack.api.bolt.service.builtin.FileInstallationService;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class FileInstallationServiceTest {

    public static void deleteFolder(File folder) {
        File[] files = folder.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory()) {
                    deleteFolder(f);
                } else {
                    f.delete();
                }
            }
        }
        folder.delete();
    }

    private static List<String> listFilenames(String dir) throws IOException {
        try (Stream<Path> paths = Files.walk(Paths.get(dir))) {
            return paths.filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .sorted()
                    .collect(Collectors.toList());
        }
    }

    @Before
    public void cleanup() {
        deleteFolder(new File("target/files"));
    }

    @Test
    public void initializer() {
        FileInstallationService service = new FileInstallationService(AppConfig.builder().build(), "target/files");
        service.initializer().accept(null);
    }

    @Test
    public void operations() throws Exception {
        FileInstallationService service = new FileInstallationService(AppConfig.builder().build(), "target/files");
        service.initializer().accept(null);

        Bot bot = new DefaultBot();
        bot.setEnterpriseId("E123");
        bot.setTeamId("T123");
        Installer installer = new DefaultInstaller() {
            @Override
            public Bot toBot() {
                return bot;
            }
        };
        installer.setEnterpriseId("E123");
        installer.setTeamId("T123");
        installer.setInstallerUserId("U123");

        service.saveInstallerAndBot(installer);

        service.findBot("E123", "T123");
        service.findInstaller("E123", "T123", "U123");

        service.deleteBot(bot);
        service.deleteInstaller(installer);
    }

    static class MyInstaller extends DefaultInstaller {
        Bot bot;

        MyInstaller(Bot bot) {
            this.bot = bot;
        }

        @Override
        public Bot toBot() {
            return bot;
        }
    }

    @Test
    public void grid_migration() throws Exception {
        FileInstallationService service = new FileInstallationService(AppConfig.builder().build(), "target/files");
        service.initializer().accept(null);

        Bot bot = new DefaultBot();
        bot.setTeamId("T123");
        Installer installer = new MyInstaller(bot);
        installer.setTeamId("T123");
        installer.setInstallerUserId("U123");

        service.saveInstallerAndBot(installer);

        service.findBot("E123", "T123");
        service.findInstaller("E123", "T123", "U123");

        service.deleteBot(bot);
        service.deleteInstaller(installer);
    }

    @Test
    public void operations_not_found() throws Exception {
        FileInstallationService service = new FileInstallationService(AppConfig.builder().build(), "target/files");
        service.initializer().accept(null);
        service.findBot("E234", "T234");
        service.findInstaller("E234", "T234", "U234");
    }

    @Test
    public void operations_historical_data() throws Exception {
        FileInstallationService service = new FileInstallationService(AppConfig.builder().build(), "target/files");
        service.setHistoricalDataEnabled(true);
        service.initializer().accept(null);

        Bot bot = new DefaultBot();
        bot.setEnterpriseId("E123");
        bot.setTeamId("T123");
        Installer installer = new DefaultInstaller() {
            @Override
            public Bot toBot() {
                return bot;
            }
        };
        installer.setEnterpriseId("E123");
        installer.setTeamId("T123");
        installer.setBotId("B123");
        installer.setInstallerUserId("U123");

        service.saveInstallerAndBot(installer);
        service.findBot("E123", "T123");
        service.findInstaller("E123", "T123", "U123");

        service.deleteBot(bot);
        service.deleteInstaller(installer);
    }

    @Test
    public void deleteAll() throws Exception {
        FileInstallationService service = new FileInstallationService(AppConfig.builder().build(), "target/files");
        service.initializer().accept(null);

        Bot bot = new DefaultBot();
        bot.setEnterpriseId("E123");
        bot.setTeamId("T123");
        Installer installer1 = new MyInstaller(bot);
        installer1.setEnterpriseId("E123");
        installer1.setTeamId("T123");
        installer1.setInstallerUserId("U123");
        Installer installer2 = new MyInstaller(bot);
        installer2.setEnterpriseId("E123");
        installer2.setTeamId("T123");
        installer2.setInstallerUserId("U456");

        Bot otherBot = new DefaultBot();
        otherBot.setEnterpriseId("E123");
        otherBot.setTeamId("T1230");
        Installer otherInstaller = new MyInstaller(otherBot);
        otherInstaller.setEnterpriseId("E123");
        otherInstaller.setTeamId("T1230");
        otherInstaller.setInstallerUserId("U789");

        service.saveInstallerAndBot(installer1);
        service.saveInstallerAndBot(installer2);
        service.saveInstallerAndBot(otherInstaller);

        service.deleteAll("E123", "T123");

        assertNull(service.findBot("E123", "T123"));
        assertNull(service.findInstaller("E123", "T123", "U123"));
        assertNull(service.findInstaller("E123", "T123", "U456"));
        assertNotNull(service.findBot("E123", "T1230"));
        assertNotNull(service.findInstaller("E123", "T1230", "U789"));
    }

    @Test
    public void deleteAll_historical_data() throws Exception {
        FileInstallationService service = new FileInstallationService(AppConfig.builder().build(), "target/files");
        service.setHistoricalDataEnabled(true);
        service.initializer().accept(null);

        Bot bot = new DefaultBot();
        bot.setEnterpriseId("E123");
        bot.setTeamId("T123");
        bot.setInstalledAt(1234567890L);
        Installer installer = new MyInstaller(bot);
        installer.setEnterpriseId("E123");
        installer.setTeamId("T123");
        installer.setInstallerUserId("U123");
        installer.setInstalledAt(1234567890L);

        service.saveInstallerAndBot(installer);
        assertNotNull(service.findBot("E123", "T123"));
        assertNotNull(service.findInstaller("E123", "T123", "U123"));
        assertEquals(Arrays.asList(
                "E123-T123-1234567890",
                "E123-T123-U123-1234567890",
                "E123-T123-U123-latest",
                "E123-T123-latest"
        ), listFilenames("target/files"));

        service.deleteAll("E123", "T123");

        assertNull(service.findBot("E123", "T123"));
        assertNull(service.findInstaller("E123", "T123", "U123"));
        // findBot and findInstaller read only the "-latest" files, so check the timestamped ones on disk
        assertEquals(Collections.emptyList(), listFilenames("target/files"));
    }

}
