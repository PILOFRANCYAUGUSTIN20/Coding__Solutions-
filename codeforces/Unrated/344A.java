// Problem: Magnets
// Platform: codeforces
// Language: Java
// Verdict: Accepted
// URL: 
// Solved on: 2026-12-15T09:10:10.894Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
      Scanner ip = new Scanner(System.in);
      int n = ip.nextInt();
      int p = ip.nextInt();
      int count = 1;
      while(n-- > 1){
        int c = ip.nextInt();
        if(c != p){
          count++;
        }
        p= c;
      }
      System.out.println(count);
    }
}
