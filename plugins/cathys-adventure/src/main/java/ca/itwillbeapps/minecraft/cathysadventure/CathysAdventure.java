package ca.itwillbeapps.minecraft.cathysadventure;

import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import ca.itwillbeapps.minecraft.cathysadventure.companion.CompanionMovement;
import ca.itwillbeapps.minecraft.cathysadventure.companion.greatpyrenees.GreatPyreneesManager;
import ca.itwillbeapps.minecraft.cathysadventure.companion.grogu.GroguManager;
import ca.itwillbeapps.minecraft.cathysadventure.items.cheese.CheeseManager;
import ca.itwillbeapps.minecraft.cathysadventure.items.maps.MapsManager;
import ca.itwillbeapps.minecraft.cathysadventure.player.PlayerManager;

public class CathysAdventure extends JavaPlugin implements Listener {
    private Keys keys;

    private PlayerManager playerManager;
    private CheeseManager cheeseManager;
    private MapsManager mapsManager;
    private CompanionMovement companionMovement;
    private GroguManager groguManager;
    private GreatPyreneesManager greatPyreneesManager;

    @Override
    public void onEnable() {
        saveResource("config.yml", false);

        keys = new Keys(this);

        playerManager = new PlayerManager(this);
        playerManager.initialize();

        cheeseManager = new CheeseManager(this);
        cheeseManager.initialize();

        mapsManager = new MapsManager(this);
        mapsManager.initialize();

        companionMovement = new CompanionMovement();

        groguManager = new GroguManager(this, playerManager, companionMovement);
        groguManager.initialize();

        greatPyreneesManager = new GreatPyreneesManager(this, playerManager, groguManager, cheeseManager.getCheeseItem(),
            mapsManager.getObelixMapItem(), mapsManager.getGroguMapItem(), companionMovement);
        greatPyreneesManager.initialize();

        // var cmd = getCommand("cathy"); // declare in plugin.yml
        // if (cmd != null) {
        //     var c = new CathyCommand(this);
        //     cmd.setExecutor(c);
        //     cmd.setTabCompleter(c);
        // }

        getLogger().info("Cathy's Adventure enabled");
    }

    @Override
    public void onDisable() {
        playerManager.cleanUp();
        cheeseManager.cleanUp();
        mapsManager.cleanUp();
        groguManager.cleanUp();
        greatPyreneesManager.cleanUp();
        // forceLift.releaseAll();
    }

    /**
     * Returns all the namespaced keys for the plugin.
     *
     * @return The plugin namespaced keys
     */
    public Keys getKeys() {
        return keys;
    }
}


/*
TODO for launch (5)

1. Models / textures
  a) Create a satisfying Everest SD appearance
  b) Create a satisfying Obélix SD appearance
  c) Create a satisfying puppy SD appearance
  d) Create a satisfying Grogu SD appearance
  e) Create a satisfying metal bead SD appearance

2. Post launch / improvements (17)
  a) Grogu will force lift non-boss enemies that damage Cathy for 3 seconds, raising them 2 blocks off the ground, preventing them from attacking. This has a 30 seconds cooldown.
  b) Grogu can force lift Cathy to save her from a bad fall (high fall that would cause death, or fall in lava or in the void). He slowly lifts her back to solid ground
  c) Grogu can force heal Cathy for her full health over 3 seconds, with a message appearing in chat. This has a 10 minutes cooldown, and is only triggered when Cathy is below half health
  d) Once a day, Grogu can meditate and force scout to find a specific biome or structure from a preset list (not sure how to best present this or interface with Cathy). Only Cathy can ask him to do this, and he will generate a map item that leads to the desired location
  e) Handle SD / HD split for Cathy
  f) Create a satisfying Everest HD appearance
  g) Create a satisfying Obélix HD appearance
  h) Create a satisfying puppy HD appearance
  i) Create a satisfying Grogu HD appearance
  j) Create a satisfying Cheese HD appearance
  k) Create the playing ball entity (make it immortal like the horn)
  l) Implement play ball behavior (not if in combat or enraged, only Cathy, only 1 ball, nearest GP)
  m) Create a satisfying play ball SD appearance
  n) Create a satisfying play ball HD appearance
  o) Create a satisfying metal bead HD appearance
  p) Grogu's metal bead can be retrieved by Cathy only
  q) If the metal bead is thrown or dropped, Grogu will force lift it back to his inventory
*/
