/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package heroML;

/**
 *
 * @author Rafael Septa.M
 */
public class Marksman extends Hero {
  
    private int attackSpeed;
    private String rangeAttack;

    public Marksman(String name, String role, double hp, int attackSpeed, String rangeAttack) {
        super(name, role, hp);
        this.attackSpeed = attackSpeed;
        this.rangeAttack = rangeAttack;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Attack Speed: " + attackSpeed);
        System.out.println("Range Attack: " + rangeAttack);
    }
}