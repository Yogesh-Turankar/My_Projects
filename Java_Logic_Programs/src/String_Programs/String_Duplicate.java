package String_Programs;

public class String_Duplicate {

	public static void main(String[] args) {

		String[] a = { "Java", "Selenium", "Eclipse", "Java", "Postman", "Eclipse" };

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					System.out.println("Duplicate value is " + a[i]);
				}
			}
		}

	}

}
