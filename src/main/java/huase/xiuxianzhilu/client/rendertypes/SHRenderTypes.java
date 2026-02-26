package huase.xiuxianzhilu.client.rendertypes;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import huase.xiuxianzhilu.client.shaders.PostEffectRegistry;
import huase.xiuxianzhilu.client.shaders.ShadersInt;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.function.BiFunction;

@ParametersAreNonnullByDefault
public class SHRenderTypes extends RenderType {

    protected static final RenderStateShard.ShaderStateShard RENDERTYPE_BLUE_IRRADIATED_SHADER = new RenderStateShard.ShaderStateShard(ShadersInt::getRenderTypeBlueIrradiatedShader);


    protected static final RenderStateShard.OutputStateShard IRRADIATED_OUTPUT = new RenderStateShard.OutputStateShard("irradiated_target", () -> {
        RenderTarget target = PostEffectRegistry.getRenderTargetFor(PostEffectRegistry.IRRADIATED_SHADER);
        if (target != null) {
            target.copyDepthFrom(Minecraft.getInstance().getMainRenderTarget());
            target.bindWrite(false);
        }
    }, () -> {
        Minecraft.getInstance().getMainRenderTarget().bindWrite(false);
    });

    public static RenderType getBlueRadiationGlow(ResourceLocation locationIn) {
        return create("blue_radiation_glow", DefaultVertexFormat.POSITION_COLOR_TEX, VertexFormat.Mode.QUADS, 256, false, true, RenderType.CompositeState.builder()
                .setShaderState(RENDERTYPE_BLUE_IRRADIATED_SHADER)
                .setCullState(NO_CULL)
                .setTextureState(new RenderStateShard.TextureStateShard(locationIn, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setDepthTestState(LEQUAL_DEPTH_TEST)
                .setOutputState(IRRADIATED_OUTPUT)
                .createCompositeState(false));
    }


//    public static final RenderType RENDER_MAP = create("render_map", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 256, false, true,
//            CompositeState.builder()
//                    .setShaderState(new ShaderStateShard(ShadersInt::getEntityTranslucentUnlitShader))
//                    .setTextureState(new TextureStateShard(ShxiuxianMod.getModelTexture("protectionbox.png"), false, false))
//                    .setTexturingState(new TFRenderTypes.ProtectionBoxTexturingStateShard())
//                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY).setCullState(NO_CULL)
//                    .setLightmapState(LIGHTMAP)
//                    .setOverlayState(OVERLAY)
//                    .createCompositeState(false))
//            ;


    public static final BiFunction<ResourceLocation, CullStateShard, RenderType> fireballshader = Util.memoize((p_286176_, p_286177_) -> {
        return RenderType.create("fireballshader", DefaultVertexFormat.POSITION_COLOR_TEX, VertexFormat.Mode.QUADS, 256,false,false,
                RenderType.CompositeState.builder()
                        .setShaderState(new RenderStateShard.ShaderStateShard(ShadersInt::getEntityTranslucentUnlitShader))
                        .setTextureState(new RenderStateShard.TextureStateShard(p_286176_, false, false))
                        .setCullState(p_286177_).setDepthTestState(NO_DEPTH_TEST)
//                        .setOutputState(OUTLINE_TARGET)
                        .createCompositeState(true));
    });


    public SHRenderTypes(String pName, VertexFormat pFormat, VertexFormat.Mode pMode, int pBufferSize, boolean pAffectsCrumbling, boolean pSortOnUpload, Runnable pSetupState, Runnable pClearState) {
        super(pName, pFormat, pMode, pBufferSize, pAffectsCrumbling, pSortOnUpload, pSetupState, pClearState);
    }



}
