public abstract class User {
    private String userId;
    private String userName;
    private String password;
    private String email;
    private String phoneNumber;
    
    public User(){
        this.userId = "";
        this.userName = "";
        this.password = "";
        this.email = "";
        this.phoneNumber = "";
    }
    
    public User(String userId,String userName,String password,String email,String phoneNumber){
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    
    
    //Getters and Setters
    public String getUserId(){
        return userId;
    }
    
    public void setUserId(String userId){
        this.userId = userId;
    }
    
    public String getUserName(){
        return userName;
    }
    
    public void setUserName(String userName){
        this.userName = userName;
     }
    
    public String getPassword(){
        return password;
    }
    
    public void setPassword(String password){
        this.password = password;
     }
    
    public String getEmail(){
        return email;
    }
    
    public void setEmail(String email) {
        if (email.contains("@") && email.contains(".")) {
            this.email = email;
        } else {
            System.out.println("Warning: Invalid email format!");
            this.email = email; 
        }
    }
    
    public String getPhoneNumber() { 
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber; 
    }
    
    
    public abstract void displayMenu();
    
    @Override
    public String toString() {
        return String.format("ID: %-10s | Name: %-15s | Email: %-20s", userId, userName, email);
        }
   
        
}
    
