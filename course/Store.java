public class Store {

    String getName(String name)
    {
        return  name;
    }
    
    public static void main(String[] args) {

        Store st=new Store();
       String name= st.getName("magesharun");
       System.out.println(name);
        
    }
}
