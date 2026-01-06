import java.util.*;
class Lucky {
  public static void main(String[] a) {
    Scanner sc = new Scanner(System.in);
    String n = sc.next();
    int i=0,s=0;
    while(i<n.length()){
      int d = n.charAt(i)-'0';
      if((i+1)%2==0) s += d*d;
      i++;
    }
    if(s%9==0) System.out.println("Lucky Number"); else System.out.println("Not Lucky Number");
  }
}
