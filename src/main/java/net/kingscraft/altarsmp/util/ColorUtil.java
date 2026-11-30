package net.kingscraft.altarsmp.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class ColorUtil {
    private static final LegacyComponentSerializer LEGACY_AMPERSAND = LegacyComponentSerializer.builder()
            .character('&')
            .hexColors()
            .build();

    public static Component translateColors(String paramString) {
        if (paramString == null || paramString.isEmpty()) {
            return Component.empty();
        }
        return LEGACY_AMPERSAND.deserialize(paramString);
    }

    public static Component gradientBold(String text, TextColor... colors) {
        TextComponent.Builder builder = Component.text();
        for (int i = 0; i < text.length(); i++)
            builder.append(Component.text(text.charAt(i), colors[i], TextDecoration.BOLD));
        return builder.build();
    }
}
