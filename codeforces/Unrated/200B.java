// Problem: Drinks
// Platform: codeforces
// Language: Java
// Verdict: Accepted
// URL: 
// Solved on: 2026-12-15T09:09:21.165Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
      Scanner ip = new Scanner(System.in);
      int n = ip.nextInt();
      int sum = 0, i=n;
      while(i-- > 0){
        int p = ip.nextInt();
        sum = sum + p;
      }
      System.out.println((double)sum/n);
    }
}