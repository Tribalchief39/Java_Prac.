import java.util.*;//compare three numbers and find out which one is greatest among them.
class Max{
	public static void main(String []args){
		Scanner scan=new Scanner(System.in);
		int x, y, z;
		System.out.println("Enter the value of 1st number: ");
		x=scan.nextInt();
		System.out.println("Enter the value of 2nd number: ");
		y=scan.nextInt();
		System.out.println("Enter the value of 3rd number: ");
		z=scan.nextInt();
		if(x>y && x>z){
			System.out.println("1st number is the greatest");
		}

		else if(y>x && y>z){
			System.out.println("2nd number is the greatest");
		}

		else if(z>x && z>y){
			System.out.println("3rd number is the greatest");
		}

		else{
			System.out.println("All numbers are equal");
		}
	}
}