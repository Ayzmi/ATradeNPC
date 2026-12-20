package io.github.Ayzmi.aTradeNpc.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TextTest {

    @Test
    void miniStripsActionsFromRootAndChildComponents() {
        Component child = Component.text("Child")
                .clickEvent(ClickEvent.runCommand("/op Alex"))
                .hoverEvent(HoverEvent.showText(Component.text("secret")))
                .insertion("hack");
        Component unsafe = Text.parse("<click:run_command:'/op Alex'><hover:show_text:'secret'><red>Hello <blue>World")
                .insertion("hack")
                .append(child);
        String safe = Text.mini(unsafe);

        assertFalse(safe.contains("run_command"), safe);
        assertFalse(safe.contains("show_text"), safe);
        assertFalse(safe.contains("hack"), safe);
        Component reparsed = Text.parse(safe);
        assertNull(reparsed.clickEvent());
        assertNull(reparsed.hoverEvent());
        assertNull(reparsed.insertion());
        assertEquals("Hello WorldChild", Text.plain(reparsed));
        for (Component part : reparsed.children()) {
            assertNull(part.clickEvent());
            assertNull(part.hoverEvent());
            assertNull(part.insertion());
        }
    }

    @Test
    void miniKeepsLiteralEventTagsAsPlainText() {
        String literal = "<click:run_command:'/op Alex'>";
        String safe = Text.mini(Component.text(literal));
        Component reparsed = Text.parse(safe);

        assertEquals(literal, Text.plain(reparsed));
        assertNull(reparsed.clickEvent());
    }

    @Test
    void sanitizeRemovesInteractiveTagsFromPlayerInput() {
        Component parsed = Text.parse(Text.sanitize("<click:run_command:'/op Alex'><red>Toko"));
        assertNull(parsed.clickEvent());
        assertTrue(Text.plain(parsed).contains("Toko"));
    }

    @Test
    void replaceDoesNotExpandPlaceholdersInsideValues() {
        String result = Text.replace("%name% costs %price% %unknown%",
                Map.of("%name%", "%price%", "%price%", "$5"));

        assertEquals("%price% costs $5 %unknown%", result);
    }

    @Test
    void replaceQuotesRegexAndDollarCharactersInValues() {
        String result = Text.replace("Item: %item%", Map.of("%item%", "$1 \\ <red>"));
        assertEquals("Item: $1 \\ <red>", result);
    }
}
