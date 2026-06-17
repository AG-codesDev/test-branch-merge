package org.example;

public class Weblocator {

    public static String loginButton = "//button[@id='loginBtn']";
    public static String usernameInput = "//input[@name='username']";
    public static String passwordInput = "//input[@name='password']";
    public static String submitButton = "//button[@type='submit']";

    public static String searchBox = "//input[@placeholder='Search']";
    public static String searchIcon = "//button[contains(@class,'search-icon')]";
    public static String profileIcon = "//img[@alt='profile']";

    public static String logoutButton = "//a[text()='Logout']";
    public static String dashboardTitle = "//h1[contains(text(),'Dashboard')]";

    public static String menuButton = "//button[@aria-label='menu']";
    public static String settingsOption = "//span[text()='Settings']";
    public static String helpOption = "//span[text()='Help']";

    public static String addUserButton = "//button[contains(text(),'Add User')]";
    public static String userTable = "//table[@id='userTable']";
    public static String firstRow = "//table[@id='userTable']//tr[1]";

    public static String emailInput = "//input[@type='email']";
    public static String phoneInput = "//input[@type='tel']";
    public static String saveButton = "//button[text()='Save']";
    public static String cancelButton = "//button[text()='Cancel']";

    public static String alertMessage = "//div[contains(@class,'alert')]";
    public static String successMessage = "//div[contains(text(),'Success')]";
    public static String errorMessage = "//div[contains(text(),'Error')]";

    public static String rememberCheckbox = "//input[@type='checkbox']";
    public static String forgotPassword = "//a[contains(text(),'Forgot')]";

    public static String paginationNext = "//button[@aria-label='Next']";
    public static String paginationPrev = "//button[@aria-label='Previous']";

    public static String dropdown = "//select[@id='dropdown']";
    public static String dropdownOption2 = "//select[@id='dropdown']/option[2]";

    public static String modal = "//div[contains(@class,'modal')]";
    public static String modalClose = "//button[@class='close']";

    public static String notificationBell = "//i[contains(@class,'bell')]";
    public static String notificationItem = "//div[@class='notification-item']";

    public static String footerText = "//footer//p";
    public static String headerLogo = "//header//img";

    public static String sidebar = "//div[@class='sidebar']";
    public static String sidebarFirstItem = "//div[@class='sidebar']//a[1]";

    public static String uploadInput = "//input[@type='file']";
    public static String downloadLink = "//a[contains(text(),'Download')]";

    public static String toggleSwitch = "//input[@type='checkbox' and @role='switch']";
}