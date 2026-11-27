package Basics;

import Basics.FunctionalInterfaces.Addition;
import Basics.FunctionalInterfaces.NumberCheck;

public class Practice {
    public static void main(String[] args) {
        Addition obj=(a, b)-> a+b;
        int result=obj.addition(5,10);
        System.out.println("Addition: "+result);

        NumberCheck check= (a)-> a%2==0;
        boolean ans=check.check(20);
        System.out.println();


    }
}
