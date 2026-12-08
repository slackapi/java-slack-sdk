package test_locally.api.methods;

import com.slack.api.methods.Methods;
import com.slack.api.methods.MethodsRateLimitTier;
import com.slack.api.methods.MethodsRateLimits;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.assertNull;

public class MethodsRateLimitsTest {

    @Test
    public void lookup_not_found() {
        assertNull(MethodsRateLimits.lookupRateLimitTier("foo.bar"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void setRateLimitTier_found() {
        MethodsRateLimits.setRateLimitTier("api.test", MethodsRateLimitTier.Tier1);
    }

    @Test
    public void setStatus_methods_share_the_per_channel_tier() {
        assertThat(MethodsRateLimits.lookupRateLimitTier(Methods.ASSISTANT_THREADS_SET_STATUS),
                is(MethodsRateLimitTier.SpecialTier_assistant_threads_setStatus));
        assertThat(MethodsRateLimits.lookupRateLimitTier(Methods.AGENTS_SESSIONS_SET_STATUS),
                is(MethodsRateLimitTier.SpecialTier_assistant_threads_setStatus));
        assertThat(MethodsRateLimitTier.getAllowedRequestsPerMinute(
                MethodsRateLimitTier.SpecialTier_assistant_threads_setStatus), is(60));
    }
}
