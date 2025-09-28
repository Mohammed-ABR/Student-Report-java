//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        Student[] students = new Student[3];

        students[0] = new Student("Ali", 18, 75);
        students[1] = new Student("Sara", 17, 35);
        students[2] = new Student("Omar", 19, 50);

        for (int i = 0; i < students.length; i++)
        {
            students[i].printDetails();
        }
    }
}