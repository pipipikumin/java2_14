
public class BusCalc {
	void distans(int age, double distansKm) {
		double sum = distansKm * 100;
		
		if(age < 6) {
			sum = 0;
		}else if(age < 12) {
			sum /= 2;
			
		}else if(age > 65) {
			sum -= 150;
			if(sum < 0) {
				sum = 0;
			}
		}
		
		System.out.println("バス料金は："+(int)sum+"円");
	}
}
