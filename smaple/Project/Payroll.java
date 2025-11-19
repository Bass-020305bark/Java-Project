package Project;

import java.io.DataOutput;
import java.io.IOException;
import java.util.Scanner;

// ========================== Main class ============================
public class Payroll {

    Scanner scanner = new Scanner(System.in);
    HR hr = new HR("Bass", "zttk-100", "zttk100Bas", "Bass@zohocorp.com", 200000, "HR");

    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_MAGENTA = "\u001B[95m";
    public static final String BRIGHT_WHITE = "\u001B[97m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String BRIGHT_BLUE = "\u001B[94m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String RESET = "\u001B[0m";

    Chat chat = new Chat();

    // ===================== Main method ======================
    public static void main(String[] args) {

        CreateFolder folder = new CreateFolder("Project/EmployeeDetails", "EmployeeLists.csv");
        folder.folderCreation();
        folder.createFile();

        Payroll payroll = new Payroll();

        payroll.chat.CreateChatFolder();
        payroll.chat.createChatFile();

        System.out.println("\n");
        System.out.println("    " + BRIGHT_RED + "┌───────┐  " +
                BRIGHT_GREEN + "┌───────┐  " +
                BRIGHT_BLUE + "┌───────┐  " +
                BRIGHT_YELLOW + "┌───────┐" + RESET);
        System.out.println("    " + BRIGHT_RED + "│   Z   │  " +
                BRIGHT_GREEN + "│   O   │  " +
                BRIGHT_BLUE + "│   H   │  " +
                BRIGHT_YELLOW + "│   O   │" + RESET);
        System.out.println("    " + BRIGHT_RED + "└───────┘  " +
                BRIGHT_GREEN + "└───────┘  " +
                BRIGHT_BLUE + "└───────┘  " +
                BRIGHT_YELLOW + "└───────┘" + RESET);

        System.out.println("\nWelcome to ZOHO corporation !!!!\n");

        System.out.println("\n" + BRIGHT_YELLOW +
                "╔════════════════════════════════════════════════╗\n" +
                "║            Pay Roll Management System          ║\n" +
                "╚════════════════════════════════════════════════╝\n" + RESET);

        payroll.hr.toStoreEmployeeDetailsToArray();
        payroll.hr.toStoreManagerDetailsToArray();

        int loginExit = 0;
        String userId, password, role;
        String pass, userName;

        while (loginExit == 0) {

            // ===================================== Login ==================================
            int loginChoice = 0, employeeExit = 0, employeeChoice = 0, managerExit = 0, managerChoice = 0, hrChoice = 0,
                    hrExit = 0;
            System.out.println("\n" + BRIGHT_BLUE +
                    "╔════════════════════════════════╗\n" +
                    "║          Login System          ║\n" +
                    "╠════════════════════════════════╣\n" +
                    "║  1. Login                      ║\n" +
                    "║  " + RESET + BRIGHT_RED + "2. Exit                       " + RESET + BRIGHT_BLUE + "║\n" +
                    "╚════════════════════════════════╝\n" + RESET);
            boolean loginChoiceCheck = false;
            while (!loginChoiceCheck) {
                try {
                    System.out.print("\nEnter your choice : ");
                    loginChoice = payroll.scanner.nextInt();
                    loginChoiceCheck = true;
                } catch (Exception e) {
                    System.out.println("\nInvalid Input !!");
                    payroll.scanner.nextLine();
                }
            }
            role = "";
            boolean checkValidUser;
            switch (loginChoice) {
                case 1:
                    //============================ login form =============================
                    System.out.println("\n--- Login Form ---\n");
                    payroll.scanner.nextLine();
                    System.out.print("\nUser Id  : ");
                    userId = payroll.scanner.nextLine();
                    System.out.print("Password : ");
                    char ch[] = System.console().readPassword();
                    password = new String(ch);
                    if (userId.equals("zttk-100") && password.equals("zttk100Bas")) {
                        // ======================= check hr ===================
                        role = "hr";
                    } else {

                        // ============================ check authentication ==============================
                        Authentication authentication = new Authentication(userId, password);
                        checkValidUser = authentication.checkEmployee("Project/EmployeeDetails/EmployeeLists.csv",
                                userId, password);
                        if (checkValidUser) {
                            role = authentication.getRoleOfTheEmployee("Project/EmployeeDetails/EmployeeLists.csv",
                                    userId, password);
                        }
                    }
                    switch (role) {
                        case "employee":

                            // ======================= Employee role ========================
                            System.out.println("\n" + BRIGHT_CYAN +
                                    "╔════════════════════╗\n" +
                                    "    Role : Employee   \n" +
                                    "╚════════════════════╝" + RESET);
                            while (employeeExit == 0) {
                                System.out.println("\n" + BRIGHT_BLUE +
                                        "╔══════════════════════════════════════════╗\n" +
                                        "║           Employee Choices               ║\n" +
                                        "╠══════════════════════════════════════════╣" + RESET);
                                System.out.print(BRIGHT_WHITE +
                                        "║ 1. Personal Details                      ║\n" +
                                        "║ 2. Update Details                        ║\n" +
                                        "║ 3. Feedback                              ║\n" + RESET);

                                System.out.println(BRIGHT_RED +
                                        "║ 4. Exit                                  ║" + RESET);

                                System.out.println(BRIGHT_BLUE +
                                        "╚══════════════════════════════════════════╝\n" + RESET);
                                boolean empChoiceCheck = false;
                                while (!empChoiceCheck) {
                                    try {
                                        System.out.print("\nEnter your choice : ");
                                        employeeChoice = payroll.scanner.nextInt();
                                        empChoiceCheck = true;
                                    } catch (Exception e) {
                                        System.out.println("\nInvalid Input !!");
                                        payroll.scanner.nextLine();
                                    }
                                }
                                switch (employeeChoice) {

                                    case 1:
                                        // ===================== display details =======================
                                        System.out.println("\n==== Your Detail ====\n");
                                        payroll.hr.toStoreEmployeeDetailsToArray();
                                        ;
                                        System.out.println(payroll.hr.getEmployee(userId));
                                        break;
                                    case 2:
                                        System.out.println("\n" + BRIGHT_BLUE +
                                                "╔══════════════════════════════════════════╗\n" +
                                                "║             Update Choices               ║\n" +
                                                "╠══════════════════════════════════════════╣" + RESET);
                                        System.out.println(BRIGHT_WHITE +
                                                "║ 1. Update name                           ║\n" +
                                                "║ 2. Update password                       ║" + RESET);
                                        System.out.println(BRIGHT_BLUE +
                                                "╚══════════════════════════════════════════╝\n" + RESET);
                                        System.out.print("\nEnter your choice : ");
                                        int choice1 = payroll.scanner.nextInt();
                                        switch (choice1) {
                                            case 1:
                                                // ==================== Update name =======================
                                                System.out.println("\n==== Update name ====\n");
                                                payroll.scanner.nextLine();
                                                System.out.print("Enter new name : ");
                                                userName = payroll.scanner.nextLine();

                                                payroll.hr.toStoreEmployeeDetailsToArray();
                                                payroll.hr.toStoreManagerDetailsToArray();

                                                System.out.println(payroll.hr.updateUserName(userId, userName));

                                                payroll.hr.emptyFile("Project/EmployeeDetails/EmployeeLists.csv");
                                                payroll.hr.updateAssignTheFileValues();
                                                break;
                                            case 2:
                                                // =================== Update password =======================
                                                System.out.println("\n==== Update Password ====\n");
                                                payroll.scanner.nextLine();
                                                System.out.print("Enter new password : ");
                                                pass = payroll.scanner.nextLine();
                                                while (!(new PasswordCheck().checkPassword(pass))) {
                                                    System.out.println("\nInvalid password!!!\n");
                                                    System.out.print("Enter new password : ");
                                                    pass = payroll.scanner.nextLine();
                                                }
                                                payroll.hr.toStoreEmployeeDetailsToArray();
                                                payroll.hr.toStoreManagerDetailsToArray();

                                                System.out.println(payroll.hr.updatePassword(userId, pass));

                                                payroll.hr.emptyFile("Project/EmployeeDetails/EmployeeLists.csv");
                                                payroll.hr.updateAssignTheFileValues();
                                                break;
                                            default:
                                                System.out.println("Invalid choice !!");
                                                break;
                                        }
                                        break;
                                    case 3:
                                        System.out.println("\n" + BRIGHT_BLUE +
                                                "╔══════════════════════════════════════════╗\n" +
                                                "║                Feed Back                 ║\n" +
                                                "╠══════════════════════════════════════════╣" + RESET);
                                        System.out.println(BRIGHT_WHITE +
                                                "║ 1. Send feedback                         ║\n" +
                                                "║ 2. Show feedback                         ║" + RESET);
                                        System.out.println(BRIGHT_BLUE +
                                                "╚══════════════════════════════════════════╝\n" + RESET);
                                        System.out.print("\nEnter your choice : ");
                                        int choice2 = payroll.scanner.nextInt();
                                        switch (choice2) {
                                            case 1:
                                                // ================ put feed back =================
                                                payroll.toPutEmployeefeedBack(userId);
                                                System.out.println("\nFeed added successfully!!!");
                                                break;
                                            case 2:
                                                // ===================== show feed back =====================
                                                payroll.chat.toStoreTheFeedsToFeeArray();
                                                payroll.showEmployeeFeeds(userId);
                                                break;
                                            default:
                                                System.out.println("\nInvalid choice !!!");
                                                break;
                                        }
                                        break;
                                    case 4:
                                        // =========================== exit ==========================
                                        employeeExit = 1;
                                        break;

                                    default:
                                        System.out.println("\nInvalid choice!!");
                                        break;
                                }
                            }
                            break;

                        case "manager":

                            //==================== manager role =======================
                            System.out.println("\n" + BRIGHT_CYAN +
                                    "╔═══════════════════╗\n" +
                                    "    Role : Manager   \n" +
                                    "╚═══════════════════╝" + RESET);
                            while (managerExit == 0) {
                                System.out.println("\n" + BRIGHT_MAGENTA +
                                        "╔══════════════════════════════════════════╗\n" +
                                        "║            Manager Choices               ║\n" +
                                        "╠══════════════════════════════════════════╣" + RESET);
                                System.out.println(BRIGHT_WHITE +
                                        "║ 1. Display Team Employees                ║\n" +
                                        "║ 2. Provide Hike                          ║\n" +
                                        "║ 3. Feedback                              ║" + RESET);
                                System.out.println(BRIGHT_RED +
                                        "║ 4. Exit                                  ║" + RESET);
                                System.out.println(BRIGHT_MAGENTA +
                                        "╚══════════════════════════════════════════╝\n" + RESET);
                                boolean managerChoiceCheck = false;
                                while (!managerChoiceCheck) {
                                    try {
                                        System.out.print("\nEnter your choice : ");
                                        managerChoice = payroll.scanner.nextInt();
                                        managerChoiceCheck = true;
                                    } catch (Exception e) {
                                        System.out.println("\nInvalid Input !!");
                                        payroll.scanner.nextLine();
                                    }
                                }
                                switch (managerChoice) {
                                    case 1:
                                        // ====================== display team members =======================
                                        payroll.displayTeamMembers(userId);
                                        break;
                                    case 2:
                                        // ================================ provide hike =======================
                                        payroll.provideRating(userId);
                                        break;
                                    case 3:
                                        System.out.println("\n" + BRIGHT_BLUE +
                                                "╔══════════════════════════════════════════╗\n" +
                                                "║                Feed Back                 ║\n" +
                                                "╠══════════════════════════════════════════╣" + RESET);
                                        System.out.println(BRIGHT_WHITE +
                                                "║ 1. Send feedback                         ║\n" +
                                                "║ 2. Show feedback                         ║" + RESET);
                                        System.out.println(BRIGHT_BLUE +
                                                "╚══════════════════════════════════════════╝\n" + RESET);
                                        System.out.print("\nEnter your choice : ");
                                        int choice2 = payroll.scanner.nextInt();
                                        switch (choice2) {
                                            case 1:
                                                // ==================== to give feedback to meployee =====================
                                                payroll.toPutManagerFeedBack(userId);
                                                System.out.println("\nFeed added successfully!!!");
                                                break;
                                            case 2:
                                                // =================== to show feeds =====================
                                                payroll.chat.toStoreTheFeedsToFeeArray();
                                                payroll.showManagerFeeds(userId);
                                                break;
                                            default:
                                                System.out.println("\nInvalid choice !!\n");
                                                break;
                                        }
                                        break;
                                    case 4:
                                        // ====== exit ==========
                                        managerExit = 1;
                                        break;
                                    default:
                                        System.out.println("\nInvalid choice!!");
                                        break;
                                }
                            }
                            break;

                        case "hr":

                            // ================== hr role ==========================
                            System.out.println("\n" + BRIGHT_CYAN +
                                    "╔══════════════════╗\n" +
                                    "     Role : HR      \n" +
                                    "╚══════════════════╝" + RESET);
                            while (hrExit == 0) {
                                System.out.println("\n" + BRIGHT_GREEN +
                                        "╔════════════════════════════════════════════════════════╗\n" +
                                        "║                     HR Choices                         ║\n" +
                                        "╠════════════════════════════════════════════════════════╣" + RESET);
                                System.out.print(BRIGHT_WHITE +
                                        "║  1. Add Employee                                       ║\n" +
                                        "║  2. Display Employees                                  ║\n" +
                                        "║  3. Assign Manager                                     ║\n" +
                                        "║  4. Hike                                               ║\n" +
                                        "║  5. Remove employee                                    ║\n" + 
                                        "║  6. Send feedback                                      ║\n"+RESET);
                                System.out.println(BRIGHT_RED +
                                        "║  7. Exit                                               ║" + RESET);
                                System.out.println(BRIGHT_GREEN +
                                        "╚════════════════════════════════════════════════════════╝\n" + RESET);
                                boolean hrChoiceCheck = false;
                                while (!hrChoiceCheck) {
                                    try {
                                        System.out.print("\nEnter your choice : ");
                                        hrChoice = payroll.scanner.nextInt();
                                        hrChoiceCheck = true;
                                    } catch (Exception e) {
                                        System.out.println("\nInvalid Input !!");
                                        payroll.scanner.nextLine();
                                    }
                                }
                                switch (hrChoice) {
                                    case 1:

                                        System.out.println("\n" + BRIGHT_BLUE +
                                                "╔══════════════════════════════════════════╗\n" +
                                                "║               Add Person                 ║\n" +
                                                "╠══════════════════════════════════════════╣" + RESET);
                                        System.out.println(BRIGHT_WHITE +
                                                "║ 1. Add Employee                          ║\n" +
                                                "║ 2. Add Manager                           ║" + RESET);
                                        System.out.println(BRIGHT_BLUE +
                                                "╚══════════════════════════════════════════╝\n" + RESET);
                                        System.out.print("\nEnter your choice : ");
                                        int choice2 = payroll.scanner.nextInt();
                                        switch (choice2) {
                                            case 1:
                                                // ============== add employee ================
                                                System.out.println("\n===== Add Employee =====\n");
                                                payroll.addEmployees();
                                                ;
                                                break;
                                            case 2:
                                                // ================== add manager ===============
                                                System.out.println("\n===== Add Manager =====\n");
                                                payroll.addManager();
                                                break;
                                            default:
                                                System.out.println("\nInvalid choice !!");
                                                break;
                                        }
                                        break;
                                    case 2:
                                        System.out.println("\n" + BRIGHT_BLUE +
                                                "╔══════════════════════════════════════════╗\n" +
                                                "║             Display Details              ║\n" +
                                                "╠══════════════════════════════════════════╣" + RESET);
                                        System.out.println(BRIGHT_WHITE +
                                                "║ 1. Employee Details                      ║\n" +
                                                "║ 2. Manager Details                       ║" + RESET);
                                        System.out.println(BRIGHT_BLUE +
                                                "╚══════════════════════════════════════════╝\n" + RESET);
                                        System.out.print("\nEnter your choice : ");
                                        int choice1 = payroll.scanner.nextInt();

                                        switch (choice1) {
                                            case 1:
                                                // ================== display employees ====================
                                                System.out.println("\n===== Employee Details =====\n");
                                                System.out.println(payroll.hr.displayAllEmployess());
                                                break;
                                            case 2:
                                                // ================== display managers =========================
                                                System.out.println("\n===== Managers Details =====\n");
                                                System.out.println(payroll.hr.displayAllManagers());
                                                break;
                                            default:
                                                System.out.println("\nInvalid choice !!");
                                                break;
                                        }

                                        break;
                                    case 3:
                                        // ====================== Assign manager =============================
                                        System.out.println("\n===== Assign manager =====\n");
                                        payroll.assignedManager();
                                        break;
                                    case 4:
                                        System.out.println("\n" + BRIGHT_BLUE +
                                                "╔══════════════════════════════════════════╗\n" +
                                                "║                   Hike                   ║\n" +
                                                "╠══════════════════════════════════════════╣" + RESET);
                                        System.out.println(BRIGHT_WHITE +
                                                "║ 1. Show Hike                             ║\n" +
                                                "║ 2. Update Hike                           ║" + RESET);
                                        System.out.println(BRIGHT_BLUE +
                                                "╚══════════════════════════════════════════╝\n" + RESET);
                                        System.out.print("\nEnter your choice : ");
                                        int choice3 = payroll.scanner.nextInt();
                                        switch (choice3) {
                                            case 1:
                                                // ========================== show hike amount =======================
                                                System.out.println("\n==== Hike Amount ====\n");
                                                System.out.println("Amount => " + payroll.hr.hikeAmount);
                                                break;
                                            case 2:
                                                // ================= update hike amount ===========================
                                                System.out.println("\n==== Update hike amount ====\n");
                                                System.out.println("Current Amount => " + payroll.hr.hikeAmount);
                                                System.out.print("\nEnter the update value : ");
                                                double amount = payroll.scanner.nextDouble();
                                                payroll.hr.hikeAmount += amount;
                                                System.out.println("\nAmount updated successfully!!\n");
                                                break;
                                            default:
                                                System.out.println("Invalid choice!!!");
                                                break;
                                        }
                                        break;
                                    case 5:

                                        System.out.println("\n" + BRIGHT_BLUE +
                                                "╔══════════════════════════════════════════╗\n" +
                                                "║              Remove Person               ║\n" +
                                                "╠══════════════════════════════════════════╣" + RESET);
                                        System.out.println(BRIGHT_WHITE +
                                                "║ 1. Remove Employee                       ║\n" +
                                                "║ 2. Remove Manager                        ║" + RESET);
                                        System.out.println(BRIGHT_BLUE +
                                                "╚══════════════════════════════════════════╝\n" + RESET);
                                        System.out.print("\nEnter your choice : ");
                                        int choice4 = payroll.scanner.nextInt();
                                        switch (choice4) {
                                            case 1:
                                                // ======================= remove employee ===========================
                                                payroll.hr.toStoreEmployeeDetailsToArray();
                                                payroll.hr.toStoreManagerDetailsToArray();
                                                payroll.scanner.nextLine();
                                                System.out.println("\n==== Employees =====\n");
                                                System.out.println(payroll.hr.availableEmployees());
                                                System.out.println("\n--------------------------\n");
                                                System.out.print("\nEnter Id to remove : ");
                                                String id = payroll.scanner.nextLine();
                                                System.out.println(payroll.hr.removeEmployee(id));
                                                payroll.hr.emptyFile("Project/EmployeeDetails/EmployeeLists.csv");
                                                payroll.hr.updateAssignTheFileValues();
                                                break;
                                            case 2:
                                                // ======================= remove manager ==========================
                                                payroll.hr.toStoreEmployeeDetailsToArray();
                                                payroll.hr.toStoreManagerDetailsToArray();
                                                payroll.scanner.nextLine();
                                                System.out.println("\n==== Managers =====\n");
                                                System.out.println(payroll.hr.availableManagers());
                                                System.out.println("\n--------------------------\n");
                                                System.out.print("\nEnter Id to remove : ");
                                                String mid = payroll.scanner.nextLine();
                                                System.out.println(payroll.hr.removeManager(mid));
                                                payroll.hr.emptyFile("Project/EmployeeDetails/EmployeeLists.csv");
                                                payroll.hr.updateAssignTheFileValues();
                                                break;
                                            default:
                                                System.out.println("Invalid choice!!!");
                                                break;
                                        }
                                        break;
                                    case 6:
                                        // sned feedback to manager
                                        System.out.println("\n\n======== Available managers =============\n\n");
                                        payroll.sentFeedbackTomanager();
                                        break;

                                    case 7:
                                        // =============== exit ===================
                                        hrExit = 1;
                                        break;
                                    default:
                                        System.out.println("\nInvalid choice!!");
                                        break;
                                }
                            }
                            break;
                        default:
                            System.out.println("\nInvalid user!!");
                            break;
                    }

                    break;
                case 2:
                    // ================ exit ================
                    loginExit = 1;
                    break;
                default:
                    System.out.println("\nInvalid choice!!");
                    break;
            }

        }
    }
    // =================== Main method ==========================

    // ============ add employee =================
    void addEmployees() {

        String name, id, email, password, role, manager;
        double salary = 0;
        scanner.nextLine();
        System.out.print("\nEmployee name : ");
        name = scanner.nextLine();
        hr.checkDuplicateId();
        password = hr.generatePassword(name);
        email = hr.generateMail(name);
        id = hr.generateId();
        role = "employee";
        System.out.print("\nUser Id      : " + id);
        System.out.print("\nPassword     : " + password);
        System.out.print("\nEmail        : " + email);
        System.out.print("\nSalary(min - 10000) : ");
        while (!(salary>=10000)) {
            try {
            salary = scanner.nextDouble();
             System.out.print("\nSalary(min - 10000) : ");
            } catch (Exception e) {
                System.out.println("Invalid amount !!!");
                 System.out.print("\nSalary(min - 10000) : ");
                 scanner.nextLine();
            }
        }
        scanner.nextLine();
        System.out.println("\n\n==== Available managers ====\n");
        System.out.println(hr.availableManagers());
        System.out.println("\n============================\n");
        System.out.print("\nManager Id : ");
        manager = scanner.nextLine().toLowerCase();
        while (!hr.checkManagerId(manager)) {
            System.out.println("\nInvalid manager Id!!!");
            System.out.print("\nManager id   : ");
            manager = scanner.nextLine().toLowerCase();
        }
        Employee employee = new Employee(name, id, password, email, salary, role, manager);
        hr.addData(employee);
        hr.toStoreEmployeeDetailsToArray();
        System.out.println("\nEmployee added successfully!!\n");

    }

    // ================ add manager ==================
    void addManager() {

        String name, id, email, password, role;
        double salary = 0;
        scanner.nextLine();
        System.out.print("\nManager name : ");
        name = scanner.nextLine();
        hr.checkDuplicateId();
        password = hr.generatePassword(name);
        email = hr.generateMail(name);
        id = hr.generateId();
        role = "manager";
        System.out.print("\nUser Id             : " + id);
        System.out.print("\nPassword            : " + password);
        System.out.print("\nEmail               : " + email);
        System.out.print("\nSalary(min - 20000) : ");
        while (!(salary>=20000)) {
            try {
            salary = scanner.nextDouble();
            System.out.print("\nSalary(min - 20000) : ");
            } catch (Exception e) {
                System.out.println("Invalid amount !!!");
                 System.out.print("\nSalary(min - 20000) : ");
                 scanner.nextLine();
            }
        }

        scanner.nextLine();
        Manager manager = new Manager(name, id, password, email, salary, role);
        hr.addData(manager);
        hr.toStoreManagerDetailsToArray();
        System.out.println("\nManager added successfully!!\n");

    }

    // ===================== assignManager =========================
    void assignedManager() {

        scanner.nextLine();
        String employeeId, managerId;
        System.out.println("\n==== Available managers ====\n");
        System.out.println(hr.availableManagers());
        System.out.println("\n============================\n");
        System.out.print("\nManager id   : ");
        managerId = scanner.nextLine().toLowerCase();

        while (!hr.checkManagerId(managerId)) {
            System.out.println("\nInvalid manager Id!!!");
            System.out.print("\nManager id   : ");
            managerId = scanner.nextLine().toLowerCase();
        }

        System.out.println("\n==== Available Employees ====\n");
        System.out.println(hr.availableEmployees());
        System.out.println("\n============================\n");
        System.out.print("\nEmployee id  : ");
        employeeId = scanner.nextLine().toLowerCase();

        while(!hr.checkEmployeeId(employeeId)){
            System.out.println("\nInvalid employee Id!!!");
            System.out.print("\nEmployee id   : ");
            employeeId = scanner.nextLine().toLowerCase();
        }

        hr.assignManager(employeeId,managerId);
        hr.toStoreManagerDetailsToArray();
        hr.toStoreEmployeeDetailsToArray();

        hr.emptyFile("Project/EmployeeDetails/EmployeeLists.csv");
        hr.updateAssignTheFileValues();

        hr.toStoreManagerDetailsToArray();
        hr.toStoreEmployeeDetailsToArray();
        System.out.println("\nManager assigned successfully!!\n");

    }

    // ===================== display team members ====================
    void displayTeamMembers(String managerId) {

        System.out.println("\n==== Team Employees ====\n");
        FindTeamEmployees findTeamEmployees = new FindTeamEmployees();
        findTeamEmployees.addTeamEmployees(managerId);
        System.out.println(findTeamEmployees.displayTeamEmployees());
    }

    // ======================== provide rating ====================
    void provideRating(String managerId) {

        float rating;
        String id;
        FindTeamEmployees findTeamEmployees = new FindTeamEmployees();
        findTeamEmployees.addTeamEmployees(managerId);
        System.out.println("\n====== Team Employees list =======\n");
        scanner.nextLine();
        System.out.println(findTeamEmployees.provideHikeToEmployee());
        System.out.println("---------------------------------------");
        System.out.println("\n==== Provide Hike ====\n");
        System.out.print("Enter employee ID : ");
        id = scanner.nextLine().toLowerCase();

        while(!findTeamEmployees.checkTeamEmployee(id)){
            System.out.println("\nInvalid team employee Id");
            System.out.print("\nEnter employee ID : ");
            id = scanner.nextLine().toLowerCase();
        }

        System.out.print("Enter Hike percentage (20%-100%) : ");
        rating = scanner.nextFloat();
        while (rating < 20 || rating > 100) {
            System.out.println("\nInvalid percentage!!\n");
            System.out.print("\nEnter Hike percentage (20%-100%) : ");
            rating = scanner.nextFloat();
        }

        hr.toStoreEmployeeDetailsToArray();
        hr.toStoreManagerDetailsToArray();

        hr.addHike(rating, id);

        hr.emptyFile("Project/EmployeeDetails/EmployeeLists.csv");
        hr.updateAssignTheFileValues();

        // hr.toStoreEmployeeDetailsToArray();
        // hr.toStoreManagerDetailsToArray();

    }

    // =================== put the feedback ===========================
    void toPutEmployeefeedBack(String empId) {

        scanner.nextLine();
        String managerId = hr.findManagerId(empId);
        String empName = hr.findEmployeeName(empId);
        System.out.print("\nEnter you feed back : ");
        String feed = scanner.nextLine();
        String mName = hr.findManagerName(managerId);
        FeedBack feedBack = new FeedBack(feed, empId, managerId, empName, mName, "employee");
        chat.addFeeds(feedBack);
        chat.toStoreTheFeedsToFeeArray();
    }

    // ================= put manager feedback =======================
    void toPutManagerFeedBack(String mId) {
        scanner.nextLine();
        hr.toStoreEmployeeDetailsToArray();
        System.out.println("\n==== Employee List ====\n\n");
        FindTeamEmployees findTeamEmployees = new FindTeamEmployees();
        findTeamEmployees.addTeamEmployees(mId);
        System.out.println(findTeamEmployees.provideHikeToEmployee());
        System.out.println("----------------------------------\n");
        System.out.print("\nEnter the employee Id : ");
        String empId = scanner.nextLine();

        while(!findTeamEmployees.checkTeamEmployee(empId)){
            System.out.println("\nInvalid team employee Id");
            System.out.print("\nEnter employee ID : ");
            empId = scanner.nextLine().toLowerCase();
        }

        String eName = hr.findEmployeeName(empId);
        System.out.print("\nEnter your feedBack : ");
        String feed = scanner.nextLine();
        String mName = hr.findManagerName(mId);
        FeedBack feedBack = new FeedBack(feed, empId, mId, eName, mName, "manager");
        chat.addFeeds(feedBack);
        chat.toStoreTheFeedsToFeeArray();
    }

    // ================ hr feedback ====================

    void sentFeedbackTomanager(){

        System.out.println(hr.availableManagers());
        String id;
        scanner.nextLine();
        System.out.print("\nEnter manager Id : ");
        id = scanner.nextLine();
        while(!hr.checkManagerId(id)){
            System.out.println("\nInvalid input");
            System.out.print("\nEnter manager Id : ");
            id = scanner.nextLine();
        }
        String eName = hr.findManagerName(id);
        System.out.print("\nEnter your feedBack : ");
        String feed = scanner.nextLine();
        FeedBack feedBack = new FeedBack(feed, "zttk-100",id , "HR", eName , "hr");
        chat.addFeeds(feedBack);
        chat.toStoreTheFeedsToFeeArray();
    }

    // ===================== show employees feed ================
    void showEmployeeFeeds(String id) {
        System.out.println("\n==== Feed Backs ====\n");
        chat.toStoreTheFeedsToFeeArray();
        System.out.println(chat.showEmployeeFeeds(id));
        System.out.println("\n-------------------------------------");
    }

    // ============== show manager feed =======================
    void showManagerFeeds(String id) {
        System.out.println("\n==== Feed Backs ====\n");
        chat.toStoreTheFeedsToFeeArray();
        System.out.println(chat.showManagerFeeds(id));
        System.out.println("\n-------------------------------------");
    }

}
// ======================== Main class =========================