package com.idark.valoria.client.ui.screen;

import com.idark.valoria.*;
import com.idark.valoria.client.ui.menus.*;
import com.idark.valoria.registries.block.entity.*;
import com.idark.valoria.registries.item.*;
import com.mojang.blaze3d.systems.*;
import net.minecraft.*;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screens.inventory.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.neoforged.api.distmarker.*;

@OnlyIn(Dist.CLIENT)
public class SoulInfuserScreen extends AbstractContainerScreen<SoulInfuserMenu>{
    private final ResourceLocation GUI = Valoria.loc("textures/gui/container/soul_infuser.png");

    public SoulInfuserScreen(SoulInfuserMenu screenContainer, Inventory inv, Component titleIn){
        super(screenContainer, inv, titleIn);
        this.imageHeight = 166;
    }

    @Override
    public void render(GuiGraphics gui, int mouseX, int mouseY, float partialTicks){
        this.renderBackground(gui, mouseX, mouseY, partialTicks);
        super.render(gui, mouseX, mouseY, partialTicks);
        this.renderTooltip(gui, mouseX, mouseY);
    }

    @Override
    public void renderTooltip(GuiGraphics pGuiGraphics, int pX, int pY){
        if(this.menu.getCarried().isEmpty() && this.hoveredSlot != null && this.hoveredSlot.hasItem()){
            ItemStack itemstack = this.hoveredSlot.getItem();
            pGuiGraphics.renderTooltip(this.font, this.getTooltipFromContainerItem(itemstack), itemstack.getTooltipImage(), itemstack, pX, pY);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY){
        pGuiGraphics.drawString(this.font, this.title, this.titleLabelX + 45, this.titleLabelY + 2, CommonColors.GRAY, false);
        pGuiGraphics.drawString(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, 4210752, false);
        if(menu.blockEntity instanceof SoulInfuserBlockEntity infuser){
            drawSoulStat(pGuiGraphics, infuser.itemHandler.getStackInSlot(0), 35, 48);
            drawSoulStat(pGuiGraphics, infuser.itemHandler.getStackInSlot(1), 84, 48);
            drawSoulStat(pGuiGraphics, infuser.itemOutputHandler.getStackInSlot(0), 142, 48);
        }
    }

    private void drawSoulStat(GuiGraphics gui, ItemStack stack, int centerX, int y){
        if(!(stack.getItem() instanceof ISoulItem soulItem)) return;
        int current = soulItem.getCurrentSouls(stack);
        int max = soulItem.getMaxSouls();
        ChatFormatting color = current <= 0 ? ChatFormatting.RED : (current >= max ? ChatFormatting.GREEN : ChatFormatting.AQUA);
        MutableComponent text = Component.literal(current + "/" + max).withStyle(color)
                .append(Component.literal("\uE253").withStyle(style -> style.withFont(Valoria.FONT)));
        gui.drawString(this.font, text, centerX - this.font.width(text) / 2, y, 0xFFFFFF, true);
    }

    @Override
    protected void renderBg(GuiGraphics gui, float partialTicks, int x, int y){
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        int i = this.leftPos;
        int j = this.topPos;
        gui.blit(GUI, i, j, 0, 0, this.imageWidth, this.imageHeight);
        if(menu.blockEntity instanceof SoulInfuserBlockEntity elemental && elemental.progressMax > 0 && elemental.progress > 0){
            int width = Math.min(24, (int) Math.round(24.0 * elemental.progress / elemental.progressMax));
            gui.blit(GUI, i + 101, j + 27, 176, 0, width, 17, 256, 256);
        }
    }
}