package test_locally.api.model;

import com.slack.api.model.ConversationProperties;
import org.junit.Test;

import java.util.Collections;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

public class ConversationPropertiesTest {

    @Test
    public void releasedCodeChannelConstructor() {
        ConversationProperties.ContextBarItem item = ConversationProperties.ContextBarItem.builder()
                .key("repo")
                .label("Repository")
                .build();
        ConversationProperties.CodeChannel codeChannel = new ConversationProperties.CodeChannel(
                Collections.singletonList(item));
        assertThat(codeChannel.getContextBarItems().get(0).getKey(), is("repo"));
        assertThat(codeChannel.getPrStatus(), is(nullValue()));
    }
}
