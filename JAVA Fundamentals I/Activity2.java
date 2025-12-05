import java.util.*;
	public class Activity2{
	 
		public static void main(String[] args){
		Scanner console = new Scanner(System.in);
		
		int lenght;
		int width;
		int area;
		int perimeter;
		
		System.out.print(" Enter the lenght:");
		lenght = console.nextInt();
		
		System.out.print(" Enter the width");
		width = console.nextInt();
		
		area= lenght * width;
		perimeter= 2 *( lenght + width);
		
		System.out.println(" Area of the Rectangle:  " + area);
		System.out.println( " Perimeter of the rectangle : " + perimeter);
	}
		}