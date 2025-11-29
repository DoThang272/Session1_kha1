//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//    Scanner sc = new Scanner(System.in);
    Scanner sc = new Scanner(System.in);
    final float PI = 3.14f;
    float radius;
    double A;
    System.out.print("Mời bạn nhập bán kính của hình tròn: ");
    radius = sc.nextFloat();
    A = PI *  radius * radius;
    System.out.printf("DIện tích của hình tròn là: %.2f",A);
}

