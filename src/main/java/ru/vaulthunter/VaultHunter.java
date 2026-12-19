package ru.vaulthunter;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import ru.vaulthunter.client.VaultHunterClient;

@Mod(VaultHunter.MOD_ID)
public final class VaultHunter {
    public static final String MOD_ID = "vaulthunter";

    public VaultHunter() {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                VaultHunterClient.register());
    }
}
