package com.pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pomclass {

    //WebDriver driver;
	public pomclass(WebDriver driver) {
		//this.driver = driver;
		PageFactory.initElements(driver,this);
		
		
	}
	
	//Login 
	
	@FindBy(xpath="//input[@type='email']")
	public WebElement Email;
	
	@FindBy(xpath="//input[@type='password']")
	public WebElement Password;
	
	@FindBy(xpath="//input[@name='rememberMe']")
	public WebElement checkbox;
	
	@FindBy(xpath="//button[@type='submit']")
	public WebElement signIn;
	
	//Dashboard 
	
	@FindBy(xpath="//span[normalize-space()='Dashboard']")
	public WebElement dashboard;
	
	@FindBy(xpath="//button[normalize-space()='View Details']")
	public WebElement viewDetails;
	
	@FindBy(xpath="//span[normalize-space()='Cancel appointment']")
	public WebElement cancelAppointment;
	
	@FindBy(xpath="//button[@aria-label='Close']")
	public WebElement closeAppointment;
	
	@FindBy(xpath="//button[normalize-space()='Cardiology']")
	public WebElement cardiology;
	
	@FindBy(xpath="//button[normalize-space()='Internal Med']")
	public WebElement internalMed;
	
	@FindBy(xpath="//button[normalize-space()='Pediatrics']")
	public WebElement pediatrics;
	
	
	
	//ForgotPassword
	
	@FindBy(xpath="//button[normalize-space()='Forgot Password?']")
	public WebElement ForgotPassword;
	
	@FindBy(xpath="//h2[@class='mt-2 text-[26px] font-semibold tracking-tight text-slate-900']")
	public WebElement resetPasswordHeading;
	
	@FindBy(xpath="//input[@type='email']")
	public WebElement resetEmail;
	
	@FindBy(xpath="//input[@value='webmail']")
	public WebElement encrypted;
	
	@FindBy(xpath="//button[@type='submit']")
	public WebElement sendResetInstructions;
	
	//Appointments

	@FindBy(xpath="//*[normalize-space()='Appointments']")
	public WebElement appointments;
	
	@FindBy(xpath="//button[normalize-space()='Roster Table']")
	public WebElement rosterTable;
	
	@FindBy(xpath="//button[normalize-space()='month']")
	public WebElement monthView;
	
	@FindBy(xpath="//h2[@class='flex items-center gap-2 text-lg font-bold text-slate-950']")
	public WebElement ProviderSection;
	
	@FindBy(xpath="//div[@class='cursor-pointer rounded-md px-3 py-1.5 text-xs font-semibold transition-colors bg-emerald-800 text-white']")
	public WebElement PedsProvider;
	
	@FindBy(xpath="//div[@class='mx-auto my-0.5 flex h-8 w-full max-w-9 items-center justify-center rounded-lg text-xs bg-emerald-900 font-bold text-white']")
	public WebElement Calenderdate;
	
	//Patients
	
	@FindBy(xpath="//span[normalize-space()='Patients']")
	public WebElement patients;
	
	@FindBy(xpath="//button[normalize-space()='Register New Patient']")
	public WebElement registerPatient;
	
	@FindBy(xpath="//input[@name='name']")
	public WebElement fullName;
	
	@FindBy(xpath="//input[@name='dateOfBirth']")
	public WebElement dob;
	
	@FindBy(xpath="//input[@name='bloodGroup']")
	public WebElement bloodGroup;
	
	@FindBy(xpath="//input[@name='phone']")
	public WebElement mobileNumber;
	
	@FindBy(xpath="//button[normalize-space()='Tamil']")
	public WebElement Tamil;
	
	@FindBy(xpath="//button[normalize-space()='Save Patient Only']")
	public WebElement savePatient;
	
	
	@FindBy(xpath="//p[normalize-space()='Arivalagan']")
	public WebElement firstPatient;
	
	@FindBy(xpath="//span[normalize-space()='2. Appointment History']")
	public WebElement appointmentHistory;
	
	//Doctors
	
	@FindBy(xpath="//span[normalize-space()='Doctors']")
	public WebElement Doctors;
	
	@FindBy(xpath="//div[@class='flex items-center justify-between']")
	public WebElement SanFrancisco;
	
	@FindBy(xpath="//span[normalize-space()='Leave & Blocks']")
	public WebElement LeaveBlocks;
	
	@FindBy(xpath="//h4[@class='text-xs font-bold text-gray-900 uppercase tracking-wider']")
	public WebElement upcomingLeave;
	
	@FindBy(xpath="//span[normalize-space()='Slot Templates']")
	public WebElement slotTemplates;
	
	//Settings
	@FindBy(xpath="//span[normalize-space()='Settings']")
	public WebElement settings;
	
	@FindBy(xpath="//span[normalize-space()='Audit & Compliance']")
	public WebElement auditCompliance;
	
	@FindBy(xpath="//button[normalize-space()='Last 7 Days']")
	public WebElement last7Days;
	
	@FindBy(xpath="//span[@class='whitespace-nowrap'][normalize-space()='Users & Roles']")
	public WebElement userRoles;
	
	@FindBy(xpath="//div[contains(text(),'Status: All')]")
	public WebElement statusAll;
	
	@FindBy(xpath="//div[@class='react-select__single-value css-32yknx-singleValue'][normalize-space()='Suspended']")
	public WebElement suspended;
	
	@FindBy(xpath="//button[normalize-space()='Roles & Permissions']")
	public WebElement rolesPermissions;

	//CheckIn 
	
	@FindBy(xpath="//span[normalize-space()='Check-in']")
	public WebElement checkIn;
	
	@FindBy(xpath="//*[contains(text(),'Patient Check-in & Intake Control Tower')]")
	public WebElement checkInHeading;
	
	@FindBy(xpath="//button[normalize-space()='Showing: Today']")
	public WebElement showingToday;

	@FindBy(xpath="//button[normalize-space()='Showing: All Dates']")
	public WebElement allDates;
	
	@FindBy(xpath="(//button[normalize-space()='View'])[1]")
	public WebElement firstNoShowview;
	
	@FindBy(xpath="//button[normalize-space()='Close']")
	public WebElement closeButton;
}

