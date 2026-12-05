package me.vovanov.economy.services;

import me.vovanov.economy.model.ATM;
import me.vovanov.economy.repositories.ATMRepository;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ATMService {
    private final List<ATM> ATMList = new ArrayList<>();
    private final ATMRepository repository;

    public ATMService(ATMRepository repo) {
        this.repository = repo;
        ATMList.addAll(repo.loadAllATMs());
    }

    public boolean isNearATM(Player player) {
        if (ATMList.isEmpty()) return false;
        int ATMRadius = ConfigService.getInstance().getAtmRadius();
        long ATMRadiusSquared = (long) ATMRadius * ATMRadius;
        Location playerLocation = player.getLocation();
        String worldName = playerLocation.getWorld().getName();
        long px = playerLocation.getBlockX();
        long py = playerLocation.getBlockY();
        long pz = playerLocation.getBlockZ();

        for (ATM atm : ATMList) {
            if (!worldName.equals(atm.worldName())) continue;

            long dx = atm.x() - px;
            long dy = atm.y() - py;
            long dz = atm.z() - pz;
            if ((dx*dx + dy*dy + dz*dz) <= ATMRadiusSquared) {
                return true;
            }
        }
        return false;
    }

    public ATM createATM(int x, int y, int z, String worldName) {
        ATM newATM = repository.createATM(worldName, x, y, z);
        if (newATM != null) ATMList.add(newATM);
        return newATM;
    }

    public void removeATM(int id) {
        repository.deleteATM(id);
        ATMList.removeIf(atm -> atm.id() == id);
    }

    public List<ATM> getATMList() {
        return Collections.unmodifiableList(ATMList);
    }
}
