package net.junedev.viridium.items;

import java.util.List;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.World;

/**
 * A debug item to get the block metadata when clicked, only registered in dev environments
 */
public class TheMagicWand extends Item {

    @Override
    public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side,
        float hitX, float hitY, float hitZ) {
        // This runs twice but I can't really be bothered to figure out why and fix it bc it's only for dev stuff
        player.addChatMessage(
            new ChatComponentText(
                "Block metadata at (" + x
                    + ", "
                    + y
                    + ", "
                    + z
                    + ") is "
                    + world.getBlockMetadata(x, y, z)
                    + " or 0b"
                    + Integer.toBinaryString(world.getBlockMetadata(x, y, z))));
        return false;
    }

    @Override
    public void addInformation(ItemStack stack, EntityPlayer player, List<String> tooltip, boolean advanced) {
        tooltip.add("You're either a developer or");
        tooltip.add("something is " + EnumChatFormatting.ITALIC + "horribly" + EnumChatFormatting.GRAY + " broken");
    }
}
