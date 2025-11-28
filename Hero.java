/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package heroML;

/**
 *
 * @author Rafael Septa.M
 */
public class Hero {
    
    protected String name;
    protected String role;
    protected double hp;

    public Hero(String name, String role, double hp) {
        this.name = name;
        this.role = role;
        this.hp = hp;
    }

    public void showInfo() {
        System.out.println("Nama: " + name);
        System.out.println("Role: " + role);
        System.out.println("HP: " + hp);
    }
}