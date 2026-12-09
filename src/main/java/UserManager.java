import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class UserManager {
    private ArrayList<User> userList;
    
    public UserManager() {
        this.userList = new ArrayList<>();
        
        // 🌟 核心修改：系统启动时，直接硬编码（Hardcode）一个默认的超级管理员
        Admin defaultAdmin = new Admin(
            "A001",              // userId
            "SuperAdmin",        // userName
            "admin123",          // password
            "admin@cinema.com",  // email
            "0198765432",        // phoneNumber
            "EMP001",            // employeeId
            "Manager",           // role (经理权限)
            "Ticketing"          // department
        );
        this.userList.add(defaultAdmin); // 把管理员加入到用户列表里！
        
        loadUsersFromFile(); 
    }
    
    // ==========================================
    // C - Create
    // ==========================================
    public void registerCustomer(String userName, String password, String email, String phoneNumber) {
        // 1. 自动生成一个 userId
        String newId = "C" + String.format("%03d", userList.size() + 1);
        // 2. 新用户注册时，默认余额为 0.0
        double initialBalance = 0.0;
        // 3. 实例化一个新的 Customer 对象
        Customer newCustomer = new Customer(newId, userName, password, email, phoneNumber, initialBalance);
        // 4. 将新用户加入到列表中
        userList.add(newCustomer);

        System.out.println("\n✅ Registration Successful!");
        System.out.println("Welcome " + userName + "! Your User ID is: " + newId);
        System.out.println("You are now a [" + newCustomer.getMembershipLevel() + "] member.");
    }
    
    public void displayAllUsers() {
        System.out.println("\n--- Current Users in System ---");
        for (User u : userList) {
            System.out.println(u.toString());
        }
    }
    
    // ==========================================
    // R - Read
    // ==========================================
    public User login(String email, String password) {
        for (User u : userList) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
                System.out.println("✅ Login Successful! Welcome back, " + u.getUserName());
                return u; 
            }
        }
        // 💡 修正点：这部分代码被我挪上来了，并加上了 } 关闭 login 方法
        System.out.println("❌ Login Failed: Invalid email or password.");
        return null; 
    } // <--- login 方法在这里正式结束
    
    // ==========================================
    // U - Update
    // ==========================================
    public boolean updatePassword(User user, String oldPassword, String newPassword){
        if(user.getPassword().equals(oldPassword)){
            user.setPassword(newPassword);
            System.out.println("✅ Password updated successfully!");
            return true;
        } else {
            System.out.println("❌ Update failed: Incorrect old password.");
            return false;
        }
    }

    public void topUpBalance(Customer customer, double amount) {
        if (amount > 0) {
            customer.recharge(amount); 
        } else {
            System.out.println("❌ Invalid amount. Top-up must be greater than 0.");
        }
    }
    
    
    // ==========================================
    // D - Delete (注销账号)
    // ==========================================
    
    public boolean deleteAccount(User user, String passwordConfirm) {
        // 1. 安全校验：确认输入的密码和当前用户的密码一致
        if (user.getPassword().equals(passwordConfirm)) {
            // 2. 从 ArrayList 中移除这个用户对象
            userList.remove(user);
            System.out.println("✅ Account deleted successfully. We are sad to see you go!");
            return true; // 删除成功
        } else {
            System.out.println("❌ Deletion failed: Incorrect password.");
            return false; // 删除失败
        }
    }
    
    
    
    // ==========================================
    // Data Storage (待开发)
    // ==========================================
    private void loadUsersFromFile() {
        // 这里需要写 Scanner 读取 txt 的代码
    }

    public void saveUsersToFile() {
        // 这里需要写 FileWriter 写入 txt 的代码
    }
}