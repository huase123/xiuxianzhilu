package huase.xiuxianzhilu.client.particles;

import huase.xiuxianzhilu.ModMain;
import huase.xiuxianzhilu.client.particles.particle.OpenglDameParticle;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = ModMain.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ParticleTypeInit {

	public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, ModMain.MODID);

	public static final RegistryObject<SimpleParticleType> OPENGL_DAME 	= PARTICLE_TYPES.register("opengl_dame", () -> new SimpleParticleType(true));

	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public static void registerFactories(RegisterParticleProvidersEvent event) {


		event.registerSpriteSet(ParticleTypeInit.OPENGL_DAME 	.get(), OpenglDameParticle.StationaryProvider::new);
	}
}
