interface chess{
    void moves();

}
class king implements Chess{
    public void moves(){
        System.out.println("vertical,diagonal,horizontal");
    }
}
class Rook implements Chess{
    public void moves(){
        System.out.println("vertical,horizontal");
    }
}
class Queen implements Chess{
    public void moves(){
        System.out.println("vertical,horizontal,diagonal");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Queen=new Queen();
        
    }
}
