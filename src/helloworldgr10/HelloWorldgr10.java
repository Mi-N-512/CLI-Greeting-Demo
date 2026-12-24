/* Contributor 17th april our first program
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
// this double slash is a comment and is ignored by java completly
// java will never see this line and never excicute it
/* this is used when a coment will take up more than 1 line
untill it sees a * / 
*/


// netbeans is also useful in finding errors in your code. it is most useful when trying to find a syntax error (typo or spelling error)
package helloworldgr10;
import javax.swing.*;

// importing allows you to acesss code from other classes eg javax class
//we do this by importing the class,if you want to be specific
//you can narrow it down to a particular method or class but if you want all then 
//use the *
// think of it as a cupboard when i open it up the ling will show and you can use a specific class
/*if you want to use code that is not part of the standard java univere
then you need to first tell your class where that code it.What am i talking about 
well,in our textbooks we see that we need a special class called
Gogga now this is not normal java as it is wirtten by the authers specificaly for this
book, so we cannot imply import the code as before.there is an extra step

*/

/**
 *
 * @author Contributor
 */
public class HelloWorldgr10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
    System.out.println("Hello world my name is Contributor");   
      // the word println is immediatly floowed by a set of round brackets(),this tells us
      //the wordprintln() is a method in java that will do something for us.
       System.out.print("And I am in grade 10 ");
        System.out.println(" At my school");
       
        
        
    }
    
}
