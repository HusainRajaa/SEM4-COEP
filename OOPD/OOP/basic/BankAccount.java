class BankAccount {
    private String Depositer;
    private int AccountNumber;
    private String AccountType;
    private double balance;
    private static int series = 1000000000;
    private String password;

    BankAccount(String name, String pass){
        Depositer = name;
        
        AccountNumber = ++series;
        balance = 0;
        AccountType = "Savings";
        password = pass;
    }
    BankAccount(String name,double bal, String pass ){
        Depositer = name;
      
        AccountNumber = ++series;
        balance = bal;
        AccountType = "Savings";
        password = pass;
    }
    BankAccount(String name,double bal,String type, String pass ){
        Depositer = name;
        
        AccountNumber = ++series;
        balance = bal;
        AccountType = type;
        password = pass;


    }

     void depositAmount(double amnt){
        balance += amnt;
    }
     boolean withdraw(double amnt, String pass){
         if(!pass.equals(password))
         {
            System.out.println("Password invalid");
            return false;
         }

        if(amnt > balance ){
            System.out.println("Amount exceeded your balance");
           return false;
        }
        else{
            balance -= amnt;
            return true;
        }
     }

     void DisplayName(){
        System.out.println("Account Holder Name : " + Depositer  );
        
     }
    
    void DisplayType(){
        System.out.println("Account type  : " + AccountType );

    
    }
    
    void DisplayAccountNumber(){

        System.out.println("Account Number  : " +  AccountNumber);
    }

    void DisplayAmount(){

        System.out.println("Account Balance  : " +  balance);
    }
    
    public static void main(String strgs[]){
        BankAccount user1 = new BankAccount("husainRaja",5000.00, "savings", "1234qwert");
        user1.depositAmount(2000);
        user1.withdraw(400,"1234qwert");
        user1.DisplayAccountNumber();
        user1.DisplayType();
        user1.DisplayAmount();
        user1.DisplayName();
    }




}




