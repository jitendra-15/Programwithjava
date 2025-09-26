import java.sql.*;  
class MysqlCon{  
    public static void main(String args[]){  
        try{  
            Class.forName("com.mysql.jdbc.Driver");  

            Connection con=DriverManager.getConnection( "jdbc:mysql://localhost:3306/mydb","root","");  

            Statement stmt=con.createStatement();  

            //ResultSet rs=stmt.executeQuery("select * from emp");  
        ResultSet rs=stmt.executeQuery("select * from login where user ='User1' AND pass=1");  

            while(rs.next())  
                System.out.println(rs.getString(1)+"  "+rs.getInt(2));  
            con.close();  
        }
        catch(Exception e){ 
            System.out.println(e);
        }  
    }         
}  