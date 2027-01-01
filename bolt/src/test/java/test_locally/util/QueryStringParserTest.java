package test_locally.util;

import com.slack.api.bolt.util.QueryStringParser;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class QueryStringParserTest {

    @Test
    public void test() {
        Map<String, List<String>> query = QueryStringParser.toMap("foo=bar&baz=123");
        assertEquals(query.get("foo").get(0), "bar");
        assertEquals(query.get("baz").get(0), "123");
        assertNull(query.get("token"));
    }

    @Test
    public void parameterWithoutEqualSign() {
        Map<String, List<String>> query = QueryStringParser.toMap("foo&bar=1&foo=2&baz=&a%20b");
        assertEquals(Arrays.asList("", "2"), query.get("foo"));
        assertEquals(Arrays.asList("1"), query.get("bar"));
        assertEquals(Arrays.asList(""), query.get("baz"));
        assertEquals(Arrays.asList(""), query.get("a b"));
        assertEquals(4, query.size());
    }
}
