package huase.xiuxianzhilu.client.shaders;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import huase.xiuxianzhilu.ModMain;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterShadersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.util.Objects;

@Mod.EventBusSubscriber(value = Dist.CLIENT, modid= ModMain.MODID, bus= Mod.EventBusSubscriber.Bus.MOD)
public class ShadersInt {

    @Nullable
    private static ShaderInstance fireballshader;
    private static ShaderInstance shmapshader;

    private static ShaderInstance renderTypeBlueIrradiatedShader;

    @javax.annotation.Nullable
    public static ShaderInstance getRenderTypeBlueIrradiatedShader() {
        return renderTypeBlueIrradiatedShader;
    }

    public static void setRenderTypeBlueIrradiatedShader(ShaderInstance instance) {
        renderTypeBlueIrradiatedShader = instance;
    }


    public static ShaderInstance getEntityTranslucentUnlitShader()
    {
        return Objects.requireNonNull(fireballshader, "Attempted to call worldmapshader before shaders have finished loading.");
    }

    public static ShaderInstance getShmapshaderUnlitShader()
    {
        return Objects.requireNonNull(shmapshader, "Attempted to call shmapshader before shaders have finished loading.");
    }

    @SubscribeEvent
    public static void registerShaders(RegisterShadersEvent e) throws IOException
    {

        try {
            e.registerShader(new ShaderInstance(e.getResourceProvider(), ModMain.prefix("rendertype_blue_irradiated"), DefaultVertexFormat.POSITION_COLOR_TEX), ShadersInt::setRenderTypeBlueIrradiatedShader);
            ModMain.LOGGER.info("registered internal shaders");
        } catch (IOException exception) {
            ModMain.LOGGER.error("could not register internal shaders");
            exception.printStackTrace();
        }

        e.registerShader(new WorldMapShader(e.getResourceProvider(), new ResourceLocation("fireball"), DefaultVertexFormat.POSITION_TEX),
                (p_172645_) -> fireballshader = p_172645_);
        e.registerShader(new ShaderInstance(e.getResourceProvider(), new ResourceLocation("shmap"), DefaultVertexFormat.POSITION_TEX),
                (p_172645_) -> {
            shmapshader = p_172645_;
        });
    }
}
