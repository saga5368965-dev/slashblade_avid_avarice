package slashblade_avid_avarice;

import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;
import slashblade_avid_avarice.item.GreedySoulCrystal;
import slashblade_avid_avarice.recipe.GreedySoulRecipe;
import slashblade_avid_avarice.recipe.GreedySoulCleanseRecipe;

@Mod(Slashblade_avid_avarice.MODID)
public class Slashblade_avid_avarice {
    public static final String MODID = "slashblade_avid_avarice";
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, MODID);

    public static final RegistryObject<Item> GREEDY_SOUL_CRYSTAL = ITEMS.register("greedy_soul_crystal",
            GreedySoulCrystal::new);

    public static final RegistryObject<SimpleCraftingRecipeSerializer<GreedySoulRecipe>> GREEDY_SOUL_RECIPE_SERIALIZER =
            SERIALIZERS.register("greedy_soul_recipe", () -> new SimpleCraftingRecipeSerializer<>(GreedySoulRecipe::new));

    public static final RegistryObject<SimpleCraftingRecipeSerializer<GreedySoulCleanseRecipe>> GREEDY_SOUL_CLEANSE_RECIPE_SERIALIZER =
            SERIALIZERS.register("greedy_soul_cleanse_recipe", () -> new SimpleCraftingRecipeSerializer<>(GreedySoulCleanseRecipe::new));

    public static final RegistryObject<CreativeModeTab> AVID_AVARICE_TAB = CREATIVE_MODE_TABS.register("avid_avarice_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.slashblade_avid_avarice"))
                    .icon(() -> GREEDY_SOUL_CRYSTAL.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(GREEDY_SOUL_CRYSTAL.get());
                    }).build());

    public Slashblade_avid_avarice() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        SERIALIZERS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("SlashBlade: Avid Avarice - Greed is good.");
    }
}