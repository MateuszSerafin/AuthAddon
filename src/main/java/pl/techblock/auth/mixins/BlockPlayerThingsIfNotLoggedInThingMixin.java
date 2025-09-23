package pl.techblock.auth.mixins;

import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.network.protocol.game.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.FilteredText;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.techblock.auth.AuthAddon;
import pl.techblock.auth.AuthHandler;
import pl.techblock.auth.Config;
import java.util.List;

@Mixin(ServerGamePacketListenerImpl.class)
public class BlockPlayerThingsIfNotLoggedInThingMixin {
    
    @Shadow
    public ServerPlayer player;

    @Inject(method = "handleCustomPayload", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleCustomPayload(ServerboundCustomPayloadPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString()) && !Config.whiteListedPackets.contains(packet.payload().type().id().toString())) {
            if(Config.debugPackets) {
                AuthAddon.getLOGGER().info("Skipping packet:\"{}\" for player {}", packet.payload().type().id(), this.player.getUUID());
            }
            ci.cancel();
            return;
        }
        if(Config.debugPackets) {
            AuthAddon.getLOGGER().info("Letting through packet:\"{}\" for player {}", packet.payload().type().id(), this.player.getUUID());
        }
    }

    @Inject(method = "handlePlayerInput", at = @At("HEAD"), remap = false, cancellable = true)
    public void handlePlayerInput(ServerboundPlayerInputPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleMoveVehicle", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleMoveVehicle(ServerboundMoveVehiclePacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleAcceptTeleportPacket", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleAcceptTeleportPacket(ServerboundAcceptTeleportationPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }
    
    @Inject(method = "handleRecipeBookSeenRecipePacket", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleRecipeBookSeenRecipePacket(ServerboundRecipeBookSeenRecipePacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleRecipeBookChangeSettingsPacket", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleRecipeBookChangeSettingsPacket(ServerboundRecipeBookChangeSettingsPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSeenAdvancements", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSeenAdvancements(ServerboundSeenAdvancementsPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetCommandBlock", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSetCommandBlock(ServerboundSetCommandBlockPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetCommandMinecart", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSetCommandMinecart(ServerboundSetCommandMinecartPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePickItem", at = @At("HEAD"), remap = false, cancellable = true)
    public void handlePickItem(ServerboundPickItemPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleRenameItem", at = @At("HEAD"), remap = false, cancellable = true)
    public void  handleRenameItem(ServerboundRenameItemPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetBeaconPacket", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSetBeaconPacket(ServerboundSetBeaconPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetStructureBlock", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSetStructureBlock(ServerboundSetStructureBlockPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetJigsawBlock", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSetJigsawBlock(ServerboundSetJigsawBlockPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }
    
    @Inject(method = "handleJigsawGenerate", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleJigsawGenerate(ServerboundJigsawGeneratePacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSelectTrade", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSelectTrade(ServerboundSelectTradePacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleEditBook", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleEditBook(ServerboundEditBookPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "updateBookContents", at = @At("HEAD"), remap = false, cancellable = true)
    public void updateBookContents(List<FilteredText> pages, int index, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleEntityTagQuery", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleEntityTagQuery(ServerboundEntityTagQueryPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleContainerSlotStateChanged", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleContainerSlotStateChanged(ServerboundContainerSlotStateChangedPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleBlockEntityTagQuery", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleBlockEntityTagQuery(ServerboundBlockEntityTagQueryPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePlayerAction", at = @At("HEAD"), remap = false, cancellable = true)
    public void handlePlayerAction(ServerboundPlayerActionPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleUseItemOn", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleUseItemOn(ServerboundUseItemOnPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleUseItem", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleUseItem(ServerboundUseItemPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleTeleportToEntityPacket", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleTeleportToEntityPacket(ServerboundTeleportToEntityPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePaddleBoat", at = @At("HEAD"), remap = false, cancellable = true)
    public void handlePaddleBoat(ServerboundPaddleBoatPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetCarriedItem", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSetCarriedItem(ServerboundSetCarriedItemPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleAnimate", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleAnimate(ServerboundSwingPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePlayerCommand", at = @At("HEAD"), remap = false, cancellable = true)
    public void handlePlayerCommand(ServerboundPlayerCommandPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleInteract", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleInteract(ServerboundInteractPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleContainerClose", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleContainerClose(ServerboundContainerClosePacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleContainerClick", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleContainerClick(ServerboundContainerClickPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePlaceRecipe", at = @At("HEAD"), remap = false, cancellable = true)
    public void handlePlaceRecipe(ServerboundPlaceRecipePacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleContainerButtonClick", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleContainerButtonClick(ServerboundContainerButtonClickPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSetCreativeModeSlot", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSetCreativeModeSlot(ServerboundSetCreativeModeSlotPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handleSignUpdate", at = @At("HEAD"), remap = false, cancellable = true)
    public void handleSignUpdate(ServerboundSignUpdatePacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }

    @Inject(method = "handlePlayerAbilities", at = @At("HEAD"), remap = false, cancellable = true)
    public void handlePlayerAbilities(ServerboundPlayerAbilitiesPacket packet, CallbackInfo ci) {
        if(!AuthHandler.isAuthed(this.player.getUUID(), this.player.getDisplayName().getString())) ci.cancel();
    }
}