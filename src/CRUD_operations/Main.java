package CRUD_operations;
                                  /// /   Reading a column
//import java.sql.*;
//
//public class Main {
//
//    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";   /// Database ka JDBC url set kiya yahan
//    private static final String username = "root";        //  aur ye odno field set ki hai yahan
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");   ///  JDSC driver ko load kiya
//
//            Connection connection =
//                    DriverManager.getConnection(url, username, password);   ///  Database ke saath connection set kiya
//
//            Statement statement = connection.createStatement();  // SQL queries execute karne ke liye Statement object banata hai.
//
//            String query = "SELECT * FROM students"; // SQL query string store karta hai.
//
//            ResultSet resultSet = statement.executeQuery(query);    // Query execute karta hai aur result table return karta hai.
//
//            while (resultSet.next()) {
//
//                int id = resultSet.getInt("id");
//                String name = resultSet.getString("name");
//                int age = resultSet.getInt("age");
//                double marks = resultSet.getDouble("marks");
//
//                System.out.println("ID: " + id);
//                System.out.println("Name: " + name);
//                System.out.println("Age: " + age);
//                System.out.println("Marks: " + marks);
//                System.out.println();
//            }
//
//            resultSet.close();
//            statement.close();
//            connection.close();
//
//        } catch (ClassNotFoundException e) {
//
//            System.out.println(e.getMessage());
//
//        } catch (SQLException e) {
//
//            System.out.println(e.getMessage());
//        }
//    }
//}




////   Creating a column

//import java.sql.*;
//import java.util.Locale;
//
//public class Main {
//
//    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(url, username, password);
//
//            Statement statement = connection.createStatement();
//
//            String query = String.format(
//                    Locale.US,
//                    "INSERT INTO students(name, age, marks) VALUES('%s', %d, %f)",
//                    "Rahul",
//                    23,
//                    73.0
//            );
//
//            System.out.println(query);
//
//            int rowsAffected = statement.executeUpdate(query);
//
//            if (rowsAffected > 0) {
//                System.out.println("Data added successfully");
//            }
//
//            connection.close();
//
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//    }
//}








/// /   Updating a column


//
//
//import java.sql.*;
//import java.util.Locale;
//
//public class Main {
//
//    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(url, username, password);
//
//            Statement statement = connection.createStatement();
//
//            String query = String.format(
//                    Locale.US,
//                  "update students SET marks = %f where id = %d"  , 89.5 ,2
//            );
//
//            System.out.println(query);
//
//            int rowsAffected = statement.executeUpdate(query);
//
//            if (rowsAffected > 0) {
//                System.out.println("Data updates successfully");
//            } else{
//                System.out.println("data nor updated@! ");
//            }
//
//            connection.close();
//
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//    }
//}








/// /   Deleting a column



//import java.sql.*;
//import java.util.Locale;
//
//public class Main {
//
//    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(url, username, password);
//
//            Statement statement = connection.createStatement();
//
//            String query = String.format(
//                    Locale.US,
//                    "delete from students where id = %d" ,2
//            );
//
//            System.out.println(query);
//
//            int rowsAffected = statement.executeUpdate(query);
//
//            if (rowsAffected > 0) {
//                System.out.println("Data deleted successfully");
//            } else{
//                System.out.println("data not deleted@! ");
//            }
//
//            connection.close();
//
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//    }
//}






/// /   create operation through preparedStatement

//import java.sql.*;
//
//public class Main {
//
//    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(url, username, password);
//
//            String query =
//                    "INSERT INTO students(name, age, marks) VALUES (?, ?, ?)";
//
//            PreparedStatement preparedStatement =
//                    connection.prepareStatement(query);
//
//            preparedStatement.setString(1, "Anakita");
//            preparedStatement.setInt(2, 25);
//            preparedStatement.setDouble(3, 84.7);
//
//            int rowAffected =
//                    preparedStatement.executeUpdate();
//
//            if (rowAffected > 0) {
//                System.out.println("Data added successfully");
//            }
//
//            preparedStatement.close();
//            connection.close();
//
//        } catch (ClassNotFoundException e) {
//
//            System.out.println(e.getMessage());
//
//        } catch (SQLException e) {
//
//            System.out.println(e.getMessage());
//        }
//    }
//}








/// /   read operation through preparedStatement

