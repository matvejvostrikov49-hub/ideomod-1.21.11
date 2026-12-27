package ru.ideobox;
import org.bukkit.ChatColor;
import org.bukkit.command.*;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Objects;
public final class IdeoBoxPlugin extends JavaPlugin {
 private MiningStorage storage;
 public void onEnable() {
  saveDefaultConfig(); storage=new MiningStorage(this); storage.load();
  getServer().getPluginManager().registerEvents(new MiningListener(storage),this);
  Objects.requireNonNull(getCommand("ideobox")).setExecutor(this);
  Objects.requireNonNull(getCommand("blocktop")).setExecutor(this);
  if(getServer().getPluginManager().getPlugin("PlaceholderAPI")!=null) new IdeoBoxExpansion(this,storage).register();
  getLogger().info("IdeoBox enabled.");
 }
 public void onDisable(){if(storage!=null)storage.save();}
 public boolean onCommand(CommandSender s,Command c,String l,String[] a){
  if(c.getName().equalsIgnoreCase("blocktop")){showTop(s,a);return true;}
  if(a.length==0){sendRaw(s,"&7Usage: /ideobox <top|reload>");return true;}
  if(a[0].equalsIgnoreCase("reload")){
   if(!s.hasPermission("ideobox.admin")){sendRaw(s,"&cYou do not have permission.");return true;}
   reloadConfig();storage.load();sendRaw(s,"&aConfiguration and data reloaded.");return true;
  }
  if(a[0].equalsIgnoreCase("top")){showTop(s,a.length>1?new String[]{a[1]}:new String[0]);return true;}
  sendRaw(s,"&7Usage: /ideobox <top|reload>");return true;
 }
 private void showTop(CommandSender s,String[] a){
  int page=1; if(a.length>0)try{page=Integer.parseInt(a[0]);}catch(NumberFormatException e){sendRaw(s,getConfig().getString("messages.invalid-page"));return;}
  int per=Math.max(1,getConfig().getInt("leaderboard.entries-per-page",10));
  var top=storage.getTop(); int pages=Math.max(1,(top.size()+per-1)/per);
  if(page<1||page>pages){sendRaw(s,getConfig().getString("messages.invalid-page"));return;}
  sendRaw(s,getConfig().getString("messages.top-title"));
  for(int i=(page-1)*per;i<Math.min(page*per,top.size());i++){
   var e=top.get(i); sendRaw(s,getConfig().getString("messages.top-entry").replace("%position%",String.valueOf(i+1)).replace("%player%",e.name()).replace("%amount%",String.valueOf(e.amount())));
  }
  if(top.isEmpty())sendRaw(s,getConfig().getString("messages.top-empty"));
 }
 private void sendRaw(CommandSender s,String m){s.sendMessage(ChatColor.translateAlternateColorCodes('&',getConfig().getString("messages.prefix","&4IdeoBox ")+(m==null?"":m)));}
}
