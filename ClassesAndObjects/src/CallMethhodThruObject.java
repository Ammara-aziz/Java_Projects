public class CallMethhodThruObject {
    public static void main(String[] args){
        FirstCla obj = new FirstCla();
        obj.printMessage();
    }
}
class FirstCla{
    public static void printMessage(){
        System.out.println("Welcome to My WORLD!!!:)");
    }
}