//import java.sql.*;
//
//public class Main {
//
//    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(url, username, password);
//
//            String query =
//                    "select marks from students where id = ?";
//
//            PreparedStatement preparedStatement =
//                    connection.prepareStatement(query);
//
//
//            preparedStatement.setInt(1, 1);
//
//
//            ResultSet  resultSet = preparedStatement.executeQuery();
//            if(resultSet.next()){
//                System.out.println("Marks : " + resultSet.getDouble("marks"));
//            }else{
//                System.out.println("marks not found");
//            }
//            preparedStatement.close();
//            connection.close();
//
//        } catch (ClassNotFoundException e) {
//
//            System.out.println(e.getMessage());
//
//        } catch (SQLException e) {
//
//            System.out.println(e.getMessage());
//        }
//    }
//}



/// /   read operation through preparedStatement

//import java.sql.*;
//
//public class Main {
//
//    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(url, username, password);
//
//            String query =
//                    "select * from students where id = ?";
//
//            PreparedStatement preparedStatement =
//                    connection.prepareStatement(query);   // hamaari query yahin execute ho gyi hai bas ab use alag-2 value deni hai
//
//
//            preparedStatement.setInt(1, 4);

//            ResultSet  resultSet = preparedStatement.executeQuery();
//
//            while (resultSet.next()) {
//
//                int id = resultSet.getInt("id");
//                String name = resultSet.getString("name");
//                int age = resultSet.getInt("age");
//                double marks = resultSet.getDouble("marks");
//
//                System.out.println("ID: " + id);
//                System.out.println("Name: " + name);
//                System.out.println("Age: " + age);
//                System.out.println("Marks: " + marks);
//                System.out.println();
//            }
//            preparedStatement.close();
//            connection.close();
//
//        } catch (ClassNotFoundException e) {
//
//            System.out.println(e.getMessage());
//
//        } catch (SQLException e) {
//
//            System.out.println(e.getMessage());
//        }
//    }
//}





///// /   update operation through preparedStatement
//
//
//
//import java.sql.*;
//
//public class Main {
//
//    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(url, username, password);
//
//            String query =
//                    "update students set marks  = ? where id = ?";
//
//            PreparedStatement preparedStatement =
//                    connection.prepareStatement(query);
//
//
//            preparedStatement.setDouble(1, 45.2);
//            preparedStatement.setInt(2, 4);
//
//
//            int   affectedRow = preparedStatement.executeUpdate();
//if(affectedRow>0){
//    System.out.println("Data updated successfully");
//}else{
//    System.out.println("Data not updated");
//}
//
//            preparedStatement.close();
//            connection.close();
//
//        } catch (ClassNotFoundException e) {
//
//            System.out.println(e.getMessage());
//
//        } catch (SQLException e) {
//
//            System.out.println(e.getMessage());
//        }
//    }
//}









/// /   Delete operation through preparedStatement



//import java.sql.*;
//
//public class Main {
//
//    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(url, username, password);
//
//            String query =
//                    "Delete from  students  where id = ?";
//
//            PreparedStatement preparedStatement =
//                    connection.prepareStatement(query);
//
//
//
//            preparedStatement.setInt(1, 4);
//
//
//            int   affectedRow = preparedStatement.executeUpdate();
//            if(affectedRow>0){
//                System.out.println("Data Deleted successfully");
//            }else{
//                System.out.println("Data not deleted");
//            }
//
//            preparedStatement.close();
//            connection.close();
//
//        } catch (ClassNotFoundException e) {
//
//            System.out.println(e.getMessage());
//
//        } catch (SQLException e) {
//
//            System.out.println(e.getMessage());
//        }
//    }
//}






//     BATCH PROCESSING............


