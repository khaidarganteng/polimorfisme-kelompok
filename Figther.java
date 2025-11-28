/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package heroML;

/**
 *
 * @author Rafael Septa.M
 */
public class Figther extends Hero {
    private String skillName;
    private int cooldown;
  
    public Figther(String name, String role, double hp, String skillName, int cooldown) {
        super(name, role, hp);
        this.skillName = skillName;
        this.cooldown = cooldown;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Skill: " + skillName);
        System.out.println("Cooldown: " + cooldown + " detik");
    }
}