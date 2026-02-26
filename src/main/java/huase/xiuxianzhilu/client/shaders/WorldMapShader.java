package huase.xiuxianzhilu.client.shaders;

import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;

public class WorldMapShader  extends ShaderInstance {
    public final @Nullable Uniform brightness = this.getUniform("iTime");

    public WorldMapShader(ResourceProvider pResourceProvider, ResourceLocation shaderLocation, VertexFormat pVertexFormat) throws IOException {
        super(pResourceProvider, shaderLocation, pVertexFormat);
    }

    public void setBrightness(float brightness) {
        if (this.brightness.getFloatBuffer().get(0) != brightness) {
            this.brightness.set(brightness);
        }

    }

    public void addBrightness(float brightness) {
        this.brightness.set(this.brightness.getFloatBuffer().get(0)+brightness);
    }

//    public void setWithLight(boolean withLight) {
//        int withLightInt = withLight ? 1 : 0;
//        if (this.withLight.getIntBuffer().get(0) != withLightInt) {
//            this.withLight.set(withLightInt);
//        }
//
//    }
}
