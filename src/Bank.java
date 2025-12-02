import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Bank {


    Account account;
    String filepath;
    String filepath2;
    String name = "";
    int count = 0;

    //Constructors
    Bank() {
        this.filepath = "C:\\Users\\selzi\\OneDrive\\Desktop\\Prog\\Java\\CurrentProject\\BankingSystemV2\\src\\History.txt";
        this.filepath2 = "C:\\Users\\selzi\\OneDrive\\Desktop\\Prog\\Java\\CurrentProject\\BankingSystemV2\\src\\Log.txt";
    }
    Bank(String namee) {
        this.name = namee;
        this.filepath = "C:\\Users\\selzi\\OneDrive\\Desktop\\Prog\\Java\\CurrentProject\\BankingSystemV2\\src\\History.txt";
        this.filepath2 = "C:\\Users\\selzi\\OneDrive\\Desktop\\Prog\\Java\\CurrentProject\\BankingSystemV2\\src\\Log.txt";

    }
    Bank(Account account){
        this.account = account;
        this.filepath = "C:\\Users\\selzi\\OneDrive\\Desktop\\Prog\\Java\\CurrentProject\\BankingSystemV2\\src\\History.txt";
        this.filepath2 = "C:\\Users\\selzi\\OneDrive\\Desktop\\Prog\\Java\\CurrentProject\\BankingSystemV2\\src\\Log.txt";

    }
    //---


    //Methods--


    void addAccountToFile(double balance){

        try(PrintWriter printWriter = new PrintWriter(new FileWriter(filepath, true))) {
            printWriter.write( "ID : "+ sizeNum() + " | name : " + account.getName() + " | Balance : "+ balance+  ";\n");
        }
        catch (FileNotFoundException e){
            System.out.println("File not found!");
        }
        catch (IOException e) {
            System.out.println("Something went wrong!");
        }
    }

    public ArrayList<String> readAccountFile(){

        ArrayList<String> users = new ArrayList<>();

        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while((line = bufferedReader.readLine() ) != null){
                users.add(line);
                    System.out.println(line);
                    count++;
            }
        }
     catch (FileNotFoundException e){
                System.out.println("File not found!");
            }
        catch (IOException e) {
                System.out.println("Something went wrong!");
            }
    return users;
    }





    public int sizeNum(){

        ArrayList<String> usersList;
        usersList = readAccountFile();
        return usersList.size()+1;
    }

    public String findAcc(String accName){

        ArrayList<String> usersList = readAccountFile();

        for (int i = 0; i < usersList.size() ; i++) {
    String nameS = usersList.get(i);
    if (nameS.contains(accName)){
        System.out.println("name exists "  );
        count = i;
        break;
    }
    else if (i==usersList.size()-1 && !nameS.contains(accName)){
        System.out.println("doesnt exist");
        break;
    }
  }
     return accName;
    }

    public boolean accountExistance(String accName){

        boolean exists = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] threeParts = line.split("\\|");
                String name1 = threeParts[1].trim(); // "name : xxxx"
                String[] dividePart = name1.split(":");
                String name2 = dividePart[1].trim();
                if (name2.equals(accName)){
                  exists = true;
                    break;
                }
                else {
                    exists = false;
                }

            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }

        return exists;

    }


    public double findBalance(String accName){
        double balance = -1;
        String name2 = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] threeParts = line.split("\\|");
                String name1 = threeParts[1].trim(); // "name : xxxx"
                String[] dividePart = name1.split(":");
                name2 = dividePart[1].trim();
                String name = accName.trim();
                if (name.equals(name2)){
                    String balancepart = threeParts[2].trim();
                    String[] divideBal = balancepart.split(":");
                    String balanceStr = divideBal[1].replace(";" , "").trim();
                    balance = Double.parseDouble(balanceStr);


                    break;
                }

            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        if (balance == -1) {
            System.out.println("Account not found " );
        }

        return balance;

    }



    
    public void depositeBalance(String accName,double depo, double newdepo){

            ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] threeParts = line.split("\\|");
                String name1 = threeParts[1].trim(); // "name : xxxx"
                String[] dividePart = name1.split(":");
                String name2 = dividePart[1].trim();
                if (name2.equals(accName)){
                    double total = depo + newdepo;
                    line = line.replaceAll("Balance\\s*:\\s*[0-9.]+", "Balance : " + total);
                    System.out.println("Updated the new balance is : " + total);
                }
                lines.add(line);

            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(filepath))) {
            for (String l : lines) {
                writer.print(l+"\n");
            }
            System.out.println("Balance updated for " + accName);
            logHistory(accName,"Deposition");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

    }
    public void withdrawBalance(String accName,double with, double newWith){
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] threeParts = line.split("\\|");
                String name1 = threeParts[1].trim(); // "name : xxxx"
                String[] dividePart = name1.split(":");
                String name2 = dividePart[1].trim();
                if (name2.equals(accName)){
                    double total = with - newWith ;
                    line = line.replaceAll("Balance\\s*:\\s*[0-9.]+", "Balance : " + total);
                    System.out.println("Updated the new balance is : " + total);
                }
                lines.add(line);

            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(filepath))) {
            for (String l : lines) {
                writer.print(l+"\n");
            }
            System.out.println("Balance updated for " + accName);
            logHistory(accName,"Withdraw");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }}

    public void logHistory(String nameAcc,String typeAction ){
        try(PrintWriter writer = new PrintWriter(new FileWriter(filepath2, true))) {
            LocalDateTime localDateTime = LocalDateTime.now();
            writer.print("Username of "+ nameAcc + " did action of  " +  typeAction + " | date :" + localDateTime);
        }
        catch (FileNotFoundException e){
            System.out.println("File not found!");
        }
        catch (IOException e) {
            System.out.println("Something went wrong!");
        }

    }
}
