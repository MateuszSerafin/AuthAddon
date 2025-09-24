package pl.techblock.auth.mixins;

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.play.ServerPlayNetHandler;
import net.minecraft.network.play.client.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.techblock.auth.AuthAddon;
import pl.techblock.auth.AuthHandler;
import pl.techblock.auth.Config;
import java.util.List;

@Mixin(ServerPlayNetHandler.class)
public class BlockPlayerThingsIfNotLoggedInThingMixin {
    
    @Shadow
    public ServerPlayerEntity player;

    @Inject(method = "handleCustomPayload", at = @At("HEAD"), cancellable = true)
    public void handleCustomPayload(CCustomPayloadPacket p_147349_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString()) && !Config.whiteListedPackets.contains(p_147349_1_.getName().toString())) {
            if(Config.debugPackets) {
                AuthAddon.getLOGGER().info("Skipping packet:\"{}\" for player {}", p_147349_1_.getName().toString(), this.player.getUUID());
            }
            ci.cancel();
            return;
        }
        if(Config.debugPackets) {
            AuthAddon.getLOGGER().info("Letting through packet:\"{}\" for player {}", p_147349_1_.getName().toString(), this.player.getUUID());
        }
    }

    @Inject(method = "handlePlayerInput", at = @At("HEAD"), cancellable = true)
    public void handlePlayerInput(CInputPacket p_147358_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleMoveVehicle", at = @At("HEAD"), cancellable = true)
    public void handleMoveVehicle(CMoveVehiclePacket p_184338_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleAcceptTeleportPacket", at = @At("HEAD"), cancellable = true)
    public void handleAcceptTeleportPacket(CConfirmTeleportPacket p_184339_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }
    
    @Inject(method = "handleRecipeBookSeenRecipePacket", at = @At("HEAD"), cancellable = true)
    public void handleRecipeBookSeenRecipePacket(CMarkRecipeSeenPacket p_191984_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleRecipeBookChangeSettingsPacket", at = @At("HEAD"), cancellable = true)
    public void handleRecipeBookChangeSettingsPacket(CUpdateRecipeBookStatusPacket p_241831_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSeenAdvancements", at = @At("HEAD"), cancellable = true)
    public void handleSeenAdvancements(CSeenAdvancementsPacket p_194027_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetCommandBlock", at = @At("HEAD"), cancellable = true)
    public void handleSetCommandBlock(CUpdateCommandBlockPacket p_210153_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetCommandMinecart", at = @At("HEAD"), cancellable = true)
    public void handleSetCommandMinecart(CUpdateMinecartCommandBlockPacket p_210158_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePickItem", at = @At("HEAD"), cancellable = true)
    public void handlePickItem(CPickItemPacket p_210152_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleRenameItem", at = @At("HEAD"), cancellable = true)
    public void  handleRenameItem(CRenameItemPacket p_210155_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetBeaconPacket", at = @At("HEAD"), cancellable = true)
    public void handleSetBeaconPacket(CUpdateBeaconPacket p_210154_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetStructureBlock", at = @At("HEAD"), cancellable = true)
    public void handleSetStructureBlock(CUpdateStructureBlockPacket p_210157_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetJigsawBlock", at = @At("HEAD"), cancellable = true)
    public void handleSetJigsawBlock(CUpdateJigsawBlockPacket p_217262_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }
    
    @Inject(method = "handleJigsawGenerate", at = @At("HEAD"), cancellable = true)
    public void handleJigsawGenerate(CJigsawBlockGeneratePacket p_230549_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSelectTrade", at = @At("HEAD"), cancellable = true)
    public void handleSelectTrade(CSelectTradePacket p_210159_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleEditBook", at = @At("HEAD"), cancellable = true)
    public void handleEditBook(CEditBookPacket p_210156_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "updateBookContents", at = @At("HEAD"), cancellable = true)
    public void updateBookContents(List<String> pages, int index, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleEntityTagQuery", at = @At("HEAD"), cancellable = true)
    public void handleEntityTagQuery(CQueryEntityNBTPacket p_211526_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleBlockEntityTagQuery", at = @At("HEAD"), cancellable = true)
    public void handleBlockEntityTagQuery(CQueryTileEntityNBTPacket p_211525_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePlayerAction", at = @At("HEAD"), cancellable = true)
    public void handlePlayerAction(CPlayerDiggingPacket p_147345_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleUseItemOn", at = @At("HEAD"), cancellable = true)
    public void handleUseItemOn(CPlayerTryUseItemOnBlockPacket p_184337_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleUseItem", at = @At("HEAD"), cancellable = true)
    public void handleUseItem(CPlayerTryUseItemPacket p_147346_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleTeleportToEntityPacket", at = @At("HEAD"), cancellable = true)
    public void handleTeleportToEntityPacket(CSpectatePacket p_175088_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePaddleBoat", at = @At("HEAD"), cancellable = true)
    public void handlePaddleBoat(CSteerBoatPacket p_184340_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetCarriedItem", at = @At("HEAD"), cancellable = true)
    public void handleSetCarriedItem(CHeldItemChangePacket p_147355_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleAnimate", at = @At("HEAD"), cancellable = true)
    public void handleAnimate(CAnimateHandPacket p_175087_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePlayerCommand", at = @At("HEAD"), cancellable = true)
    public void handlePlayerCommand(CEntityActionPacket p_147357_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleInteract", at = @At("HEAD"), cancellable = true)
    public void handleInteract(CUseEntityPacket p_147340_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleContainerClose", at = @At("HEAD"), cancellable = true)
    public void handleContainerClose(CCloseWindowPacket p_147356_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleContainerClick", at = @At("HEAD"), cancellable = true)
    public void handleContainerClick(CClickWindowPacket p_147351_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePlaceRecipe", at = @At("HEAD"), cancellable = true)
    public void handlePlaceRecipe(CPlaceRecipePacket p_194308_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleContainerButtonClick", at = @At("HEAD"), cancellable = true)
    public void handleContainerButtonClick(CEnchantItemPacket p_147338_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetCreativeModeSlot", at = @At("HEAD"), cancellable = true)
    public void handleSetCreativeModeSlot(CCreativeInventoryActionPacket p_147344_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSignUpdate", at = @At("HEAD"), cancellable = true)
    public void handleSignUpdate(CUpdateSignPacket p_147343_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePlayerAbilities", at = @At("HEAD"), cancellable = true)
    public void handlePlayerAbilities(CPlayerAbilitiesPacket p_147348_1_, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }
}