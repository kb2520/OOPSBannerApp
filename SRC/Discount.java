import java.util.Scanner;
public class Discount{
    public static void main(String[] args){
        double fee,discount;
        double finalAmt;
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Fee");
        fee = input.nextDouble();
        
        System.out.print("How much discout u want da?");
        discount = input.nextDouble();
        
        finalAmt = fee - (discount/100*fee);
        
        System.out.print("Final Amount:" + finalAmt);
        
        input.close();
    }
    
}