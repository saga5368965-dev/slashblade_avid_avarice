package slashblade_avid_avarice.recipe;

import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import slashblade_avid_avarice.Slashblade_avid_avarice;
import slashblade_avid_avarice.item.GreedySoulCrystal;

public class GreedySoulCleanseRecipe extends CustomRecipe {
    public GreedySoulCleanseRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        ItemStack crystal = ItemStack.EMPTY;
        int count = 0;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) continue;
            if (stack.getItem() instanceof GreedySoulCrystal && stack.hasTag() && stack.getTag().contains(GreedySoulCrystal.TAG_SE_LIST)) {
                crystal = stack;
                count++;
            } else return false;
        }
        return count == 1 && !crystal.isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess access) {
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.getItem() instanceof GreedySoulCrystal) {
                ItemStack result = stack.copy();
                ListTag list = result.getOrCreateTag().getList(GreedySoulCrystal.TAG_SE_LIST, 8);
                if (!list.isEmpty()) {
                    list.remove(0); // 一番古いものを削除
                }
                if (list.isEmpty()) result.getTag().remove(GreedySoulCrystal.TAG_SE_LIST);
                return result;
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) { return width * height >= 1; }
    @Override
    public RecipeSerializer<?> getSerializer() { return Slashblade_avid_avarice.GREEDY_SOUL_CLEANSE_RECIPE_SERIALIZER.get(); }
}