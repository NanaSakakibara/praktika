package calculator;
import java.util.Scanner;
public class LebedevaAnna11111 {

	public static void main(String[] args) {
		System.out.println("Введите операцию: ");
		System.out.println("1. Сложение");
		System.out.println("2. Вычитание");
		System.out.println("3. Умножение");
		System.out.println("4. Деление");
		//Лебедева Анна Дмитриевна
		Scanner scanner = new Scanner(System.in);
		int operation = scanner.nextInt();
		
		System.out.println("Введите первое число: ");
		int x = scanner.nextInt();
		System.out.println("Введите второе число: ");
		int y = scanner.nextInt();
		
		int result111 = 0;
		if (operation == 1) 
			result111 = x + y;
		else if (operation == 2) 
			result111 = x - y;
		else if (operation == 3) 
			result111 = x * y;
		else if (operation == 4) 
			result111 = x / y;
		System.out.println("Результат = " + result111);
		System.out.println("Лебедева");
		
		}
	}
