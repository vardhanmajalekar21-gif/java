public class hello
{
    public static void main(String[] args) 
    {
        int a = 5;
        int b = 4;
        float c = 2.5f;
        int d = 25;

        int sum = a + b;
        float mul = c * d;
        int diff = d - b;
        float div = (float) d / a; // Cast to float for accurate decimal division
        String name = "Surya";

        System.out.println("Addition of Two Number : " + sum);
        System.out.println("Subtraction of Two Number : " + diff);
        System.out.println("Multiplication of Two Number : " + mul);
        System.out.println("Div of Two Number : " + div);
        System.out.println("Name : " + name);
    }
}
