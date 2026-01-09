
/**
 * First ArrayLists. Yay!!!!
 *
 * @author  APCS-A @HB
 * @version 2026-01-06
 */

import java.util.ArrayList;

public class FirstLists
{
    public static String writeBackwards(String str)
    {
        String ans = "";
        for (int i = 0; i < str.length(); i++)
        {
            String letter = str.substring(i, i + 1);
            ans = letter + ans;
        }
        return ans;
    }
    
    
    
    public static void main(String[] args)
    {
        ArrayList<String> myWords = new ArrayList<String>();
        
        myWords.add("Sam");
        System.out.println(myWords);
        
        myWords.add("Claire");
        System.out.println(myWords);
        
        myWords.add("Amanda");
        System.out.println(myWords);
        
        myWords.add("Sophia");
        System.out.println(myWords);
        
        myWords.add(1, "MaryJo");
        System.out.println(myWords);
        
        for (String name : myWords)
        {
            System.out.println(writeBackwards(name));
        }
    }
}





