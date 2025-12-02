import java.util.Random;

public class Account extends Bank{

    String idUser;
     String name;
    String password;
    double balance;


    public Account(String name, String password, double balance){
        this.name = name;
        this.password = password;
        this.balance = balance;
    }


    public String idCreating(){
        Random random = new Random();
        idUser = this.name+Integer.toString(Math.abs(random.nextInt()));
       return idUser;

    }
    String getIdUser(){
        return this.idUser;
    }

    String getName(){
        return this.name;
    }
    String getPassword(){
        return this.password;
    }


}
