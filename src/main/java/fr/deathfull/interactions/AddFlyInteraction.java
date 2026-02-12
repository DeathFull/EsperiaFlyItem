package fr.deathfull.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.protocol.InteractionState;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.protocol.packets.interface_.NotificationStyle;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.NameMatching;
import com.hypixel.hytale.server.core.command.system.CommandManager;
import com.hypixel.hytale.server.core.console.ConsoleSender;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.NotificationUtil;
import fr.deathfull.utils.TimeFormatter;

import javax.annotation.Nonnull;

public class AddFlyInteraction extends SimpleInstantInteraction {
  public static final BuilderCodec<AddFlyInteraction> CODEC = BuilderCodec.builder(AddFlyInteraction.class,
          AddFlyInteraction::new,
          SimpleInstantInteraction.CODEC).build();

  public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

  @Override
  protected void firstRun(@Nonnull InteractionType interactionType,
                          @Nonnull InteractionContext interactionContext,
                          @Nonnull CooldownHandler cooldownHandler) {
    CommandBuffer<EntityStore> commandBuffer = interactionContext.getCommandBuffer();
    if (commandBuffer == null) {
      interactionContext.getState().state = InteractionState.Failed;
      LOGGER.atInfo().log("CommandBuffer is null");
      return;
    }

    Ref<EntityStore> ref = interactionContext.getEntity();
    Player player = commandBuffer.getComponent(ref, Player.getComponentType());
    if (player == null) {
      interactionContext.getState().state = InteractionState.Failed;
      LOGGER.atInfo().log("Player is null");
      return;
    }

    ItemStack itemStack = interactionContext.getHeldItem();
    if (itemStack == null) {
      interactionContext.getState().state = InteractionState.Failed;
      LOGGER.atInfo().log("ItemStack is null");
      return;
    }

    var playerRef = Universe.get().getPlayer(player.getDisplayName(), NameMatching.EXACT);
    if (playerRef == null) {
      interactionContext.getState().state = InteractionState.Failed;
      LOGGER.atInfo().log("PlayerRef is null");
      return;
    }

    var metadata = itemStack.getMetadata();
    if (metadata == null || !metadata.containsKey("flyTime")) {
      interactionContext.getState().state = InteractionState.Failed;
      LOGGER.atInfo().log("Metadata is null or does not contain flyTime");
      return;
    }

    player.getInventory().getHotbar().removeItemStack(itemStack);

    int value = metadata.getInt32("flyTime").getValue();
    String formattedTime = TimeFormatter.formatDuration(value);
    CommandManager.get()
            .handleCommand(ConsoleSender.INSTANCE, "isdev flytime add " + player.getDisplayName() + " " + value);

    NotificationUtil.sendNotification(playerRef.getPacketHandler(),
            Message.raw("Vous avez obtenu: " + formattedTime + " de vol!"),
            NotificationStyle.Success);
  }
}
