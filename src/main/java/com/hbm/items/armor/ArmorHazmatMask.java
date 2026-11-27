package com.hbm.items.armor;

import java.util.ArrayList;
import java.util.List;

import com.hbm.items.ModItems;
import com.hbm.render.model.ModelM65;
import com.hbm.util.ArmorRegistry.HazardClass;
import com.hbm.util.ArmorUtil;

import api.hbm.item.IGasMask;
import baubles.api.BaubleType;
import baubles.api.expanded.BaubleExpandedSlots;
import baubles.api.expanded.IBaubleExpanded;
import cpw.mods.fml.common.Optional;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

@Optional.InterfaceList({
		@Optional.Interface(iface = "baubles.api.IBauble", modid = "Baubles"),
		@Optional.Interface(iface = "baubles.api.expanded.IBaubleExpanded", modid = "Baubles|Expanded")
})
public class ArmorHazmatMask extends ArmorHazmat implements IGasMask, IBaubleExpanded {
	
	@SideOnly(Side.CLIENT)
	private ModelM65 modelM65;

	public ArmorHazmatMask(ArmorMaterial material, int slot, String texture) {
		super(material, slot, texture);
	}

	@Override
	@Optional.Method(modid = "Baubles|Expanded")
	public String[] getBaubleTypes(ItemStack itemStack) {
		return new String[] {BaubleExpandedSlots.headType};
	}

	@Override
	@Optional.Method(modid = "Baubles")
	public BaubleType getBaubleType(ItemStack itemStack) {
		return null;
	}

	@Override
	@Optional.Method(modid = "Baubles")
	public void onWornTick(ItemStack itemStack, EntityLivingBase player) { }

	@Override
	@Optional.Method(modid = "Baubles")
	public void onEquipped(ItemStack itemStack, EntityLivingBase player) { }

	@Override
	@Optional.Method(modid = "Baubles")
	public void onUnequipped(ItemStack itemStack, EntityLivingBase player) { }

	@Override
	@Optional.Method(modid = "Baubles")
	public boolean canEquip(ItemStack itemStack, EntityLivingBase player) {
		return itemStack != null && itemStack.getItem() instanceof IGasMask;
	}

	@Override
	@Optional.Method(modid = "Baubles")
	public boolean canUnequip(ItemStack itemStack, EntityLivingBase player) {
		return true;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public ModelBiped getArmorModel(EntityLivingBase entityLiving, ItemStack itemStack, int armorSlot) {

		if(this == ModItems.hazmat_helmet_red || this == ModItems.hazmat_helmet_grey) {
			if (this.modelM65 == null) {
				this.modelM65 = new ModelM65();
			}
			return this.modelM65;
		}
		
		return null;
	}

	@Override
	public ArrayList<HazardClass> getBlacklist(ItemStack stack, EntityLivingBase entity) {
		return new ArrayList(); // full hood has no restrictions
	}

	@Override
	public ItemStack getFilter(ItemStack stack, EntityLivingBase entity) {
		return ArmorUtil.getGasMaskFilter(stack);
	}

	@Override
	public void installFilter(ItemStack stack, EntityLivingBase entity, ItemStack filter) {
		ArmorUtil.installGasMaskFilter(stack, filter);
	}

	@Override
	public void damageFilter(ItemStack stack, EntityLivingBase entity, int damage) {
		ArmorUtil.damageGasMaskFilter(stack, damage);
	}
	
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack stack, EntityPlayer player, List list, boolean ext) {
		ArmorUtil.addGasMaskTooltip(stack, player, list, ext);
		
		super.addInformation(stack, player, list, ext);
	}

	@Override
	public boolean isFilterApplicable(ItemStack stack, EntityLivingBase entity, ItemStack filter) {
		return true;
	}

	@Override
	public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
		
		if(player.isSneaking()) {
			
			ItemStack filter = this.getFilter(stack, player);
			
			if(filter != null) {
				ArmorUtil.removeFilter(stack);
				
				if(!player.inventory.addItemStackToInventory(filter)) {
					player.dropPlayerItemWithRandomChoice(filter, true);
				}
				
				return stack;
			}
		}
		
		return super.onItemRightClick(stack, world, player);
	}
}
