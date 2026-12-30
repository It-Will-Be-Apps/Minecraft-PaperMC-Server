package ca.itwillbeapps.minecraft.cathysadventure.companion.grogu;
// package ca.itwillbeapps.minecraft.cathysadventure.grogu;

// import java.util.EnumSet;
// import java.util.Set;

// import org.bukkit.Bukkit;
// import org.bukkit.FluidCollisionMode;
// import org.bukkit.GameMode;
// import org.bukkit.Location;
// import org.bukkit.Material;
// import org.bukkit.Particle;
// import org.bukkit.Sound;
// import org.bukkit.World;
// import org.bukkit.block.Block;
// import org.bukkit.entity.Player;
// import org.bukkit.potion.PotionEffect;
// import org.bukkit.potion.PotionEffectType;
// import org.bukkit.scheduler.BukkitRunnable;
// import org.bukkit.util.RayTraceResult;
// import org.bukkit.util.Vector;

// import ca.itwillbeapps.minecraft.cathysadventure.CathysAdventure;
// import ca.itwillbeapps.minecraft.cathysadventure.Settings;
// import net.kyori.adventure.text.Component;
// import net.kyori.adventure.text.format.NamedTextColor;

// /** Catches Cathy before a lethal fall / lava landing and floats her to safe ground. */
// public class FallRescue {
//     private static final Set<Material> DANGER = EnumSet.of(Material.MAGMA_BLOCK, Material.CACTUS,
//             Material.CAMPFIRE, Material.SOUL_CAMPFIRE, Material.FIRE, Material.SOUL_FIRE,
//             Material.SWEET_BERRY_BUSH, Material.WITHER_ROSE, Material.POWDER_SNOW, Material.COBWEB);

//     private final CathysAdventure plugin;
//     private boolean active;
//     private int readyAt;
//     private Location lastSafe;

//     public FallRescue(CathysAdventure plugin) { this.plugin = plugin; }

//     @SuppressWarnings("deprecation")
//     public void rememberSafe(Player c) {
//         if (c.isOnGround() && !c.isInWater() && c.getLocation().getBlock().getType() != Material.LAVA) {
//             lastSafe = c.getLocation().clone();
//         }
//     }

//     /** Call every ~2 ticks. */
//     public void check(Player c) {
//         if (active || Bukkit.getCurrentTick() < readyAt) return;
//         GameMode gm = c.getGameMode();
//         if (gm == GameMode.CREATIVE || gm == GameMode.SPECTATOR || c.isGliding() || c.isFlying() || c.isInWater()) return;

//         Location l = c.getLocation();
//         World w = l.getWorld();
//         boolean inLava = l.getBlock().getType() == Material.LAVA;
//         boolean falling = c.getFallDistance() > 3 && c.getVelocity().getY() < -0.4;
//         if (!inLava && !falling) return;

//         if (!inLava) {
//             RayTraceResult r = w.rayTraceBlocks(l, new Vector(0, -1, 0), 320, FluidCollisionMode.ALWAYS, true);
//             if (r == null || r.getHitBlock() == null) {
//                 if (l.getY() > w.getMinHeight() + 12) return;           // falling into the void: catch near the bottom
//             } else {
//                 Material t = r.getHitBlock().getType();
//                 double dist = l.getY() - r.getHitPosition().getY();
//                 if (dist > 12) return;                                   // not close yet
//                 if (t != Material.LAVA) {
//                     if (Settings.SOFT_LANDING.contains(t)) return;       // water etc.
//                     double hp = c.getHealth() + c.getAbsorptionAmount();
//                     if (c.getFallDistance() + dist - 3 < hp - 1) return; // survivable
//                 }
//             }
//         }
//         start(c);
//     }

//     private void start(Player c) {
//         active = true;
//         Location target = findSafe(c.getLocation());
//         if (target == null) target = lastSafe != null ? lastSafe : c.getWorld().getSpawnLocation();
//         final Location dest = target;

//         c.sendMessage(Component.text("Grogu catches " + c.getName() + " with the Force!", NamedTextColor.GREEN));
//         c.getWorld().playSound(c.getLocation(), Sound.ENTITY_ALLAY_ITEM_GIVEN, 1f, 0.8f);

//         new BukkitRunnable() {
//             int n = 0;
//             @Override public void run() {
//                 if (!c.isOnline() || c.isDead() || n++ > 100) { finish(c, dest); cancel(); return; }
//                 c.setFallDistance(0);
//                 Location cur = c.getLocation();
//                 double dx = dest.getX() - cur.getX(), dz = dest.getZ() - cur.getZ();
//                 double horiz = Math.sqrt(dx * dx + dz * dz);
//                 Vector v;
//                 if (cur.getY() < dest.getY() + 1.2 && horiz > 0.7) v = new Vector(0, 0.5, 0);          // rise first
//                 else if (horiz > 0.7) v = new Vector(dx / horiz * 0.45, Math.max(-0.1, (dest.getY() + 1.2 - cur.getY()) * 0.1), dz / horiz * 0.45);
//                 else { finish(c, dest); cancel(); return; }
//                 c.setVelocity(v);
//                 c.getWorld().spawnParticle(Particle.END_ROD, cur.add(0, 1, 0), 3, 0.3, 0.5, 0.3, 0.01);
//             }
//         }.runTaskTimer(plugin, 0L, 1L);
//     }

//     private void finish(Player c, Location dest) {
//         if (c.isOnline() && !c.isDead()) {
//             if (c.getLocation().distanceSquared(dest) > 4) c.teleport(dest);
//             c.setVelocity(new Vector(0, 0, 0));
//             c.setFallDistance(0);
//             c.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 100, 0));
//         }
//         active = false;
//         readyAt = Bukkit.getCurrentTick() + Settings.RESCUE_COOLDOWN;
//     }

//     private Location findSafe(Location o) {
//         World w = o.getWorld();
//         int ox = o.getBlockX(), oz = o.getBlockZ();
//         int top = Math.min(w.getMaxHeight() - 3, o.getBlockY() + 4);
//         int bottom = Math.max(w.getMinHeight() + 1, o.getBlockY() - 50);
//         Location best = null;
//         int bd = Integer.MAX_VALUE;
//         for (int dx = -10; dx <= 10; dx++) {
//             for (int dz = -10; dz <= 10; dz++) {
//                 int d2 = dx * dx + dz * dz;
//                 if (d2 > 100 || d2 >= bd) continue;
//                 for (int y = top; y >= bottom; y--) {
//                     Block b = w.getBlockAt(ox + dx, y, oz + dz);
//                     if (standable(b)) { best = b.getLocation().add(0.5, 1, 0.5); bd = d2; break; }
//                 }
//             }
//         }
//         return best;
//     }

//     private boolean standable(Block b) {
//         Material t = b.getType();
//         if (!t.isSolid() || DANGER.contains(t)) return false;
//         Block a1 = b.getRelative(0, 1, 0), a2 = b.getRelative(0, 2, 0);
//         return a1.isPassable() && a2.isPassable() && !a1.isLiquid() && !a2.isLiquid() && !DANGER.contains(a1.getType());
//     }
// }
