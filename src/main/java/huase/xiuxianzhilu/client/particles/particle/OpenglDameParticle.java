package huase.xiuxianzhilu.client.particles.particle;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import huase.xiuxianzhilu.client.shaders.ShadersInt;
import huase.xiuxianzhilu.client.shaders.WorldMapShader;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import static org.lwjgl.glfw.GLFW.glfwGetTime;

public class OpenglDameParticle extends TextureSheetParticle {

	private final int halfLife;
	private final boolean checkSkylight;

	public OpenglDameParticle(ClientLevel level, double x, double y, double z, float movementX, float movementY, float movementZ, int minlife, boolean checkSkylight) {
		super(level, x, y, z, 0.0D, 0.0D, 0.0D);
		this.xd *= movementX;
		this.yd *= movementY;
		this.zd *= movementZ;

		this.rCol = 0.5F + (this.random.nextFloat() * 0.25f);
		this.gCol = 0.85F - (this.random.nextFloat() * 0.25f);
		this.bCol = 0.0F;
		this.quadSize = 0.2f + (this.random.nextFloat() * 0.1f);
		this.lifetime = minlife + this.random.nextInt(21);
		this.halfLife = this.lifetime / 2;
		this.hasPhysics = true;
		this.checkSkylight = checkSkylight;
	}

	@Override
	public ParticleRenderType getRenderType() {
		return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
	}

	@Override
	public void render(VertexConsumer pBuffer, Camera pRenderInfo, float pPartialTicks) {
		this.alpha = this.getGlowBrightness();

		RenderSystem.setShader(ShadersInt::getEntityTranslucentUnlitShader);
		if(RenderSystem.getShader() instanceof WorldMapShader worldMapShader){
			worldMapShader.setBrightness((float) glfwGetTime());
		}
//		super.render(buffer, camera, partialTicks);


		Vec3 vec3 = pRenderInfo.getPosition();
		float f = (float)(Mth.lerp((double)pPartialTicks, this.xo, this.x) - vec3.x());
		float f1 = (float)(Mth.lerp((double)pPartialTicks, this.yo, this.y) - vec3.y());
		float f2 = (float)(Mth.lerp((double)pPartialTicks, this.zo, this.z) - vec3.z());
		Quaternionf quaternionf;
		if (this.roll == 0.0F) {
			quaternionf = pRenderInfo.rotation();
		} else {
			quaternionf = new Quaternionf(pRenderInfo.rotation());
			quaternionf.rotateZ(Mth.lerp(pPartialTicks, this.oRoll, this.roll));
		}

		Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1.0F, -1.0F, 0.0F), new Vector3f(-1.0F, 1.0F, 0.0F), new Vector3f(1.0F, 1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F)};
//		float f3 = this.getQuadSize(pPartialTicks);
		float f3 = 10;

		for(int i = 0; i < 4; ++i) {
			Vector3f vector3f = avector3f[i];
			vector3f.rotate(quaternionf);
			vector3f.mul(f3);
			vector3f.add(f, f1, f2);
		}

		float f6 = 0;
		float f7 = 1;
		float f4 = 0;
		float f5 = 1;
		int j = this.getLightColor(pPartialTicks);
		pBuffer.vertex((double)avector3f[0].x(), (double)avector3f[0].y(), (double)avector3f[0].z()).uv(f7, f5).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(j).endVertex();
		pBuffer.vertex((double)avector3f[1].x(), (double)avector3f[1].y(), (double)avector3f[1].z()).uv(f7, f4).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(j).endVertex();
		pBuffer.vertex((double)avector3f[2].x(), (double)avector3f[2].y(), (double)avector3f[2].z()).uv(f6, f4).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(j).endVertex();
		pBuffer.vertex((double)avector3f[3].x(), (double)avector3f[3].y(), (double)avector3f[3].z()).uv(f6, f5).color(this.rCol, this.gCol, this.bCol, this.alpha).uv2(j).endVertex();

	}

	@Override
	public void tick() {
		if (this.checkSkylight && this.level.getBrightness(LightLayer.SKY, BlockPos.containing(this.x, this.y, this.z)) < 1) {
			this.remove();
		}
		super.tick();
	}

	public float getGlowBrightness() {
		int lifeTime = this.lifetime - this.age;
		if (lifeTime <= this.halfLife) {
			return (float) lifeTime / (float) this.halfLife;
		} else {
			return Math.max(1.0f - (((float) lifeTime - this.halfLife) / this.halfLife), 0);
		}
	}

	@Override
	public int getLightColor(float partialTicks) {
		return 0xF000F0;
	}

	public record StationaryProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

		@Override
		public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
			OpenglDameParticle particle = new OpenglDameParticle(level, x, y, z, 0.0F, 0.0F, 0.0F, 2000, false);
//			particle.pickSprite(this.sprite());
			return particle;
		}
	}

	public record WanderingProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

		@Override
		public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
			OpenglDameParticle particle = new OpenglDameParticle(level, x, y, z, 0.1F, 0.1F, 0.1F, 30, true);
			RandomSource rand = level.getRandom();
			particle.xd += (double) rand.nextFloat() * (rand.nextBoolean() ? -3.9D : 3.9D) * (double) rand.nextFloat() * 0.1D;
			particle.yd += (double) rand.nextFloat() * -0.25D * (double) rand.nextFloat() * 0.1D;
			particle.zd += (double) rand.nextFloat() * (rand.nextBoolean() ? -3.9D : 3.9D) * (double) rand.nextFloat() * 0.1D;
			particle.pickSprite(this.sprite());
			return particle;
		}
	}



	public record ParticleSpawnerProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

		@Override
		public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
			OpenglDameParticle particle = new OpenglDameParticle(level, x, y, z, 0.1F, 0.1F, 0.1F, 30, false);
			RandomSource rand = level.getRandom();
			particle.xd += (double) rand.nextFloat() * (rand.nextBoolean() ? -3.9D : 3.9D) * (double) rand.nextFloat() * 0.1D;
			particle.yd += (double) rand.nextFloat() * -0.25D * (double) rand.nextFloat() * 0.1D;
			particle.zd += (double) rand.nextFloat() * (rand.nextBoolean() ? -3.9D : 3.9D) * (double) rand.nextFloat() * 0.1D;
			particle.pickSprite(this.sprite());
			return particle;
		}
	}
}
