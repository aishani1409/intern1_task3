package project3;
import java.util.Scanner;
class task3
{
    static boolean isValidMark(int mark)//method to validate marks
    {
        return mark >= 0 && mark <= 100;
    }

    static double calculatePercentage(int totalMarks, int subjects)//method to calculate percentage
    {
        return (double) totalMarks / subjects;
    }

    static char getGrade(double percentage)//method to assign grade using if-else
    {
        if (percentage >= 90)
            return 'A';
        else if (percentage >= 75)
            return 'B';
        else if (percentage >= 60)
            return 'C';
        else if (percentage >= 40)
            return 'D';
        else
            return 'F';
    }

    static void showGradeMessage(char grade)//method to display grade description using switch
    {
        switch (grade)
        {
            case 'A':
                System.out.println("Excellent Performance");
                break;
            case 'B':
                System.out.println("Very Good");
                break;
            case 'C':
                System.out.println("Good");
                break;
            case 'D':
                System.out.println("Needs Improvement");
                break;
            case 'F':
                System.out.println("Fail");
                break;
            default:
                System.out.println("Invalid Grade");
        }
    }

    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        while (true)//loop for multiple students
        {
            int total = 0;
            int subjects = 3;
            System.out.println("\nEnter marks for 3 subjects:");
            for (int i = 1; i <= subjects; i++)
            {
                System.out.print("Subject " + i + ": ");
                int mark = sc.nextInt();
                if (!isValidMark(mark))//validation logic
                {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                    i--;
                    continue;
                }
                total += mark;
            }
            double percentage = calculatePercentage(total, subjects);
            char grade = getGrade(percentage);
            System.out.println("\nRESULT:\n");//final result
            System.out.println("Total Marks : " + total);
            System.out.println("Percentage  : " + percentage + "%");
            System.out.println("Grade       : " + grade);
            showGradeMessage(grade);
            System.out.print("\nEnter 1 to add another student: ");//ask to continue or stop
            int choice = sc.nextInt();
            if (choice != 1)
                break;//exit loop
        }
        System.out.println("\nProgram Ended.");
    }
}
