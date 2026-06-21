package ATM;


import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws SQLException {
         Scanner sc=new Scanner(System.in);
         int num;
         do{
             System.out.println("If you are new.Enter 1 to Create Account or Enter 2 to do what you want or Enter 3 to Exit");
             num=sc.nextInt();
             if(num==1){
                 CreateAccount ca=new CreateAccount();
                 int AccountNumber=ca.addvalues();
                 System.out.println("Account Created Successfully🎉.Your Account Number:"+AccountNumber);
                 break;
             }
             else if(num==2){
                 Operations op=new Operations();
                 op.get();
                 break;
             }
             else if(num==3){
                 System.out.println();
                 System.out.println("Exiting...");
             }
             else{
                 System.out.println();
                 System.out.println("Please Enter a Valid Number!");
             }
         }while(num<3);
    }
}
