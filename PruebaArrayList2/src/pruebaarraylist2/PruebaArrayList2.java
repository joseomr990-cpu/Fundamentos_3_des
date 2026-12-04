/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebaarraylist2;
import java.util.ArrayList;
/**
 *
 * @author Leona
 */
public class PruebaArrayList2 {

    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList<String>personalities = new ArrayList<String>();
        personalities.add("Alan Turing");
        personalities.add("Grace Hopper");
        String name = personalities.get(1);
        System.out.println(name);
        System.out.println("The size of the ArrayLIst is: " + personalities.size());
        personalities.remove(0);
        personalities.set(1, "Margaret Hamilton");
        System.out.println(personalities); 
    }
    
}
