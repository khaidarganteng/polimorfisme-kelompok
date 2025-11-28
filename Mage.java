/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package heroML;

/**
 *
 * @author Rafael Septa.M
 */
public class Mage extends Hero {
    
    private String ultimate;
    private int manaCost; 

    public Mage(String name, String role, double hp, String ultimate, int manaCost) {
        super(name, role, hp);
        this.ultimate = ultimate;
        this.manaCost = manaCost;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Ultimate: " + ultimate);
        System.out.println("Mana Cost: " + manaCost);
    }

    public int getManaCost() {
        return manaCost;
    }
}