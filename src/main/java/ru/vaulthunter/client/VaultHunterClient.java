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

    public static void register() {
        TickEvent.ClientTickEvent.Post.BUS.addListener(event -> onClientTick());
    }

    private static void onClientTick() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            wasMenuKeyDown = false;
            vaultInSight = false;
            return;
        }

        boolean menuKeyDown = GLFW.glfwGetKey(
                GLFW.glfwGetCurrentContext(), GLFW.GLFW_KEY_RIGHT_CONTROL
        ) == GLFW.GLFW_PRESS;

        if (mc.screen == null && menuKeyDown && !wasMenuKeyDown) {
            mc.setScreen(new VaultHunterScreen());
        }
        wasMenuKeyDown = menuKeyDown;

        HitResult hit = mc.hitResult;
        vaultInSight = false;
        if (hit != null && hit.getType() == HitResult.Type.BLOCK && hit instanceof BlockHitResult blockHit) {
            BlockPos pos = blockHit.getBlockPos();
            vaultInSight = mc.level.getBlockState(pos).is(Blocks.VAULT);
        }
    }

    public static boolean isVaultInSight() {
        return vaultInSight;
    }
}
