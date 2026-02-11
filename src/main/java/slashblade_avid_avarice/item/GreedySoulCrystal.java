package slashblade_avid_avarice.item;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class GreedySoulCrystal extends Item {
    public static final String TAG_SE_LIST = "StoredSEList";

    public GreedySoulCrystal() {
        super(new Item.Properties().stacksTo(1).fireResistant());
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        CompoundTag tag = stack.getTag();

        if (tag != null && tag.contains(TAG_SE_LIST)) {
            ListTag list = tag.getList(TAG_SE_LIST, 8);
            tooltip.add(Component.translatable("tooltip.slashblade_avid_avarice.stored_count", list.size())
                    .withStyle(ChatFormatting.GOLD));

            for (int i = 0; i < list.size(); i++) {
                ResourceLocation rl = ResourceLocation.tryParse(list.getString(i));
                if (rl != null) {
                    tooltip.add(Component.literal(" - ").append(Component.translatable("slashblade.specialeffect." + rl.getPath()))
                            .withStyle(ChatFormatting.RED));
                }
            }
        } else {
            tooltip.add(Component.translatable("tooltip.slashblade_avid_avarice.empty").withStyle(ChatFormatting.GRAY));
        }

        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("tooltip.slashblade_avid_avarice.how_to_use_reap").withStyle(ChatFormatting.DARK_AQUA));
        tooltip.add(Component.translatable("tooltip.slashblade_avid_avarice.how_to_use_inject").withStyle(ChatFormatting.DARK_PURPLE));
    }
}
