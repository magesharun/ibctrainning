public class Find {


    String evenOrOdd(int num)
    {
       if(num%2==0)
       {
        return "even";
       }  
       else{
        return "odd";
       }
    }
    public static void main(String[] args) {

        Find st=new Find();
       String mynum= st.evenOrOdd(21);
       System.out.println(mynum);
        
    }
    
}
