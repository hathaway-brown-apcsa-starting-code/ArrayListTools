/** Implements an ArrayList of Integers 
  * Tools for finding information about the List
  */

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class IntArrayList
{
    ArrayList<Integer> nums;

    public IntArrayList() 
    {
        nums = new ArrayList<Integer>();

        // open the file
        File file = new File("Numbers.txt");
        Scanner input = null;
        try
        {
            input = new Scanner(file);
        }
        catch (FileNotFoundException ex)
        {
            System.out.println("*** Cannot open file ***");
            System.exit(1);        // quit the program
        } 

        // read the words from the file, one per line
        while (input.hasNext())
        {
            nums.add(input.nextInt());
        }
        input.close();
    }

    /** Finds the smallest value in the list  */
    public int minValue()
    {
        int min = nums.get(0);
        for (Integer n : nums)  {
            if (n < min) {
                min = n;
            }
        }
        return min;    
    }

    /** Returns the String version of the ArrayList */
    @Override
    public String toString() 
    {
        return nums.toString();
    }
}