import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 初始化 UserManager
        UserManager manager = new UserManager(); 
        
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n=================================");
            System.out.println("   TARUMT Cinema System Menu     ");
            System.out.println("=================================");
            System.out.println("1. Register New Customer (Create)");
            System.out.println("2. User Login (Read)");               // 🆕 新增的登录选项
            System.out.println("3. View All Users (Test Use Only)");  // 挪到第3个
            System.out.println("4. Exit");                            // 退出变成第4个
            System.out.print("Please select an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // 清除回车符

            if (choice == 1) {
                // --- 注册逻辑保持不变 ---
                System.out.println("\n--- 📝 Customer Registration ---");
                // 1. Name 验证 (不能为空)
                String name = "";
                while (true) {
                    System.out.print("Enter your Name: ");
                    name = scanner.nextLine();
                    if (!name.trim().isEmpty()) {
                        break; // 名字不为空，跳出循环
                    } else {
                        System.out.println("❌ Name cannot be empty. Please try again.");
                    }
                }
                
                // 2. Password 验证 (必须 6 位及以上)
                String password = "";
                while (true) {
                    System.out.print("Enter your Password (min 6 characters): ");
                    password = scanner.nextLine();
                    if (password.length() >= 6) {
                        break; 
                    } else {
                        System.out.println("❌ Invalid Password! Must be at least 6 characters long.");
                    }
                }
                
                // 3. Email 验证 (必须包含 @ 和 .com)
                String email = "";
                while (true) {
                    System.out.print("Enter your Email: ");
                    email = scanner.nextLine();
                    if (email.contains("@") && email.contains(".com")) {
                        break;
                    } else {
                        System.out.println("❌ Invalid Email format! Must contain '@' and '.com'.");
                    }
                }
                
                // 4. Phone Number 验证 (必须以 01 开头，且必须刚好 10 位数字)
                String phone = "";
                while (true) {
                    System.out.print("Enter your Phone Number: ");
                    phone = scanner.nextLine();
                    // 确保它以 01 开头，并且长度严格等于 10 位
                    if (phone.startsWith("01") && phone.length() == 10) {
                        break;
                    } else {
                        System.out.println("❌ Invalid Phone Number! Must start with '01' and be exactly 10 digits.");
                    }
                }
                
                manager.registerCustomer(name, password, email, phone);

            } else if (choice == 2) {
                // --- 🔐 核心功能：用户登录 ---
                System.out.println("\n--- 🔐 User Login ---");
                System.out.print("Enter Email: ");
                String email = scanner.nextLine();
                
                System.out.print("Enter Password: ");
                String password = scanner.nextLine();
                
                // 传给 Manager 验证，并接收返回的用户对象
                User loggedInUser = manager.login(email, password);
                
                if (loggedInUser != null) {
                    // 🌟 OOP 核心亮点：多态！
                    // 登录成功后，调用这个用户的专属菜单
                    loggedInUser.displayMenu(); 
                    
                    // ==========================================
                    // 进入登录后的“二级菜单” (开始我们的 Update 逻辑)
                    // ==========================================
                    boolean isLoggedIn = true;
                    
                    while(isLoggedIn){
                        System.out.println("\n--- User Actions ---");
                        System.out.println("1. Update Password(Update)");
                        
                        if(loggedInUser instanceof Customer){
                            System.out.println("2. Top-up Balance (Update)");
                        }
                        System.out.println("3. Delete Account (Delete)️");
                        System.out.println("4. Logout (Return to Main Menu)");
                        System.out.print("Select an action: ");
                        
                        int subChoice = scanner.nextInt();
                        scanner.nextLine();
                        
                        if(subChoice == 1){
                           System.out.print("Enter Old Password: ");
                           String oldPassword = scanner.nextLine();
                           System.out.print("Enter New Password: ");
                           String newPassword = scanner.nextLine();
                           
                           manager.updatePassword(loggedInUser, oldPassword, newPassword);
                           
                        }else if(subChoice == 2 && loggedInUser instanceof Customer){
                            System.out.print("Enter amount to top-up: RM ");
                            double amount = scanner.nextDouble();
                            scanner.nextLine();
                            
                            manager.topUpBalance((Customer) loggedInUser, amount);
                            
                         } else if (subChoice == 3) {
                            // --- 🗑️ 核心功能：注销账号 (Delete) ---
                            System.out.println("⚠️ WARNING: This action cannot be undone.");
                            System.out.print("Please enter your password to confirm deletion: ");
                            String confirmPass = scanner.nextLine();
                            
                            // 调用 manager 的删除方法
                            boolean isDeleted = manager.deleteAccount(loggedInUser, confirmPass);
                            
                            if (isDeleted) {
                                // 🌟 重点：如果账号删除了，必须强制退出登录状态！
                                isLoggedIn = false; 
                            }   
                        }else if(subChoice == 4){
                            System.out.println("Logging out... Returning to main menu.");
                            isLoggedIn = false; // 结束二级循环，回到外面的一级大循环
                        }else {
                            System.out.println("❌ Invalid option.");
                        }
                    }
                }

            } else if (choice == 3) {
                // --- 测试查看功能 ---
                manager.displayAllUsers();
                
            } else if (choice == 4) {
                // --- 退出系统 ---
                System.out.println("Exiting system... Goodbye! 👋");
                isRunning = false;
                
            } else {
                System.out.println("❌ Invalid option. Please try again.");
            }
        }
        
        scanner.close();
    }
}