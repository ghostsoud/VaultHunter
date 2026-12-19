package ru.vaulthunter.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import java.util.List;

public final class VaultHunterScreen extends Screen {
    private record LootChoice(String name, Item icon) {}
    private static final List<LootChoice> CHOICES = List.of(
        new LootChoice("Навершие булавы (Heavy Core)", Items.HEAVY_CORE),
        new LootChoice("Булава", Items.MACE),
        new LootChoice("Зачарованное золотое яблоко", Items.ENCHANTED_GOLDEN_APPLE),
        new LootChoice("Алмазный блок", Items.DIAMOND_BLOCK),
        new LootChoice("Изумрудный блок", Items.EMERALD_BLOCK),
        new LootChoice("Тотем бессмертия", Items.TOTEM_OF_UNDYING),
        new LootChoice("Ветерок (Breeze Rod)", Items.BREEZE_ROD),
        new LootChoice("Трезубец", Items.TRIDENT)
    );
    private static String selected = "Навершие булавы (Heavy Core)";

    public VaultHunterScreen() { super(Component.literal("VaultHunter")); }

    @Override protected void init() {
        int panelWidth = Math.min(430, this.width - 30);
        int left = (this.width - panelWidth) / 2;
        int top = Math.max(24, (this.height - 300) / 2);
        int gap = 8;
        int buttonWidth = (panelWidth - 3 * gap) / 2;
        for (int i = 0; i < CHOICES.size(); i++) {
            final LootChoice choice = CHOICES.get(i);
            int col = i % 2, row = i / 2;
            int x = left + gap + col * (buttonWidth + gap);
            int y = top + 64 + row * 34;
            addRenderableWidget(Button.builder(Component.literal(choice.name()), b -> selected = choice.name())
                .bounds(x, y, buttonWidth, 28).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Закрыть"), b -> onClose())
            .bounds(left + panelWidth - 104, top + 64 + 4 * 34 + 8, 92, 26).build());
    }

    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.fill(0, 0, width, height, 0xB9000000);
        int panelWidth = Math.min(430, this.width - 30);
        int left = (this.width - panelWidth) / 2;
        int top = Math.max(24, (this.height - 300) / 2);
        g.fill(left, top, left + panelWidth, top + 282, 0xFF11101B);
        g.fill(left, top, left + panelWidth, top + 3, 0xFF9B5CFF);
        g.drawString(font, "VAULTHUNTER", left + 16, top + 14, 0xFFFFFFFF, false);
        g.drawString(font, "PULSE-STYLE LOOT SELECTOR", left + 16, top + 29, 0xFFB69AD9, false);
        g.drawString(font, "Цель: " + selected, left + 16, top + 45, 0xFFFFD36A, false);
        super.render(g, mouseX, mouseY, partialTick);
        String status = VaultHunterClient.isVaultInSight() ? "Хранилище под прицелом" : "Наведи прицел на хранилище";
        g.drawString(font, status, left + 16, top + 64 + 4 * 34 + 15, 0xFFBEB8CC, false);
        g.drawString(font, "ПКМ вручную открывает Vault. Выбор цели не меняет серверный лут.", left + 16, top + 265, 0xFF8F899B, false);
    }

    @Override public boolean isPauseScreen() { return false; }
}
