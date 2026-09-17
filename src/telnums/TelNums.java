/*Contributor 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package telnums;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class TelNums {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            String newTel, tel, name = JOptionPane.showInputDialog ("Input any name 'XXX' to stop").toUpperCase();
         while (!name.equals ("XXX"))
         {
            tel = JOptionPane.showInputDialog ("Input the the phone number");
            if (tel.substring(0,3).equals("45-"))
            {
               newTel = "876-" + tel.substring(3);
               System.out.println (name + ": Old number: " + tel + " New Number: " + newTel);
            }
            else if (tel.substring(0,3).equals("47-"))
            {
               newTel = "877-" + tel.substring(3);
               System.out.println (name + ": Old number: " + tel + " New Number: " + newTel);
            }
            name = JOptionPane.showInputDialog ("Input any name 'XXX' to stop").toUpperCase();
    }
    
}
}