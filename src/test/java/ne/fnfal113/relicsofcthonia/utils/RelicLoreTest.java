package ne.fnfal113.relicsofcthonia.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class RelicLoreTest {
    @Test
    void preservesConditionPlaceholderAndLegacyOrdering() {
        var lore = new ArrayList<>(List.of("§dCondition: §d%", "Chance: §e%", "§eDrops on:", "",
                "§aPossible Piglin reward:", "§7Tail"));
        Utils.formatRelicLore(lore, 1.5, List.of("Sand", "Sand", "", "Soil"), 3, List.of("Gold", "Quartz"));
        assertEquals(List.of("§dCondition: §d%", "Chance: §e1.5%", "§eDrops on:", "§e‣ Soil", "§e‣ Sand",
                "§e‣ Sand", "", "§aPossible Piglin reward:", "§a‣ 3x Quartz", "§a‣ 3x Gold", "§7Tail"), lore);
    }

    @Test
    void zeroChanceAndEmptyListsLeaveCustomLinesIntact() {
        var original = List.of("§e%", "§eDrops on:", "custom", "§aPossible Piglin reward:");
        var lore = new ArrayList<>(original);
        Utils.formatRelicLore(lore, 0, List.of(), 0, List.of());
        assertEquals(original, lore);
    }
}
