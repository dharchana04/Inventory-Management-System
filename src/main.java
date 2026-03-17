import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.prefs.PreferencesFactory;
import javax.naming.spi.DirStateFactory.Result;
import com.mysql.cj.protocol.Resultset;
class Main{
    static Scanner sc = new Scanner(System.in);
    private static final String URL = 
    "jdbc:mysql://localhost:3306/invent";
    private static final String USER = "root";
    private static final String PASS = "dharchana@04";
public static void main(String[]args){
    try{
     Connection con = getConnection(m);
    
    if(con !=null){
         while (true) {
            System.out.println("Welcome to Student Management System...");
            System.out.println("1 -> Add product");
            System.out.println("2 -> View all product");
            System.out.println("3 -> search a product with ID");
            System.out.println("4 -> Update a product with ID");
            System.out.println("5 ->  purchase a Productwith ID");
            System.out.println("6 -> sell stok added");
            System.out.println("7 -> low quantity product");
            System.out.println("8 -> Inventory value Report");
             System.out.println("9 -> Delete a product");
            System.out.println("10 -> Exit");
            int option = sc.nextInt();

            switch (option) {
                case 1:  addproduct(con);
                System.out.println("sucessfully inserted"); break;
                case 2:viewProduct(con); ; break;
                case 3: searchProduct(con); break;
                case 4: updateProduct(con); break;
                case 5: purchaseProduct(con); break;
                case 6:sellStock(con);break;
                 case 7: lowquantity(con);break;
                case 8: valueReport(con);break;
                case 9:deleteProduct(con);break;
                 case 10 :System.exit(0);
                default: System.out.println("Invalid Choice");
            }
        }
    }
    else{
        System.out.println("connection failed");
    }
    }catch(Exception e){
        System.out.println("connection failed: "+ e.getMessage());
    }
}
public static void addproduct(Connection con){
     System.out.println("enter id:");
     int id = sc.nextInt();
     System.out.println("enter name:");
     String name = sc.next();
     System.out.println("enter category:");
     String category = sc.next();
     System.out.println("enter price:");
     int price = sc.nextInt();
     System.out.println("enter quantity:");
     int quantity = sc.nextInt();

    String sql = "insert into product (id,name,category,price,quantity) value (?,?,?,?,?)";
    try (PreparedStatement ps = con.prepareStatement(sql)){
          ps.setInt(1, id);
          ps.setString(2,name);
          ps.setString(3,category);
          ps.setInt(4, price);
          ps.setInt(5, quantity);
          int row = ps.executeUpdate();
          System.out.println("row affected "+row);
        }catch(Exception e){
            System.out.println(e);
        }
    }
    public static void viewProduct(Connection con ) throws SQLException{
     String sql = "select * from product";
     try (PreparedStatement ps = con.prepareStatement(sql)){
          ResultSet rs = ps.executeQuery();
          System.out.println("product details");
          while(rs.next()){
            System.out.println(rs.getInt("id")+"|"+
                            rs.getString("name")+"|"+
                            rs.getString("category")+"|"+
                            rs.getInt("price")+"|"+
                            rs.getInt("quantity"));
          } 
        }catch(Exception e){
            System.out.println(e);
        }
    }

     public static void searchProduct(Connection con ) throws SQLException{
        System.out.println("enter id to view:");
        int id = sc.nextInt();
        String sql = "select * from product where id =?";
        try (PreparedStatement ps = con.prepareStatement(sql)){
        ps.setInt(1, id);
          ResultSet rs = ps.executeQuery();
          System.out.println("Student details");
          while(rs.next()){
            System.out.println(rs.getInt("id")+"|"+
                            rs.getString("name")+"|"+
                            rs.getString("category")+"|"+
                            rs.getInt("price")+"|"+
                            rs.getInt("quantity"));
          } 
        }catch(Exception e){
            System.out.println(e);
        }
    }

    public static void updateProduct(Connection con ) throws SQLException{
        System.out.println("Enter id to update:");
        int id = sc.nextInt();
        System.out.println("what price you want to update:");
        int quantity = sc.nextInt();
     String sql = "update product set quantity = ? where id = ?";
     try (PreparedStatement ps = con.prepareStatement(sql)){
           ps.setInt(1, quantity);
           ps.setInt(2, id);
           int row = ps.executeUpdate();
     }catch(Exception e){
            System.out.println(e);
        }
    }

     public static void purchaseProduct(Connection con ) throws SQLException{
         System.out.println("Enter id to add stock:");
        int id = sc.nextInt();
        System.out.println("Enter no of stock to add:");
        int stock = sc.nextInt();
     String sql = " update product set quantity = quantity+? where id=? ";
     try (PreparedStatement ps = con.prepareStatement(sql)){
           ps.setInt(1, stock);
           ps.setInt(2, id);
           int row = ps.executeUpdate();
     }catch(Exception e){
            System.out.println(e);
        }
    }

     public static void sellStock(Connection con ) throws SQLException{
         System.out.println("Enter id to add stock:");
         int id = sc.nextInt();
         System.out.println("Enter no of stock are sell:");
        int stock = sc.nextInt();
     String csql = "select quantity from product where id =?";
     String usql = " update product set quantity = quantity-? where id=?";
     try (PreparedStatement cps = con.prepareStatement(csql)){
           cps.setInt(1, id);
           ResultSet rs = cps.executeQuery();
        if(rs.next()){
             int quantity = rs.getInt("quantity");
        if(quantity >=stock){
            try(PreparedStatement ups = con.prepareStatement(usql)){
                ups.setInt(1, stock);
                ups.setInt(2,id);
                ups.executeUpdate();
            }
        }
             else{ System.out.println("Insufficient stock.Available:"+quantity);
        }
    }
        else{
            System.out.println("product not found");
        }
          
     }catch(Exception e){
    }
     }
     public static void lowquantity(Connection con ) throws SQLException{
        System.out.println("What the limit to show the data:");
        int limit =  sc.nextInt();
     String sql = "select * from product where quantity<=?";
     try (PreparedStatement ps = con.prepareStatement(sql)){
          ps.setInt(1, limit);
          ResultSet rs = ps.executeQuery();
          System.out.println("product details");
          while(rs.next()){
            System.out.println(rs.getInt("id")+"|"+
                            rs.getString("name")+"|"+
                            rs.getString("category")+"|"+
                            rs.getInt("price")+"|"+
                            rs.getInt("quantity"));
          } 
        }catch(Exception e){
            System.out.println(e);
        }
    }
    public static void valueReport(Connection con) throws SQLException {
    String sql = "select sum(price * quantity) as total from product";
    try (PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
            int tvalue = rs.getInt("total");
            System.out.println("Total Inventory Value = " + tvalue);
        }
    } catch (Exception e) {
    }
}

public static void deleteProduct(Connection con) {
    System.out.println("enter id to delete:");
    int id = sc.nextInt();
    String csql = "select quantity from product where id = ?";
    String dsql = "delete from product where id = ?";
    try (PreparedStatement cps = con.prepareStatement(csql)) {
        cps.setInt(1, id);
        ResultSet rs = cps.executeQuery();
        if (rs.next()) {
            int quantity = rs.getInt("quantity");
            if (quantity == 0) {
                try (PreparedStatement dps = con.prepareStatement(dsql)) {
                    dps.setInt(1, id);
                    int rows = dps.executeUpdate();
                }
            } else {
                System.out.println("Cannot delete. Stock available.");
            }
        } else {
            System.out.println("Product not found");
        }
    } catch (Exception e) {
    }
    }
    public static Connection getConnection() throws SQLException{
       return DriverManager.getConnection(URL,USER,PASS);
}
}
