package ru.vaulthunter.client;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.event.TickEvent;
import org.lwjgl.glfw.GLFW;

public final class VaultHunterClient {
    private static boolean wasMenuKeyDown;
    private static boolean vaultInSight;

    private VaultHunterClient() {}

    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.screen != null) return;

        boolean menuKeyDown = GLFW.glfwGetKey(mc.getWindow().getWindow(), GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
        if (menuKeyDown && !wasMenuKeyDown) mc.setScreen(new VaultHunterScreen());
        wasMenuKeyDown = menuKeyDown;

        HitResult hit = mc.hitResult;
        vaultInSight = false;
        if (hit != null && hit.getType() == HitResult.Type.BLOCK && hit instanceof BlockHitResult blockHit) {
            BlockPos pos = blockHit.getBlockPos();
            vaultInSight = mc.level.getBlockState(pos).is(Blocks.VAULT);
        }
    }

    public static boolean isVaultInSight() { return vaultInSight; }
}
