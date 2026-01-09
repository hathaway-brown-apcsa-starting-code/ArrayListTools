import java.util.ArrayList;

class ArrayListTools
{
  public static void main(String[] args) 
  {
    IntArrayList myNumbers = new IntArrayList();
    System.out.println (myNumbers);

    System.out.println("The smallest number is " + 
          myNumbers.minValue());
  }
}