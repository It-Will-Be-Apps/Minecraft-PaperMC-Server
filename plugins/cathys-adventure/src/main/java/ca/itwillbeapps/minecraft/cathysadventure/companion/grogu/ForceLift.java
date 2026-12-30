package ca.itwillbeapps.minecraft.cathysadventure.companion.grogu;
// package ca.itwillbeapps.minecraft.cathysadventure.grogu;

// import java.util.ArrayList;
// import java.util.HashMap;
// import java.util.Map;
// import java.util.UUID;

// import org.bukkit.Location;
// import org.bukkit.Particle;
// import org.bukkit.entity.Mob;
// import org.bukkit.persistence.PersistentDataType;
// import org.bukkit.scheduler.BukkitRunnable;
// import org.bukkit.scheduler.BukkitTask;
// import org.bukkit.util.Vector;

// import ca.itwillbeapps.minecraft.cathysadventure.CathysAdventure;
// import ca.itwillbeapps.minecraft.cathysadventure.Settings;

// /** Holds a mob ~1.6 blocks in the air with its AI off so it can't attack. A PDC tag lets us undo it after a crash. */
// public class ForceLift {
//     private final CathysAdventure plugin;
//     private final Map<UUID, BukkitTask> active = new HashMap<>();

//     public ForceLift(CathysAdventure plugin) { this.plugin = plugin; }

//     public boolean isActive(UUID id) { return active.containsKey(id); }

//     public void lift(Mob m) {
//         if (active.containsKey(m.getUniqueId())) return;
//         m.getPersistentDataContainer().set(plugin.keys().lifted, PersistentDataType.BYTE, (byte) 1);
//         m.setTarget(null);
//         m.setAware(false);      // no AI actions (can't attack), but still takes damage/knockback
//         m.setGravity(false);
//         final double targetY = m.getLocation().getY() + 1.6;

//         BukkitTask t = new BukkitRunnable() {
//             int n = 0;
//             @Override public void run() {
//                 if (!m.isValid()) { release(m); cancel(); return; }
//                 Location l = m.getLocation();
//                 if (l.getY() < targetY) { l.add(0, 0.12, 0); m.teleport(l); }
//                 else m.setVelocity(new Vector(0, 0, 0));
//                 m.getWorld().spawnParticle(Particle.ELECTRIC_SPARK,
//                         m.getLocation().add(0, m.getHeight() / 2, 0), 2, 0.3, 0.3, 0.3, 0);
//                 if (++n >= Settings.LIFT_TICKS) { release(m); cancel(); }
//             }
//         }.runTaskTimer(plugin, 0L, 1L);
//         active.put(m.getUniqueId(), t);
//     }

//     private void release(Mob m) {
//         active.remove(m.getUniqueId());
//         if (!m.isValid()) return;
//         m.setAware(true);
//         m.setGravity(true);
//         m.getPersistentDataContainer().remove(plugin.keys().lifted);
//     }

//     public void releaseAll() {
//         // Called on disable: restore every held mob.
//         for (var id : new ArrayList<>(active.keySet())) {
//             var e = plugin.getServer().getEntity(id);
//             active.get(id).cancel();
//             if (e instanceof Mob m) release(m);
//         }
//         active.clear();
//     }
// }
