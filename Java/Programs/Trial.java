interface example{
    default void display()
    {
        System.out.println("Hello From Interface");
    }
}

class exam implements example{
    exam(){
        System.out.println("Construtor");
    }
}

public class Trial{
    public static void main(String[] args) {
        exam ob = new exam();
        ob.display();
    }
}