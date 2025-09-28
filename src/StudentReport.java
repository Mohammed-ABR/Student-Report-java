class Student
{
    String name;
    int age;
    int marks;

    Student(String name, int age, int marks)
    {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    boolean isPassed()
    {
        return marks >= 40;
    }

    void printDetails()
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("Status: " + (isPassed() ? "Passed" : "Failed"));
        System.out.println("--------------------");
    }
}

