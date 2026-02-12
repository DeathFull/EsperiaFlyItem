package fr.deathfull;

import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import fr.deathfull.commands.FlyCommand;
import fr.deathfull.interactions.AddFlyInteraction;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class EsperiaFlyItem extends JavaPlugin {

  public EsperiaFlyItem(@NonNullDecl JavaPluginInit init) {
    super(init);
  }

  @Override
  protected void setup() {
    this.getLogger().atInfo().log("=================================");
    this.getLogger().atInfo().log("  EsperiaFlyItem v1.0.0");
    this.getLogger().atInfo().log("  Initialisation du plugin...");
    this.getLogger().atInfo().log("=================================");

    this.getCodecRegistry(Interaction.CODEC)
            .register("fly_item_interaction", AddFlyInteraction.class, AddFlyInteraction.CODEC);

    registerCommands();

    this.getLogger().atInfo().log("✓ Plugin EsperiaFlyItem activé avec succès!");
  }

  @Override
  protected void shutdown() {
    this.getLogger().atInfo().log("Plugin EsperiaFlyItem désactivé!");
  }

  private void registerCommands() {
    this.getCommandRegistry().registerCommand(new FlyCommand());

    this.getLogger().atInfo().log("✓ Commande enregistrée: /giveflyitem");
  }

}
