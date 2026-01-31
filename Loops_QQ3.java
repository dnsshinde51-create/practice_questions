package loops;

public class Loops_QQ3 {

	// number from 1 to 100 divisble by 3 and 5 both

	public static void main(String[] args) {

		for (int i = 1; i <= 100; i++) {
			if (i % 3 == 0 && i % 5 == 0)
				System.out.println(i);
		}
	}

}
