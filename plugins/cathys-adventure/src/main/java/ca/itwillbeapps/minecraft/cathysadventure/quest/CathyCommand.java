package ca.itwillbeapps.minecraft.cathysadventure.quest;

import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import ca.itwillbeapps.minecraft.cathysadventure.CathysAdventure;

public class CathyCommand implements CommandExecutor, TabCompleter {
    private final CathysAdventure plugin;

    public CathyCommand(CathysAdventure plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender s, Command c, String l, String[] a) {
//         if (!s.hasPermission("cathysadventure.admin")) { s.sendMessage("No permission."); return true; }
//         var st = plugin.state();
//         if (a.length == 0) return false;
//         switch (a[0].toLowerCase()) {
//             case "set" -> {
//                 Player p = a.length > 1 ? Bukkit.getPlayer(a[1]) : null;
//                 if (p == null) { s.sendMessage("Usage: /cathy set <online player>"); return true; }
//                 st.cathy = p.getUniqueId();
//                 if (st.stage == QuestState.Stage.NOT_STARTED) st.stage = QuestState.Stage.EVEREST_WILD;
//                 st.save();
//                 s.sendMessage(Component.text("Cathy is now " + p.getName()));
//             }
//             case "everest" -> {
//                 Player cathy = st.cathy();
//                 if (cathy == null) { s.sendMessage("Set Cathy first."); return true; }
//                 var old = plugin.everest().find();
//                 if (old != null) old.remove();
//                 st.stage = QuestState.Stage.EVEREST_WILD;
//                 plugin.everest().spawnWildNear(cathy);
//                 s.sendMessage("Wild Everest spawned.");
//             }
//             case "stage" -> {
//                 try { st.stage = QuestState.Stage.valueOf(a[1].toUpperCase()); st.save(); s.sendMessage("Stage: " + st.stage); }
//                 catch (Exception e) { s.sendMessage("Stages: NOT_STARTED, EVEREST_WILD, EVEREST_TAMED, GROGU_FREED"); }
//             }
//             case "cheese" -> {
//                 if (s instanceof Player p) p.getInventory().addItem(plugin.cheese().create(8));
//             }
//             case "grogu" -> {
//                 if (s instanceof Player p) {
//                     plugin.grogu().spawn(p.getLocation().add(0, 2, 0));
//                     st.stage = QuestState.Stage.GROGU_FREED;
//                     st.save();
//                 }
//             }
//             case "obelix" -> {
//                 Player cathy = st.cathy();
//                 if (cathy != null) plugin.everest().spawnObelix(cathy.getLocation());
//             }
//             case "status" -> s.sendMessage("Stage=" + st.stage + " cathy=" + st.cathy + " everest=" + st.everest
//                     + " jail=" + st.jail + " grogu=" + st.groguBox);
//             case "reset" -> {
//                 var w = plugin.everest().find();
//                 if (w != null) w.remove();
//                 plugin.grogu().remove();
//                 st.reset();
//                 s.sendMessage("Quest reset (Cathy kept).");
//             }
//             default -> { return false; }
//         }
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender s, Command c, String l, String[] a) {
//         if (a.length == 1) return List.of("set", "everest", "status", "stage", "cheese", "grogu", "obelix", "reset");
//         if (a.length == 2 && a[0].equalsIgnoreCase("stage"))
//             return List.of("NOT_STARTED", "EVEREST_WILD", "EVEREST_TAMED", "GROGU_FREED");
        return List.of();
    }
}
