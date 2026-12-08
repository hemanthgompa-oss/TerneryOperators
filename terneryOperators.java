package Com.Testdemolp;
import java. util.Scanner;
public class terneryOperators {

	public static void main(String[] args) {
Scanner sc =new Scanner(System.in);
System.out.println("enter value to check positive/negative");

int num= sc.nextInt();
String result=(num>=0) ? "positive":"negative";
System.out.println("number is" + result);
sc.close();
	}

}
