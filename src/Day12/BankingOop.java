package Day12;

public class BankingOop {
    //Abstraction is implemented, as what the RBI obtaining as float must be followed by other banks like SBI, hdfc
    public static void main(String [] args){
        SbiAccount s1 = new SbiAccount();
        System.out.println(s1.checkBalance());
        //s1.accName = "Shree";
        s1.deposit(1000);
        System.out.println(s1.getBalance());
        //System.out.println(s1.getName());
        //s1.accName="Raj";
        s1.setName("Satheesh");
        System.out.println(s1.getName());
        s1.deposit(1000);
    }
}
//Rbi tells only what to do, so its abstract
interface rbi{
    public void deposit(float amount);
    public void withdraw(float withdraw);
    public float checkBalance();
}
class SbiAccount implements rbi{
    //String accName;
    private String accName;
    //int accId;
    private int accId;
    //float balance;
    private float balance;
    //Getter and Setter
    public String getName(){
        return accName;
    }
    public int getAccId(){
        return accId;
    }
    public float getBalance(){
        return balance;
    }
    //Setter
    public void setName(String Name){
        //this.accName = accName;
        accName = Name;
    }
    public void setAccId(int id){
        accId =id;
    }
    public void setBalance(float balance){
        this.balance=balance;
    }
    public void deposit(float amount){
        balance = balance + amount;
        System.out.println("Amount deposited in " + accName + ", Account Rs.: " + amount + " Remaining balance: " + balance);
    }
    public void withdraw(float amount){
        balance = balance - amount;
        System.out.println("Amount withdrawn: " + amount + "Remaining balance: " + balance);
    }
    public float checkBalance(){
        return balance;
    }
}

class hdfc implements rbi{
    String accName;
    int accId;
    float balance;
    public void deposit(float amount){
        balance = balance + amount;
        System.out.print("Amount deposited: " + amount + "Remaining balance: " + balance);
    }
    public void withdraw(float amount){
        balance = balance - amount;
        System.out.print("Amount withdrawn: " + amount + "Remaining balance: " + balance);
    }
    public float checkBalance(){
        return balance;
    }
}