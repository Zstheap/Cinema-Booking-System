public class Customer extends User{
    private double balance;
    private int loyaltyPoints;
    private String membershipLevel;
    
    public Customer(){
        super();
        this.balance= 0.0;
        this.loyaltyPoints = 0;
        this.membershipLevel = "Silver";
    }
    
    public Customer(String userId, String userName, String password, String email,String phoneNumber, double balance) {
        super(userId, userName, password, email,phoneNumber); 
        this.balance = balance;
        this.loyaltyPoints = 0;
        this.membershipLevel = "Silver";
    }
    
    
    public double getBalance() {
        return balance;
    }
    
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Error: Balance cannot be negative.");
        }
    }
    
    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
        checkMembershipUpgrade();
    }
    
    public String getMembershipLevel() {
        return membershipLevel;
    }

    public void setMembershipLevel(String membershipLevel) {
        this.membershipLevel = membershipLevel;
    }
    
    private void checkMembershipUpgrade(){
        if(this.loyaltyPoints >=1000 && !this.membershipLevel.equals("Platinum")){
            this.membershipLevel = "Platunum";
            System.out.println("🎉 Congratulations! You have been upgraded to Platinum member!");
        }else if (this.loyaltyPoints >= 500 && this.loyaltyPoints < 1000 && !this.membershipLevel.equals("Gold")) {
            this.membershipLevel = "Gold";
            System.out.println("🎉 Congratulations! You have been upgraded to Gold member!");
            }
    }
        
        
    
    
    
    @Override
    public void displayMenu() {
        System.out.println("=== Welcome: " + super.getUserName() + " ===");
        System.out.println("1. Purchase Ticket🎟️");
        System.out.println("2. Purchase a Bundle🍟");
        System.out.println("3. View my order📚");
        System.out.println("4. Exit🚪");
    }
    
    public void recharge(double amount){
        this.balance += amount;
        System.out.println("Top-up successful!\nCurrent balance: " + this.balance);
    }
    
    

    
}
