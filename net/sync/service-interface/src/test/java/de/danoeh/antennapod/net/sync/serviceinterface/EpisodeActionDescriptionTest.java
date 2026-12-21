package de.danoeh.antennapod.net.sync.serviceinterface;

import org.junit.Test;

import java.util.Date;

import static org.junit.Assert.assertTrue;

public class EpisodeActionDescriptionTest {
    @Test
    public void descriptionContainsAllIdentifyingValues() {
        String description = new EpisodeAction.Builder("podcast", "episode", EpisodeAction.PLAY)
                .timestamp(new Date(1609488000000L))
                .guid("guid")
                .started(1)
                .position(2)
                .total(3)
                .build()
                .toString();

        assertTrue(description.contains("podcast='podcast'"));
        assertTrue(description.contains("episode='episode'"));
        assertTrue(description.contains("guid='guid'"));
        assertTrue(description.contains("action=PLAY"));
        assertTrue(description.contains("started=1"));
        assertTrue(description.contains("position=2"));
        assertTrue(description.contains("total=3"));
    }
}
