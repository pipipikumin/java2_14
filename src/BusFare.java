import java.util.Scanner;

public class BusFare {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("年齢を入力してください");
		int inputAge = scanner.nextInt();
		
		System.out.println("距離を入力してください(Km)");
		double inputDistans = scanner.nextDouble();
		
		BusCalc bus = new BusCalc();
		
		bus.distans(inputAge, inputDistans);
		
		scanner.close();
	}

}
