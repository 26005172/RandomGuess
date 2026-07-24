
package randomguess.java;

import javax.swing.JOptionPane;


public class RandomGuessJava {

    
    public static void main(String[] args) {
      
    JOptionPane.showMessageDialog(null, "Think of a number between 1 and 10"); 
    
    JOptionPane.showMessageDialog(null, "The number is " + (1 + (int)(Math.random() * 10)));
        
        System.out.println("Your guess was two values off, better luck next time.");   
        
        
    }
    
}
