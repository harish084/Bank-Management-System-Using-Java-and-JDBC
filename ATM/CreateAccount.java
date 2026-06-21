package ATM;

import java.sql.*;
import java.util.*;

public class CreateAccount {
    String HolderName;
    int AccountNumber;
    int Password;
    Double savings;
    CreateAccount(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your Name as per AadharCard: ");
        HolderName=sc.nextLine();
        int[] number={1,2,3,4,5,6,7,8,9,0};
        String finalnum="";
        for(int i=0;i<9;i++){
            finalnum+=String.valueOf(number[(int)(Math.random()*10)]);
        }
        AccountNumber=Integer.parseInt(finalnum);
        System.out.print("Enter your 4 digit Password for your Account: ");
        Password=sc.nextInt();
        savings=0.0;
    }
    int addvalues() throws SQLException {
        Dbconnection db=new Dbconnection();
        String query="insert into holderinfo values(?,?,?,?)";
        Connection con=db.getconnection();
        PreparedStatement pst= con.prepareCall(query);
        pst.setInt(1,AccountNumber);
        pst.setInt(2,Password);
        pst.setString(3,HolderName);
        pst.setDouble(4,savings);
        pst.executeUpdate();
        return AccountNumber;
    }
}
