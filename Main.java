package heroML;

import java.util.ArrayList;

public class Main {

    public static void printHeroInfo(Hero h) {
        h.showInfo(); 
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {

        Hero fighter = new Figther("Balmond", "Fighter", 2800, "Cyclone Sweep", 7);
        Hero mage = new Mage("Kagura", "Mage", 2400, "Yin Yang Overturn", 80);
        Hero marksman = new Marksman("Layla", "Marksman", 2200, 95, "Long Range Shot");

       
        ArrayList<Hero> daftar = new ArrayList<>();
        daftar.add(fighter);
        daftar.add(mage);
        daftar.add(marksman);

       
        for (Hero h : daftar) {
            printHeroInfo(h);

         
            if (h instanceof Mage) {
                Mage m = (Mage) h;
                System.out.println("Akses spesifik Mage → Mana Cost: " + m.getManaCost());
            }
        }
    }
}