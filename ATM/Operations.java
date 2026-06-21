package ATM;

import java.sql.*;
import java.util.*;

public class Operations {
    int AccountNumber;
    int Password;
    String HolderName;
    void get() throws SQLException {
        Scanner sc = new Scanner(System.in);
        int c=0;
        Dbconnection db=new Dbconnection();
        String query="Select * from holderinfo";
        Connection con=db.getconnection();
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery(query);
            System.out.print("Enter Your AccountNumber: ");
            AccountNumber = sc.nextInt();
            System.out.print("Enter Your Password: ");
            Password = sc.nextInt();
            while (rs.next()) {
                int num;
                double MainBalance;
                if (rs.getInt(1) == AccountNumber && rs.getInt(2) == Password) {
                    c++;
                    HolderName= rs.getString(3);
                    System.out.println("Welcome " +HolderName);
                    MainBalance = rs.getDouble(4);
                    do {
                        System.out.println("Your Account Balance: " + MainBalance);
                        System.out.println();
                        System.out.println("Enter 1 to withdraw");
                        System.out.println("Enter 2 to deposit");
                        System.out.println("Enter 3 to TransactionHistory");
                        System.out.println("Enter 4 to CheckBalance");
                        System.out.println("Enter 5 to Exit this Operation");
                        System.out.print("Choose one of this to do what you want: ");
                        num = sc.nextInt();
                        TransactionOperation to=new TransactionOperation();
                            if (num == 1) {
                                MainBalance=to.WithDraw(MainBalance,AccountNumber,HolderName);
                                }
                            else if (num == 2) {
                               MainBalance= to.Deposit(MainBalance,AccountNumber,HolderName);
                            }
                            else if(num==3){
                                 to.Transaction_History(AccountNumber);
                            }
                            else if (num == 4) {
                                to.checkBalance(MainBalance);
                            }
                            else if(num==5){
                                System.out.println("Exiting....");
                            }
                            else{
                                System.out.println("Please Enter a Valid Number!!");
                            }
                    } while (num < 5);
                    break;
                }
            }
            if(c<=0)
                System.out.println("May be Your AccountNumber Or Password Incorrect! Please Enter A valid One.");


    }
}
