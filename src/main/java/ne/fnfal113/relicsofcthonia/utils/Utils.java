package ne.fnfal113.relicsofcthonia.utils;

import io.github.bakedlibs.dough.common.ChatColors;
import net.md_5.bungee.api.chat.TranslatableComponent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class Utils {

    public static void sendRelicMessage(String message, LivingEntity entity) {
        entity.sendMessage(ChatColors.color("&6[Relics] > " + message));
    }

    public static void replaceLoreValue(ItemStack itemStack, String replace, String color, String prefix, String suffix, Object value) {
        replaceLoreValue(itemStack, replace, color, prefix, suffix, value, false);
    }

    public static void replaceLoreValue(ItemStack itemStack, String replace, String color, String prefix, String suffix, Object value, boolean wholeLine) {
        if (value == null || value.equals(0) || value.equals(0.0)) {
            return;
        }

        itemStack.editMeta(meta -> {
            List<String> lore = meta.getLore();
            replaceValue(lore, replace, color, prefix, suffix, value, wholeLine);
            meta.setLore(lore);
        });
    }

    private static void replaceValue(List<String> lore, String replace, String color, String prefix,
                                     String suffix, Object value, boolean wholeLine) {
        String find = ChatColors.color(color + replace);
        String formatted = ChatColors.color(color + prefix + value + suffix);
        for (int i = 0; i < lore.size(); i++) {
            String line = lore.get(i);
            if (line.contains(find)) {
                lore.set(i, wholeLine ? formatted : line.replace(find, formatted));
            }
        }
    }

    public static void replaceLoreList(ItemStack itemStack, String stringToReplace, String color, String prefix, List<String> values) {
        if (values.isEmpty()) return;
        itemStack.editMeta(meta -> {
            List<String> lore = meta.getLore();
            insertList(lore, stringToReplace, color, prefix, values);
            meta.setLore(lore);
        });
    }

    private static void insertList(List<String> lore, String heading, String color, String prefix, List<String> values) {
        if (values.isEmpty()) return;
        int index = 0;
        String find = ChatColors.color(color + heading);
        for (int i = 0; i < lore.size(); i++) {
            if (lore.get(i).contains(find)) {
                index = i;
                break;
            }
        }
        // Preserve the original insertion order, including repeated nonempty entries.
        for (String value : values) {
            if (!value.isEmpty()) lore.add(index + 1, ChatColors.color(color + prefix + value));
        }
    }

    /** Decode and encode the template once, before the relic is locked. */
    public static void applyRelicLore(ItemStack item, double chance, List<String> sources, int amount, List<String> rewards) {
        if (chance == 0 && sources.isEmpty() && rewards.isEmpty()) return;
        item.editMeta(meta -> {
            List<String> lore = meta.getLore();
            if (lore == null) return;
            formatRelicLore(lore, chance, sources, amount, rewards);
            meta.setLore(lore);
        });
    }

    static void formatRelicLore(List<String> lore, double chance, List<String> sources, int amount, List<String> rewards) {
        if (chance != 0) replaceValue(lore, "%", "&e", "", "%", chance, false);
        insertList(lore, "Drops on:", "&e", "‣ ", sources);
        insertList(lore, "Possible Piglin reward:", "&a", "‣ " + amount + "x ", rewards);
    }

    public static String translate(String key) {
        return new TranslatableComponent(key).toPlainText();
    }
}
