package ru.ideobox;
import org.bukkit.event.*;
import org.bukkit.event.block.BlockBreakEvent;
public final class MiningListener implements Listener {
 private final MiningStorage storage;
 public MiningListener(MiningStorage s){storage=s;}
 @EventHandler public void onBreak(BlockBreakEvent e){if(!e.isCancelled())storage.addMined(e.getPlayer().getUniqueId(),e.getPlayer().getName(),1);}
}
