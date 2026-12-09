public class Admin extends User {
    private String employeeId;
    private String role;
    private String department;
    
    public Admin() {
        super();
        this.employeeId = "";
        this.role = "Staff";
        this.department = "General";
    }
    
    public Admin(String userId, String userName, String password, String email, String phoneNumber, 
                 String employeeId, String role, String department) {
        super(userId, userName, password, email, phoneNumber); 
        this.employeeId = employeeId;
        this.role = role;
        this.department = department;
    }
    
    // Getters and Setters
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    
    @Override
    public void displayMenu() {
        System.out.println("\n=== 🛠️ Admin Dashboard ===");
        System.out.println("Welcome, " + super.getUserName() + " | Role: " + this.role + " | Dept: " + this.department);
        
        if (this.department.equals("Ticketing") || this.role.equals("Manager")) {
            System.out.println("1. Manage Movies (Add/Edit/Delete) 🎬");
        }
        
        if (this.department.equals("Concession") || this.role.equals("Manager")) {
            System.out.println("2. Manage F&B Inventory 🍿");
        }
        
        if (this.role.equals("Manager")) {
            System.out.println("3. View Sales Reports 📊");
        }
        
        System.out.println("4. Exit 🚪");
    }
}
    
    
    
    
    
    
    

