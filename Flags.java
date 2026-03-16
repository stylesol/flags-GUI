import ecs100.*; // impoirting ecs library
import java.awt.Color; // note spellinh
/**
 * Write a description of class Flags here.
 *
 * @author Olivia Styles
 * @version 17 March
 */

public class Flags
    {
    //fields
    private final double STICK = 200.0; // lenght of flagpole
    private final double X = 200.0; // horizonal centre of flag
    private final double Y = 180.0; // vertical centre of flag
    private final double LENGTH = 100.0;
    private final double WIDTH = 200.0;
    private final double X2 = 400.0; // new horizonal centre of flag 2
    private final double Y2 = 400.0; // new vertical centre of flag 2
    
    /**
     * Constuctor for loliipop GUI
     */
    public Flags() {
        // boiler plate code
        UI.initialise(); // set up GUI window
        
        UI.addButton("Quit", UI::quit); // predefined method to quit GUI
        //use tthis spot to run code     
        this.flag1(); 
        this.flag2(); 
    }
    // methods
    /**
     * Draw a flag - french flag
     */
    public void flag1(){
        // Draw pole
        UI.setColor(Color.gray);
        UI.setLineWidth(20.0);
        UI.drawLine(X, Y -100 , X, Y+STICK);
        
        // draw the flag
        UI.setColor(Color.blue); // stripe 1
        UI.fillRect(X, Y-(WIDTH/2), LENGTH, WIDTH);
        
        UI.setColor(Color.white); // stripe 2
        UI.fillRect(X + LENGTH, Y-(WIDTH/2), LENGTH, WIDTH);
        
        
        UI.setColor(Color.red); // stripe 3
        UI.fillRect(X + 2* LENGTH, Y-(WIDTH/2), LENGTH, WIDTH);
    }
    
    /**
     * Draw a new flag
     */
    public void flag2(){
        // Draw pole
        UI.setColor(Color.gray);
        UI.setLineWidth(20.0);
        // move line outward so i cn see both flags
        UI.drawLine(X2, Y2-100 , X2, Y2+STICK);
        
        // draw the flag
        UI.setColor(Color.black); // stripe 1
        UI.fillRect(X2, Y2, LENGTH, WIDTH / 3.0);
        
        UI.setColor(Color.red); // stripe 2
        UI.fillRect(X2 + LENGTH, Y2 -WIDTH, LENGTH, (WIDTH / 3.0) * 2);
        
        
        UI.setColor(Color.yellow); // stripe 3
        UI.fillRect(X2* LENGTH, Y2-WIDTH, LENGTH, Y2 - WIDTH + (2 * (WIDTH / 3.0)));
    }
}