////  create operation normal statement se pahle
//
//
//import java.sql.*;
//import java.util.Locale;
//import java.util.Scanner;
//
//public class Main {
//
//    private static final String url =
//            "jdbc:mysql://127.0.0.1:3306/mydb";
//
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(
//                            url,
//                            username,
//                            password
//                    );
//
//            Statement statement =
//                    connection.createStatement();
//
//            Scanner scanner = new Scanner(System.in);
//
//            while (true) {
//                scanner.useLocale(java.util.Locale.US);
//
//                System.out.print("Enter name : ");
//                String name = scanner.nextLine();
//
//                System.out.print("Enter age : ");
//                int age = scanner.nextInt();
//
//                System.out.print("Enter marks : ");
//                double marks = scanner.nextDouble();
//
//                scanner.nextLine();
//
//                String query = String.format(
//                        Locale.US,
//                        "INSERT INTO students(name, age, marks) VALUES('%s', %d, %f)",
//                        name,
//                        age,
//                        marks
//                );
//
//                statement.addBatch(query);
//
//                System.out.print("Enter more Data (Y/N): ");
//                String choice = scanner.nextLine();
//
//                if (choice.equalsIgnoreCase("N")) {
//                    break;
//                }
//            }
//
//            int[] arr =
//                    statement.executeBatch();
//
//            for (int i = 0; i < arr.length; i++) {
//
//                System.out.println(
//                        "Query " + (i + 1) + " executed successfully"
//                );
//            }
//
//            statement.close();
//            connection.close();
//
//        } catch (ClassNotFoundException e) {
//
//            System.out.println(e.getMessage());
//
//        } catch (SQLException e) {
//
//            System.out.println(e.getMessage());
//        }
//    }
//}








//  create operation preparedstatement se pahle


//import java.sql.*;
//import java.util.Scanner;
//
//public class Main {
//
//    private static final String url =
//            "jdbc:mysql://127.0.0.1:3306/mydb";
//
//    private static final String username = "root";
//    private static final String password = "16082001@Raj";
//
//    public static void main(String[] args) {
//
//        try {
//
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection connection =
//                    DriverManager.getConnection(
//                            url,
//                            username,
//                            password
//                    );
//
//            String query =
//                    "INSERT INTO students(name, age, marks) VALUES(?,?,?)";
//
//            PreparedStatement preparedStatement =
//                    connection.prepareStatement(query);
//
//            Scanner scanner = new Scanner(System.in);
//
//            while (true) {
//
//                System.out.print("Enter name : ");
//                String name = scanner.nextLine();
//
//                System.out.print("Enter age : ");
//                int age = scanner.nextInt();
//
//                System.out.print("Enter marks : ");
//                double marks = scanner.nextDouble();
//
//                scanner.nextLine();
//
//                preparedStatement.setString(1, name);
//                preparedStatement.setInt(2, age);
//                preparedStatement.setDouble(3, marks);
//
//                preparedStatement.addBatch();
//
//                System.out.print("Enter more Data (Y/N): ");
//                String choice = scanner.nextLine();
//
//                if (choice.equalsIgnoreCase("N")) {
//                    break;
//                }
//            }
//
//            int[] arr = preparedStatement.executeBatch();
//
//            for (int i = 0; i < arr.length; i++) {
//
//                System.out.println(
//                        "Query " + (i + 1) + " executed successfully"
//                );
//            }
//
//            preparedStatement.close();
//            connection.close();
//            scanner.close();
//
//        } catch (ClassNotFoundException e) {
//
//            System.out.println(e.getMessage());
//
//        } catch (SQLException e) {
//
//            System.out.println(e.getMessage());
//        }
//    }
//}











//  TRANSACTION HANDLING.....   with project

import java.sql.*;
import java.util.Scanner;

public class Main {

    private static final String url =
            "jdbc:mysql://127.0.0.1:3306/transactions";

    private static final String username = "root";
    private static final String password = "16082001@Raj";

    public static void main(String[] args) {
  try{
      Class.forName("com.mysql.cj.jdbc.Driver");
  }catch (ClassNotFoundException e) {
      System.out.println(e.getMessage());
  }
        try {

            Connection connection = DriverManager.getConnection(url,username,password);
            connection.setAutoCommit(false);

            String debit_query = "update accounts set balance = balance - ? where account_number = ? ";
            String credit_query = "update accounts set balance = balance + ? where account_number = ?";



            PreparedStatement debitPreparedStatement = connection.prepareStatement(debit_query);
            PreparedStatement creditPreparedStatement = connection.prepareStatement(credit_query);


            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter you accountNumber : ");
            int your_account_number = scanner.nextInt();

            System.out.print("Enter reciever accountNumber : ");
            int reciever_account_number = scanner.nextInt();

            System.out.print("Enter Amount to be sended : ");
           double amount = scanner.nextDouble();



            debitPreparedStatement.setDouble(1,amount);
                    debitPreparedStatement.setInt(2,your_account_number);
            creditPreparedStatement.setDouble(1,amount);
            creditPreparedStatement.setInt(2,reciever_account_number);



            debitPreparedStatement.executeUpdate();
            creditPreparedStatement.executeUpdate();
  if(isSufficient(connection , your_account_number , amount)){
      connection.commit();
      System.out.println("Transaction successfull@!!");
  }else{
      connection.rollback();
      System.out.println("Transaction failed@!!");
            }

 } catch (SQLException e) {

            System.out.println(e.getMessage());
        }


    }

    static boolean isSufficient(
            Connection connection,
            int account_number,
            double amount
    ) {

        try {

            String balanceCheckQuery =
                    "SELECT balance FROM accounts WHERE account_number = ?";

            PreparedStatement preparedStatement =
                    connection.prepareStatement(balanceCheckQuery);

            preparedStatement.setInt(1, account_number);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                double currentAmount =
                        resultSet.getDouble("balance");

                return currentAmount >= amount;
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }

        return false;
    }
}