package ru.ideobox;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.*;import java.util.*;
public final class MiningStorage {
 private final IdeoBoxPlugin plugin; private final Map<UUID,Entry> data=new HashMap<>(); private File file;
 public MiningStorage(IdeoBoxPlugin p){plugin=p;}
 public synchronized void load(){
  data.clear();file=new File(plugin.getDataFolder(),"data.yml");if(!file.exists())return;
  var y=YamlConfiguration.loadConfiguration(file);
  for(String k:y.getKeys(false))try{UUID id=UUID.fromString(k);data.put(id,new Entry(y.getString(k+".name","Unknown"),Math.max(0,y.getLong(k+".mined"))));}catch(IllegalArgumentException ignored){}
 }
 public synchronized void addMined(UUID id,String name,long n){Entry e=data.getOrDefault(id,new Entry(name,0));data.put(id,new Entry(name,e.amount+n));}
 public synchronized long mined(UUID id){Entry e=data.get(id);return e==null?0:e.amount;}
 public synchronized List<Entry> getTop(){List<Entry> l=new ArrayList<>(data.values());l.sort(Comparator.comparingLong(Entry::amount).reversed().thenComparing(Entry::name,String.CASE_INSENSITIVE_ORDER));return l;}
 public synchronized String nameAt(int n){var l=getTop();return n>0&&n<=l.size()?l.get(n-1).name:"";}
 public synchronized long amountAt(int n){var l=getTop();return n>0&&n<=l.size()?l.get(n-1).amount:0;}
 public synchronized void save(){
  if(file==null)file=new File(plugin.getDataFolder(),"data.yml");plugin.getDataFolder().mkdirs();var y=new YamlConfiguration();
  data.forEach((id,e)->{y.set(id+".name",e.name);y.set(id+".mined",e.amount);});
  try{y.save(file);}catch(IOException ex){plugin.getLogger().severe("Could not save data.yml: "+ex.getMessage());}
 }
 public record Entry(String name,long amount){}
}
