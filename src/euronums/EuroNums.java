/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package euronums;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author goneill
 */
public class EuroNums {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        // create instance of Random class
        Random rand = new Random();
        // Now create an aaraylist to hold the random
        int i,x,y,num;
       
        List<Integer> nums = new ArrayList<>();
        num=1 + rand.nextInt(49);
        nums.add(num);
       
        List<Integer> stars = new ArrayList<>();

        System.out.println("RUNNING");
        // Generate 5 random integers in range 1 to 50
       
       
        for (i=0;i<4;i++) {
            num=1 + rand.nextInt(50);
            while(nums.contains(num)){
                num=1 + rand.nextInt(50);
            }
            nums.add(num);
       
        }
       
       
        // now 2 numbers between 1 and 12
        num=1 + rand.nextInt(12);
        
        stars.add(num);
        num=1 + rand.nextInt(12);
        while(stars.contains(num)){
              num=1 + rand.nextInt(12);
        }
        stars.add(num);
       
         
         // Now sort the nums
         nums.sort(null);
         stars.sort(null);

        // Now print them out
        System.out.println("Your winning Euro numbers are :");
        System.out.println(nums);
        System.out.println(stars);
    }
    
}
