import java.util.Scanner;;


public class School {
    
    String passOrFail(int marks)
    {
         if(marks >50)
         {
            return "pass";
         }
         else{
            return "fail";
         }

    }
    public static void main(String[] args) {
       
        Scanner sc=new Scanner(System.in);
        int marks=sc.nextInt();
         School s=new School();
         String  mark=s.passOrFail(marks);
         System.out.println(mark);

    }
}
