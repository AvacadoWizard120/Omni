package io.github.avacadowizard120.omni;

//? if forge {
/*import net.minecraftforge.fml.common.Mod;*/
//?}
//? if neoforge {
/*import net.neoforged.fml.common.Mod;
*///?}

//? if forge {
/*@Mod(Omni.MOD_ID)*/
//?}
//? if neoforge && >=1.21.1 {
/*@Mod(value = Omni.MOD_ID, dist = net.neoforged.api.distmarker.Dist.CLIENT)*/
//?} else if neoforge {
/*@Mod(Omni.MOD_ID)*/
//?}
public final class OmniMod {
    public OmniMod() {
        //? if forge && >=1.17.1 {
        /*if (net.minecraftforge.fml.loading.FMLEnvironment.dist != net.minecraftforge.api.distmarker.Dist.CLIENT) {
            return;
        }*/
        //?}
        OmniConfig.ensureLoaded();
        ForgeCommandBridge.register();
    }
}
