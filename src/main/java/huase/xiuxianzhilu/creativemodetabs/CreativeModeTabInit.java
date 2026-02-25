package huase.xiuxianzhilu.creativemodetabs;

import huase.xiuxianzhilu.ModMain;
import huase.xiuxianzhilu.blocks.BlockInit;
import huase.xiuxianzhilu.entity.EntityInit;
import huase.xiuxianzhilu.items.Iteminit;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import static huase.xiuxianzhilu.blocks.BlockInit.EXAMPLE_BLOCK_ITEM;
import static huase.xiuxianzhilu.items.Iteminit.EXAMPLE_ITEM;

/**
 * - @description:CreativeModeTabInti类
 */
public class CreativeModeTabInit {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ModMain.MODID);


    // Creates a creative tab with the id "examplemod:example_tab" for the example item, that is placed after the combat tab
    public static final RegistryObject<CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> EXAMPLE_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(EXAMPLE_ITEM.get()); // Add the example item to the tab. For your own tabs, this method is preferred over the event
                BlockInit.ITEMS.getEntries().stream().forEach(e->output.accept(e.get()));
                Iteminit.ITEMS.getEntries().stream().forEach(e->output.accept(e.get()));
                EntityInit.SPAWN_EGGS.getEntries().stream().forEach(e->output.accept(e.get()));
                output.accept(Iteminit.GUIDE_BOOK.get());
            }).build());

    // Add the example block item to the building blocks tab
    public static void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS)
            event.accept(EXAMPLE_BLOCK_ITEM);
    }
}
