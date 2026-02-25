
//Package collection of classes
package stop.sign;

/**
 * 
 * @author  ST10472486
 * @version 1.0
 */

//Title of Main Class
public class StopSign {

        // ANSI escape codes for colors
    public static final String RED = "\u001B[31m";  // Red for Stop
    public static final String GREEN = "\u001B[32m"; // Green for Go
    public static final String BLACK = "\u001B[30m"; // Black text
    
    
    
//Main method 
    public static void main(String[] args) {
        

        
        
    System.out.println(RED + "  ***************\t"  + GREEN+ "  XXXXXXXXXXXXXX\n "
            + ""+ RED+ "*\t\t *\t " + GREEN + "X\t\tX "
            + RED + "\n*"+BLACK+"\tSTOP \t"+RED+"  * " + GREEN+" \tX"+BLACK+"\tGO "+GREEN+" \t X\n "+RED+"*\t\t * "+GREEN+"\t X\t\tX \n "+RED+" *************** \t  " 
            + GREEN+ "XXXXXXXXXXXXXX\n\t ** \t\t\tXX \n\t ** \t\t\tXX  \n\t ** \t\t\tXX "
            + "\n\t ** \t\t\tXX\n  **************** \t XXXXXXXXXXXXXXXX "); 
    /*Escape sequences output using a System class in a  literal string to create
    the shape of a "stop" and "go" sign 

*/
    
    
    }
    
    
}
