package com.hbm.items.armor;

import com.hbm.items.ModItems;
import com.hbm.lib.RefStrings;

import baubles.api.BaubleType;
import baubles.api.expanded.BaubleExpandedSlots;
import baubles.api.expanded.IBaubleExpanded;
import cpw.mods.fml.common.Optional;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

@Optional.InterfaceList({
		@Optional.Interface(iface = "baubles.api.IBauble", modid = "Baubles"),
		@Optional.Interface(iface = "baubles.api.expanded.IBaubleExpanded", modid = "Baubles|Expanded")
})
public class ModArmor extends ItemArmor implements IBaubleExpanded {

	public ModArmor(ArmorMaterial material, int slot) {
		super(material, 0, slot);
	}

	@Override
	@Optional.Method(modid = "Baubles|Expanded")
	public String[] getBaubleTypes(ItemStack itemStack) {
		return itemStack != null && itemStack.getItem() == ModItems.mask_piss
				? new String[] {BaubleExpandedSlots.headType}
				: new String[0];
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
		return itemStack != null && itemStack.getItem() == ModItems.mask_piss;
	}

	@Override
	@Optional.Method(modid = "Baubles")
	public boolean canUnequip(ItemStack itemStack, EntityLivingBase player) {
		return true;
	}
	
	@Override
	public String getArmorTexture(ItemStack stack, Entity entity, int slot, String layer) {
		if(stack.getItem().equals(ModItems.steel_helmet) || stack.getItem().equals(ModItems.steel_plate) || stack.getItem().equals(ModItems.steel_boots)) {
			return (RefStrings.MODID + ":textures/armor/steel_1.png");
		}
		if(stack.getItem().equals(ModItems.steel_legs)) {
			return (RefStrings.MODID + ":textures/armor/steel_2.png");
		}
		if(stack.getItem().equals(ModItems.titanium_helmet) || stack.getItem().equals(ModItems.titanium_plate) || stack.getItem().equals(ModItems.titanium_boots)) {
			return (RefStrings.MODID + ":textures/armor/titanium_1.png");
		}
		if(stack.getItem().equals(ModItems.titanium_legs)) {
			return (RefStrings.MODID + ":textures/armor/titanium_2.png");
		}
		if(stack.getItem().equals(ModItems.alloy_helmet) || stack.getItem().equals(ModItems.alloy_plate) || stack.getItem().equals(ModItems.alloy_boots)) {
			return (RefStrings.MODID + ":textures/armor/alloy_1.png");
		}
		if(stack.getItem().equals(ModItems.alloy_legs)) {
			return (RefStrings.MODID + ":textures/armor/alloy_2.png");
		}
		if(stack.getItem().equals(ModItems.cmb_helmet) || stack.getItem().equals(ModItems.cmb_plate) || stack.getItem().equals(ModItems.cmb_boots)) {
			return (RefStrings.MODID + ":textures/armor/cmb_1.png");
		}
		if(stack.getItem().equals(ModItems.cmb_legs)) {
			return (RefStrings.MODID + ":textures/armor/cmb_2.png");
		}
		if(stack.getItem().equals(ModItems.paa_plate) || stack.getItem().equals(ModItems.paa_boots)) {
			return (RefStrings.MODID + ":textures/armor/paa_1.png");
		}
		if(stack.getItem().equals(ModItems.paa_legs)) {
			return (RefStrings.MODID + ":textures/armor/paa_2.png");
		}
		if(stack.getItem().equals(ModItems.asbestos_helmet) || stack.getItem().equals(ModItems.asbestos_plate) || stack.getItem().equals(ModItems.asbestos_boots)) {
			return (RefStrings.MODID + ":textures/armor/asbestos_1.png");
		}
		if(stack.getItem().equals(ModItems.asbestos_legs)) {
			return (RefStrings.MODID + ":textures/armor/asbestos_2.png");
		}
		if(stack.getItem().equals(ModItems.jackt)) {
			return (RefStrings.MODID + ":textures/armor/jackt.png");
		}
		if(stack.getItem().equals(ModItems.jackt2)) {
			return (RefStrings.MODID + ":textures/armor/jackt2.png");
		}
		if(stack.getItem().equals(ModItems.security_helmet) || stack.getItem().equals(ModItems.security_plate) || stack.getItem().equals(ModItems.security_boots)) {
			return (RefStrings.MODID + ":textures/armor/security_1.png");
		}
		if(stack.getItem().equals(ModItems.security_legs)) {
			return (RefStrings.MODID + ":textures/armor/security_2.png");
		}
		if(stack.getItem().equals(ModItems.mask_rag)) {
			return (RefStrings.MODID + ":textures/armor/rag_damp.png");
		}
		if(stack.getItem().equals(ModItems.mask_piss)) {
			return (RefStrings.MODID + ":textures/armor/rag_piss.png");
		}
		
		else return null;
	}

}
