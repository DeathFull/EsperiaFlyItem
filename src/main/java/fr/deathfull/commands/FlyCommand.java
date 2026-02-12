package fr.deathfull.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.DefaultArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractTargetPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import fr.deathfull.utils.TimeFormatter;
import org.bson.BsonDocument;
import org.bson.BsonInt32;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class FlyCommand extends AbstractTargetPlayerCommand {

  private final DefaultArg<Integer> durationArg;

  public FlyCommand() {
    super("giveflyitem", "Donne une potion de vol temporaire");

    this.durationArg = withDefaultArg("duration", "Durée en secondes", ArgTypes.INTEGER, 30, "30 secondes");
  }

  @Override
  protected void execute(@NonNullDecl CommandContext commandContext,
                         @NullableDecl Ref<EntityStore> ref,
                         @NonNullDecl Ref<EntityStore> ref1,
                         @NonNullDecl PlayerRef playerRef,
                         @NonNullDecl World world,
                         @NonNullDecl Store<EntityStore> store) {
    if (ref == null) {
      commandContext.sendMessage(Message.raw("Le joueur ciblé n'existe pas ou n'est pas en ligne."));
      return;
    }
    Player player = store.getComponent(ref, Player.getComponentType());

    if (player == null) {
      commandContext.sendMessage(Message.raw("Le joueur ciblé n'existe pas ou n'est pas en ligne."));
      return;
    }

    int duration = durationArg.get(commandContext);
    String formattedTime = TimeFormatter.formatDuration(duration);

    BsonDocument metadata = new BsonDocument();
    metadata.append("flyTime", new BsonInt32(duration));
    ItemStack item = new ItemStack("flyitem", 1, metadata);
    player.getInventory().getCombinedHotbarFirst().addItemStack(item);

    commandContext.sendMessage(Message.raw("Vous avez envoyé une potion de vol temporaire pour " + formattedTime + " " +
            "à " + playerRef.getUsername() + "!"));
    player.sendMessage(Message.raw("Vous avez reçu une potion de vol temporaire pour " + formattedTime + "!"));
  }
}

