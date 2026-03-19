package me.VideoSRC.kits;


import java.util.HashMap;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
/*    */ import org.bukkit.Material;
import org.bukkit.entity.EntityType;
/*    */ import org.bukkit.entity.Player;
import org.bukkit.entity.Wolf;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.metadata.FixedMetadataValue;

import me.VideoSRC.Main;
import me.VideoSRC.api.Habilidade;
/*    */ 
/*    */ public class Tamer implements  Listener
/*    */ {
	public int cd = 25;

	private transient HashMap<String, Long> lastThored = new HashMap();
/*    */   private Main main;
/*    */   static Main plugin;
/*    */   
/*    */   public Tamer(Main main)
/*    */   {
/* 23 */     this.main = main;
/* 24 */     plugin = main;
/*    */   }
/*    */   @EventHandler
public void dano(EntityDamageByEntityEvent e)
{
  if (((e.getEntity() instanceof Wolf)) && ((e.getDamager() instanceof Player)))
  {
   Wolf s = (Wolf)e.getEntity();
    if (s.hasMetadata("GGG2")) {
      e.setDamage(e.getDamage() - 2);
    }
  }
}
/*    */   @EventHandler
public void dano2(EntityDamageByEntityEvent e)
{
  if (((e.getEntity() instanceof Player)) && ((e.getDamager() instanceof Wolf)))
  {
   Wolf s = (Wolf)e.getDamager();
    if (s.hasMetadata("GGG2")) {
     e.setDamage(e.getDamage() + 1.7);
    }
  }
}
  @EventHandler(priority = EventPriority.LOW)
  public void onInteract(PlayerInteractEvent event) {
  	Player p = event.getPlayer();
  	if (event.getItem() == null) {
  		return;
  	}
  	if (!(Habilidade.getAbility(p) == "Tamer")) {
  		return;
  	}	
  	if ((p.getItemInHand().getType() == Material.BONE) && 
  			/*  63 */       (Habilidade.getAbility(p) == "Tamer"))
  			/*     */     {
  		event.setCancelled(true);
  		if (this.lastThored.containsKey(p.getName()) ||

					(((Long) this.lastThored.get(p.getName())).longValue() >= System.currentTimeMillis())) {
  			p.sendMessage(ChatColor.RED + "Você deve esperar para usar novamente essa habilidade!");
  			return;
  		}
			if ((!this.lastThored.containsKey(p.getName())) ||

					(((Long) this.lastThored.get(p.getName())).longValue() < System.currentTimeMillis())) {
				this.lastThored.put(p.getName(), Long.valueOf(System.currentTimeMillis() + this.cd * 1000));
  	      Wolf wolf = (Wolf) p.getWorld().spawnEntity(p.getLocation(), EntityType.WOLF);

  	      Wolf wolf2 = (Wolf) p.getWorld().spawnEntity(p.getLocation(), EntityType.WOLF);

  	      Wolf wolf3 = (Wolf) p.getWorld().spawnEntity(p.getLocation(), EntityType.WOLF);

  	      Wolf wolf4 = (Wolf) p.getWorld().spawnEntity(p.getLocation(), EntityType.WOLF);
  	    wolf.setOwner(p);
  	  wolf2.setOwner(p);
  	 wolf3.setOwner(p);
  	 wolf4.setOwner(p);
  	wolf.setMetadata("GGG2", new FixedMetadataValue(Main.getMain(), Boolean.valueOf(true)));
  	wolf2.setMetadata("GGG2", new FixedMetadataValue(Main.getMain(), Boolean.valueOf(true)));
  	wolf3.setMetadata("GGG2", new FixedMetadataValue(Main.getMain(), Boolean.valueOf(true)));
  	wolf4.setMetadata("GGG2", new FixedMetadataValue(Main.getMain(), Boolean.valueOf(true)));
  	Bukkit.getScheduler().runTaskLater(Main.getMain() , new Runnable() {
	    @Override
	    public void run() {
	   	wolf.remove();
	   	wolf2.remove();
	   	wolf3.remove();
	   	wolf4.remove();
	        }
	    }
	, 10 * 20);
			
  	}}}}
/* Location:              D:\Desktop\video\Minhas Coisas do Desktop\KP-PVPvB12 (1).jar!\me\RafaelAulerDeMeloAraujo\SpecialAbility\ThorKITCOMMAND.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       0.7.1
 */

