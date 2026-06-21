package ATM;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class TransactionOperation {
    Scanner sc=new Scanner(System.in);
    double WithDraw(double MainBalance, int AccountNumber,String HolderName) throws SQLException {
        Dbconnection db=new Dbconnection();
        Connection con=db.getconnection();
        Statement st=con.createStatement();
        try {
            System.out.print("Enter a amount to Withdraw: ");
            int amount = sc.nextInt();
            if (amount > MainBalance) {
                throw new Exception("Entered amount is higher than Bank Balance");
            } else {
                MainBalance -= amount;
                LocalDateTime now = LocalDateTime.now();
                String query1 = "update holderinfo set Savings=" + MainBalance + "where AccountNumber=" + AccountNumber;
                st.executeUpdate(query1);
                String query2 = "insert into transactions_history values(?,?,?,?,?,?)";
                PreparedStatement pst = con.prepareCall(query2);
                pst.setInt(1, AccountNumber);
                pst.setString(2,HolderName);
                pst.setTimestamp(3, Timestamp.valueOf(now));
                pst.setDouble(4, amount);
                pst.setString(5, "Debited");
                pst.setDouble(6,MainBalance);
                pst.executeUpdate();
            }
        } catch (Exception e) {
            System.out.println("Error: "+e.getMessage());
        }
        return MainBalance;
    }
    double Deposit(double MainBalance,int AccountNumber,String HolderName) throws SQLException {
        Dbconnection db = new Dbconnection();
        Connection con = db.getconnection();
        Statement st = con.createStatement();
        try {
            System.out.print("Enter amount to Deposit: ");
            int amount = sc.nextInt();
            if (amount < 0) {
                throw new Exception("Enter a Positive Number!!");
            } else {
                MainBalance += amount;
                LocalDateTime now = LocalDateTime.now();
                String query1 = "update holderinfo set Savings=" + MainBalance + "where AccountNumber=" + AccountNumber;
                st.executeUpdate(query1);
                String query2 = "insert into transactions_history values(?,?,?,?,?,?)";
                PreparedStatement pst = con.prepareCall(query2);
                pst.setInt(1, AccountNumber);
                pst.setString(2,HolderName);
                pst.setTimestamp(3, Timestamp.valueOf(now));
                pst.setDouble(4, amount);
                pst.setString(5, "Credited");
                pst.setDouble(6,MainBalance);
                pst.executeUpdate();
            }
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
        return MainBalance;
    }
    void Transaction_History(int AccountNumber) throws SQLException{
        Dbconnection db = new Dbconnection();
        Connection con = db.getconnection();
        Statement st = con.createStatement();
        String query1="select * from transactions_history where account_id="+AccountNumber+" Order By DateandTime DESC LIMIT 10";
        ResultSet rs1=st.executeQuery(query1);
        while (rs1.next()){
            System.out.println("HolderName: "+rs1.getString(2));
            System.out.println("DateAndTime: "+rs1.getTimestamp(3));
            System.out.println("Amount: "+rs1.getDouble(4));
            System.out.println("Credit/Debit: "+rs1.getString(5));
            System.out.println("ClosingBalance: "+rs1.getDouble(6));
            System.out.println();
        }
    }
    void checkBalance(double MainBalance){
        System.out.println("Your CurrentBalance: " + MainBalance);
        System.out.println();
    }
}
