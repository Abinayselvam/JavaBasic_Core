void main() {
    Scanner sc = new Scanner(System.in);
    IO.println("Enter the year:");
    int year = sc.nextInt();
    if (year < 1000) {
        IO.println("Invalid data.Please give year upto 1000");
        return;
    }
    if (year % 4 == 0 || year % 400 == 0 || year % 100 == 0) {
        IO.println("This is Leap year");
    } else {
        IO.println("This is not Leap Year");
    }
}
