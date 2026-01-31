package loops;

public class Loops_QQ1 {

	// Sum of Numbers from 1 to 100 divisible by 7

	public static void main(String[] args) {

		int sum = 0;
		for (int i = 1; i <= 100; i++) {
			if (i % 7 == 0) {
				sum = sum + i;

			}

		}
		System.out.println("sum = " + sum); 
	}

}
