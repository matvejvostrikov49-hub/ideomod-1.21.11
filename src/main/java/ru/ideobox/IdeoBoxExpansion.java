package ru.ideobox;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.*;
public final class IdeoBoxExpansion extends PlaceholderExpansion {
 private final IdeoBoxPlugin plugin;private final MiningStorage storage;
 public IdeoBoxExpansion(IdeoBoxPlugin p,MiningStorage s){plugin=p;storage=s;}
 @Override public @NotNull String getIdentifier(){return "block";}
 @Override public @NotNull String getAuthor(){return "IdeoBox";}
 @Override public @NotNull String getVersion(){return plugin.getDescription().getVersion();}
 @Override public boolean persist(){return true;}
 @Override public String onRequest(OfflinePlayer p,@NotNull String params){
  if(params.equalsIgnoreCase("mined"))return p==null?"0":String.valueOf(storage.mined(p.getUniqueId()));
  if(params.matches("mined_[1-9][0-9]*"))return String.valueOf(storage.amountAt(pos(params.substring(6))));
  if(params.matches("name_[1-9][0-9]*")){String n=storage.nameAt(pos(params.substring(5)));return n.isEmpty()?"—":n;}
  return null;
 }
 private int pos(String s){try{return Integer.parseInt(s);}catch(NumberFormatException e){return -1;}}
}
