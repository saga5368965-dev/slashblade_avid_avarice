package slashblade_avid_avarice.recipe;

import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import slashblade_avid_avarice.Slashblade_avid_avarice;
import slashblade_avid_avarice.item.GreedySoulCrystal;

import java.util.ArrayList;
import java.util.List;

public class GreedySoulRecipe extends CustomRecipe {
    public GreedySoulRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        ItemStack crystal = ItemStack.EMPTY;
        ItemStack blade = ItemStack.EMPTY;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) continue;
            if (stack.getItem() instanceof GreedySoulCrystal) crystal = stack;
            else if (stack.getItem() instanceof ItemSlashBlade) blade = stack;
            else return false;
        }
        return !crystal.isEmpty() && !blade.isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess access) {
        ItemStack crystal = ItemStack.EMPTY;
        ItemStack blade = ItemStack.EMPTY;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.getItem() instanceof GreedySoulCrystal) crystal = stack.copy();
            else if (stack.getItem() instanceof ItemSlashBlade) blade = stack.copy();
        }

        ISlashBladeState state = blade.getCapability(ItemSlashBlade.BLADESTATE).orElse(null);
        if (state == null) return ItemStack.EMPTY;

        CompoundTag crystalTag = crystal.getOrCreateTag();

        if (!crystalTag.contains(GreedySoulCrystal.TAG_SE_LIST)) {
            List<ResourceLocation> effects = new ArrayList<>(state.getSpecialEffects());
            if (!effects.isEmpty()) {
                ListTag seList = new ListTag();
                seList.add(StringTag.valueOf(effects.get(0).toString()));
                crystalTag.put(GreedySoulCrystal.TAG_SE_LIST, seList);
            }
            crystal.setTag(crystalTag);
            return crystal;
        } else {
            ListTag storedList = crystalTag.getList(GreedySoulCrystal.TAG_SE_LIST, 8);
            if (!storedList.isEmpty()) {
                ResourceLocation rl = ResourceLocation.tryParse(storedList.getString(0));
                if (rl != null) state.addSpecialEffect(rl);
            }
            return blade;
        }
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingContainer container) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(container.getContainerSize(), ItemStack.EMPTY);

        boolean isInjectMode = false;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.getItem() instanceof GreedySoulCrystal && stack.hasTag() && stack.getTag().contains(GreedySoulCrystal.TAG_SE_LIST)) {
                isInjectMode = true;
                break;
            }
        }

        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) continue;

            if (stack.getItem() instanceof ItemSlashBlade) {
                if (isInjectMode) {
                    remaining.set(i, ItemStack.EMPTY);
                } else {
                    ItemStack nextBlade = stack.copy();
                    nextBlade.getCapability(ItemSlashBlade.BLADESTATE).ifPresent(state -> {
                        List<ResourceLocation> effects = new ArrayList<>(state.getSpecialEffects());
                        if (!effects.isEmpty()) {
                            state.removeSpecialEffect(effects.get(0));
                        }
                    });
                    remaining.set(i, nextBlade);
                }
            } else if (stack.getItem() instanceof GreedySoulCrystal) {
                if (isInjectMode) {
                    ItemStack nextCrystal = stack.copy();
                    ListTag list = nextCrystal.getOrCreateTag().getList(GreedySoulCrystal.TAG_SE_LIST, 8);
                    if (!list.isEmpty()) list.remove(0);
                    if (list.isEmpty()) nextCrystal.getTag().remove(GreedySoulCrystal.TAG_SE_LIST);
                    remaining.set(i, nextCrystal);
                } else {
                    remaining.set(i, ItemStack.EMPTY);
                }
            }
        }
        return remaining;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) { return width * height >= 2; }
    @Override
    public RecipeSerializer<?> getSerializer() { return Slashblade_avid_avarice.GREEDY_SOUL_RECIPE_SERIALIZER.get(); }
}