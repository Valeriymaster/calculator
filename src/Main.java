void main() {
    System.out.println("Введите число от 1 до 12:");
    int value = new Scanner(System.in).nextInt();
    int factorial = 1;
    for (int i = 1 ; i <= value; i = i + 1) {
        factorial = factorial * i;
    }

    System.out.println("Факториал введенного числа = " +factorial);
}
