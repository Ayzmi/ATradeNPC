package io.github.Ayzmi.aTradeNpc.shop;

import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class CommandOfferTest {
    @Test void normalizesSlashAndExpandsOnlySupportedPlaceholders() {
        Offer offer = new Offer(OfferType.COMMAND);
        offer.setCommand(" /give %player% diamond 1 ");
        assertEquals("give Alex diamond 1", offer.commandFor("Alex", UUID.randomUUID()));
        offer.setCommand("say %uuid% %unknown%");
        UUID uuid = UUID.randomUUID();
        assertEquals("say " + uuid + " %unknown%", offer.commandFor("Alex", uuid));
    }

    @Test void rejectsEmptyAndMultilineCommands() {
        assertFalse(Offer.validCommand(""));
        assertFalse(Offer.validCommand("give Alex diamond\nsay done"));
        assertFalse(Offer.validCommand("say\tsecret"));
        assertTrue(Offer.validCommand("minecraft:give %player% diamond 1"));
        assertEquals("reasonNoCommand", new Offer(OfferType.COMMAND).validate());
    }

    @Test void savesAndCopiesCommandsWithoutChangingTheOriginal() throws Exception {
        Offer offer = new Offer(OfferType.COMMAND);
        offer.setPrice(250);
        offer.setCommand("give %player% diamond 1");
        Offer copy = offer.copy();
        copy.setCommand("say different");
        assertEquals("give %player% diamond 1", offer.getCommand());
        YamlConfiguration yaml = new YamlConfiguration();
        offer.save(yaml);
        YamlConfiguration loaded = new YamlConfiguration();
        loaded.loadFromString(yaml.saveToString());
        Offer restored = Offer.load(loaded);
        assertEquals(OfferType.COMMAND, restored.getType());
        assertEquals(250, restored.getPrice());
        assertEquals(offer.getCommand(), restored.getCommand());
    }

    @Test void oldOffersLoadWithoutACommand() {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("type", "BUY");
        assertEquals("", Offer.load(yaml).getCommand());
    }
}
