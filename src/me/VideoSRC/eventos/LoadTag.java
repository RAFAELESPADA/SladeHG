package me.VideoSRC.eventos;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.module.staffmod.StaffModModule;
import com.lunarclient.apollo.player.ApolloPlayer;

import me.VideoSRC.Main;
import me.VideoSRC.menus.GuiRank;
import me.VideoSRC.menus.MenuKits1;

public class LoadTag implements Listener {

    StaffModModule staffmodule = Apollo.getModuleManager().getModule(StaffModModule.class);

	@EventHandler(priority = EventPriority.MONITOR)
	public void Stats(PlayerInteractEvent e) {
		Player p = e.getPlayer();
		if ((Main.PreGame) && (p.getItemInHand().getType() == Material.DAYLIGHT_DETECTOR)
				&& ((e.getAction() == Action.RIGHT_CLICK_AIR) || (e.getAction() == Action.RIGHT_CLICK_BLOCK))) {
			;
			GuiRank.GuiRanks(p);
			p.playSound(p.getLocation(), Sound.LEVEL_UP, 1.0F, 1.0F);
		}
	}

	@EventHandler(priority = EventPriority.MONITOR)
	public void Kits(PlayerInteractEvent e) {
		Player p = e.getPlayer();
		if ((Main.PreGame) && (p.getItemInHand().getType() == Material.CHEST)
				&& ((e.getAction() == Action.RIGHT_CLICK_AIR) || (e.getAction() == Action.RIGHT_CLICK_BLOCK))) {
			MenuKits1.InventarioKitsGui(p);
			p.playSound(p.getLocation(), Sound.LEVEL_UP, 1.0F, 1.0F);
		}
	}
	  public void ativarModoStaff(Player player) {
	    	ApolloPlayer p = Apollo.getPlayerManager().getPlayer(player.getUniqueId()).get();
	    	if (p == null) {
	    		return;
	    	}
	    	staffmodule.enableAllStaffMods(p);
	            player.sendMessage("§aModo Staff do Lunar Client ativado automaticamente!");
	       
	    }
	    @EventHandler
	    public void aoMudarDeGamemode(PlayerGameModeChangeEvent event) {
	        Player player = event.getPlayer();
	        if (!player.hasPermission("kombo.cmd.report")) {
	        	return;
	        }
	        // Se ele entrar no Criativo, ativa as ferramentas do Lunar Staff Mod
	        if (event.getNewGameMode() == GameMode.CREATIVE) {
	        	ativarModoStaff(player);
	        }
	    }
	    @EventHandler
	    public void aoClicarNoJogador(PlayerInteractEntityEvent event) {
	        if (!(event.getRightClicked() instanceof Player)) return;
	        
	        Player staff = event.getPlayer();
	        Player alvo = (Player) event.getRightClicked();
if (!staff.hasPermission("kombo.cmd.report")) {
	return;
}
if (alvo.hasPermission("kombo.cmd.report")) {
	return;
}
if (staff.getGameMode() != GameMode.CREATIVE) {
  return;
}
boolean isCitizensNPC = alvo.hasMetadata("NPC");
if (isCitizensNPC) {
	return;
}
ItemStack item = staff.getItemInHand();

if (item != null && item.getType() != Material.AIR) {
  return;
}

	            abrirMenuPunicao(staff, alvo);
	       
	    }
	    public void abrirMenuPunicao(Player staff, Player alvo) {
	        Inventory gui = Bukkit.createInventory(null, 9, "Punição: " + alvo.getName());

	        // Botão de BAN (Lã Vermelha)
	        ItemStack ban = new ItemStack(Material.REDSTONE);
	        ItemMeta banMeta = ban.getItemMeta();
	        banMeta.setDisplayName("§c§lBANIR " + alvo.getName() + " POR USO DE TRAPAÇAS");
	        ban.setItemMeta(banMeta);

	        // Botão de MUTE (Lã Amarela)
	        ItemStack mute = new ItemStack(Material.REDSTONE_ORE);
	        ItemMeta muteMeta = mute.getItemMeta();
	        muteMeta.setDisplayName("§e§lMUTAR " + alvo.getName() + " POR SPAM");
	        mute.setItemMeta(muteMeta);
	        
	        ItemStack mute2 = new ItemStack(Material.BOOK);
	        ItemMeta muteMeta2 = mute2.getItemMeta();
	        muteMeta2.setDisplayName("§e§lBANIR " + alvo.getName() + " POR DIVULGAÇÃO DE SERVIDORES");
	        mute2.setItemMeta(muteMeta2);
	        // Botão de MUTE (Lã Amarela)
	        ItemStack mute3 = new ItemStack(Material.STICK);
	        ItemMeta mute3Meta = mute3.getItemMeta();
	        mute3Meta.setDisplayName("§e§lMUTAR " + alvo.getName() + " POR OFENSA");
	        mute3.setItemMeta(mute3Meta);
	        // Botão de KICK (Lã Branca)
	        ItemStack kick = new ItemStack(Material.WOOL);
	        ItemMeta kickMeta = kick.getItemMeta();
	        kickMeta.setDisplayName("§f§lKICKAR " + alvo.getName());
	        kick.setItemMeta(kickMeta);

	        gui.setItem(0, ban);
	        gui.setItem(4, mute);
	        gui.setItem(6, mute2);
	        gui.setItem(8, mute3);
	        gui.setItem(2, kick);


	        staff.openInventory(gui);
	    }
	    @EventHandler
	    public void aoClicarNoMenu(InventoryClickEvent event) {
	        if (!event.getView().getTitle().startsWith("Punição: ")) return;
	        
	        event.setCancelled(true); // Impede o staff de pegar o item
	        Player staff = (Player) event.getWhoClicked();
	        String alvoNome = event.getView().getTitle().replace("Punição: ", "");
	        
	        if (event.getCurrentItem() == null) return;

	        switch (event.getCurrentItem().getType()) {
	            case REDSTONE:
	                staff.performCommand("ban " + alvoNome + " all null Uso de Trapaças");
	                staff.closeInventory();
	                break;
	            case REDSTONE_ORE:
	                staff.performCommand("tempmute " + alvoNome + " 3d all null Spam/Chat");
	                staff.closeInventory();
	                break;
	            case STICK:
	                staff.performCommand("tempmute " + alvoNome + " 7d all null Ofensa");
	                staff.closeInventory();
	                break;
	            case BOOK:
	                staff.performCommand("ban " + alvoNome + " all null Divulgação de Servidores");
	                staff.closeInventory();
	                break;
	            case WOOL:
	                staff.performCommand("kick " + alvoNome + " Comportamento inadequado");
	                staff.closeInventory();
	                break;
			default:
				break;
	        }
	    }
	@EventHandler(priority = EventPriority.MONITOR)
	public void Shop(PlayerInteractEvent e) {
		Player p = e.getPlayer();
		if ((Main.PreGame) && (p.getItemInHand().getType() == Material.STORAGE_MINECART)
				&& ((e.getAction() == Action.RIGHT_CLICK_AIR) || (e.getAction() == Action.RIGHT_CLICK_BLOCK))) {
			p.openInventory(me.VideoSRC.menus.Shop.shop);
			p.playSound(p.getLocation(), Sound.LEVEL_UP, 1.0F, 1.0F);
		}
	}

	

	}
