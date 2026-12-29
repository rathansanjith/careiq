package stepdefinition;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.Baseclass;
import com.pomClass.pomclass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinition extends Baseclass{
	
    //WebDriver driver;
	pomclass details; //= new pomclass(driver);
	WebDriverWait wait;
	
	
	
	// Login 
	
	
	@Given("User launch the CareIQ applications")
	public void user_launch_the_care_iq_applications() {
		
	    	    //Baseclass.LaunchBrowser();
	    	    details = new pomclass(driver);
	    	    
	    	    wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	@When("User enters Email Address as {string}")
	public void user_enters_email_address_as(String email) {
		wait.until(ExpectedConditions.visibilityOf(details.Email));
		sendKeys(details.Email,email);    
	}
	@When("User enters valid password {string}")
	public void user_enters_valid_password(String Password) {
	    wait.until(ExpectedConditions.visibilityOf(details.Password));
		sendKeys(details.Password, Password);
		
	}
	@When("User clicks the check box")
	public void user_clicks_the_check_box() {

         click(details.checkbox);      
		
	}
	@Then("User click the signIn to Clinic Console")
	public void user_click_the_signin_to_clinic_console() {
	
		click(details.signIn);
	
	}

	// Dashboard
	
	
	@When("User clicks Dashboard")
	public void user_clicks_dashboard() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.dashboard)).click();
	}
	@When("User clicks View Details of first appointment")
	public void user_clicks_view_details_of_first_appointment() {
		
		wait.until(ExpectedConditions.elementToBeClickable(details.viewDetails)).click();
	}
	//@When("User scrolls down in appointment details")
	//public void user_scrolls_down_in_appointment_details() {
	    
		//wait.until(ExpectedConditions.visibilityOf(details.cancelAppointment));
		
		//((org.openqa.selenium.JavascriptExecutor)driver).executeScript("window.scrollBy(0,100);");
	//}
	@When("User verify  Cancel Appointment button is displayed")
	public void user_verify_cancel_appointment() {
	   
		wait.until(ExpectedConditions.visibilityOf(details.cancelAppointment));
		
		System.out.println("Cancel Appointment button is displayed");
	}
	@When("User closes appointment details")
	public void user_closes_appointment_details() {
	   
		wait.until(ExpectedConditions.elementToBeClickable(details.closeAppointment)).click();
	}
	@When("User selects Cardiology to view any Appointment is Booked for Today")
	public void user_selects_cardiology_to_view_any_appointment_is_booked_for_today() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.cardiology)).click();
	}
	@When("User selects Internal Med to view any Appointment is Booked for Today")
	public void user_selects_internal_med_to_view_any_appointment_is_booked_for_today() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.internalMed)).click();
	}
	@When("User selects pediatrics to view any Appointment is Booked for Today")
	public void user_selects_pediatrics_to_view_any_appointment_is_booked_for_today() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.pediatrics)).click();
	}
	@Then("User should be able to view the pediatrics appointments")
	public void user_should_be_able_to_view_the_pediatrics_appointments() {
	   
		wait.until(ExpectedConditions.elementToBeClickable(details.pediatrics));
		
		System.out.println("Pediatrics selected successfully");
	}
	
	
	//appointments calendar
	
	
	@Given("User is logged into CareIQ application")
	public void user_is_logged_into_care_iq_application() {
	    details = new pomclass(driver);
	    
	    wait = new WebDriverWait(driver,Duration.ofSeconds(15));
	    
	}
	@When("User clicks the Appoinments menu")
	public void user_clicks_the_appoinments_menu() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.appointments)).click();
	}
	@When("User changes Grid View to Roster Table")
	public void user_changes_grid_view_to_roster_table() {
		
	    wait.until(ExpectedConditions.elementToBeClickable(details.rosterTable)).click();
	}
	@When("User changes Week view to Month view")
	public void user_changes_week_view_to_month_view() {
		
	   wait.until(ExpectedConditions.elementToBeClickable(details.monthView)).click();
	   
	}
	@When("User scrolls down to Providers section")
	public void user_scrolls_down_to_providers_section() {
		
           ((org.openqa.selenium.JavascriptExecutor)driver).executeScript("window.scrollBy(0,100);");
	}
	@When("User selected Peds provider")
	public void user_selected_peds_provider() {
	    wait.until(ExpectedConditions.elementToBeClickable(details.PedsProvider)).click();
	}
	@When("User select appointment date {string}")
	public void user_select_appointment_date(String Date) {
	    click(details.Calenderdate);
	}
	@Then("User should see the selected appointment date")
	public void user_should_see_the_selected_appointment_date() {
	    System.out.println("Appointment calender date selected successfully");
	    
	}
	
	//Register new Patients 
	
	
	@When("User clicks Patients")
	public void user_clicks_patients() {
	   
		wait.until(ExpectedConditions.elementToBeClickable(details.patients)).click();
	}
	@When("User click Register New Patient")
	public void user_click_register_new_patient() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.registerPatient)).click();
	}
	@When("User enters patient name {string}")
	public void user_enters_patient_name(String name) {
	    
		wait.until(ExpectedConditions.visibilityOf(details.fullName)).sendKeys(name);
	}
	@When("User enters date of birth {string}")
	public void user_enters_date_of_birth(String date) {
	   
		WebElement dob = wait.until(ExpectedConditions.visibilityOf(details.dob));
		LocalDate parsedDate = LocalDate.parse(date,DateTimeFormatter.ofPattern("dd/MM/yyy"));
		dob.sendKeys(parsedDate.toString());
	}
	@When("User enter blood group as {string}")
	public void user_enter_blood_group_as(String bloodgroup) {

		wait.until(ExpectedConditions.visibilityOf(details.bloodGroup)).sendKeys(bloodgroup);
	}
	@When("User enters primary mobile number as {string}")
	public void user_enters_primary_mobile_number_as_number(String number) {
	  
	 wait.until(ExpectedConditions.visibilityOf(details.mobileNumber)).sendKeys(number);
				
	}
	@When("User select Tamil language")
	public void user_select_tamil_language() {
	
	   Baseclass.wait.until(ExpectedConditions.elementToBeClickable(details.Tamil)).click();
	}
	
	@When("User clicks Save Patient Only")
	public void user_clicks_save_patient_only() {
	    
		WebElement save = wait.until(ExpectedConditions.elementToBeClickable(details.savePatient));
		save.click();
	}
	
	@When("User navigates back to patients page")
	public void user_navigates_back_to_patients_page() {
		    
	driver.navigate().back();
			
	wait.until(ExpectedConditions.visibilityOf(details.patients)).click();
		}
	
	@When("User Opens first patient")
	public void user_opens_first_patient() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.firstPatient)).click();
	}
	@When("User clicks Appointment History")
	public void user_clicks_appointment_history() {
	    wait.until(ExpectedConditions.elementToBeClickable(details.appointmentHistory)).click();
	    System.out.println("Patient Appointment History opened successfully");
	    
	}
	
	//Doctors
	
	
	@When("User clicks the Doctors menu")
	public void user_clicks_the_doctors_menu() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.Doctors)).click();
	}
	@When("User opens the San Francisco doctor")
	public void user_opens_the_san_francisco_doctor() {
	    wait.until(ExpectedConditions.elementToBeClickable(details.SanFrancisco)).click();
	}
	@When("User clicks Leave and Blocks")
	public void user_clicks_leave_and_blocks() {
	    wait.until(ExpectedConditions.elementToBeClickable(details.LeaveBlocks)).click();
	}
	@When("User should see Upcoming Leave and Out of Office Blocks")
	public void user_should_see_upcoming_leave_and_out_of_office_blocks() {
	    wait.until(ExpectedConditions.visibilityOf(details.upcomingLeave));
	    System.out.println("Upcoming Leave & Out-of-Office Blocks displayed");
	}
	@When("User clicks Slot Templates")
	public void user_clicks_slot_templates() {
	    wait.until(ExpectedConditions.elementToBeClickable(details.slotTemplates)).click();
	}
	@Then("User should see slot Template Section")
	public void user_should_see_slot_template_section() {
	    
		wait.until(ExpectedConditions.visibilityOf(details.slotTemplates));
		
		System.out.println("Slot Templates displayed successfully");
		
	}

	//setting 
	
	@When("User clicks Setting menu")
	public void user_clicks_setting_menu() {
	   
		wait.until(ExpectedConditions.elementToBeClickable(details.settings)).click();
	}
	@When("User clicks Audit and Compliance")
	public void user_clicks_audit_and_compliance() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.auditCompliance)).click();
	}
	@When("User select Last {int} Days")
	public void user_select_last_days(Integer int1) {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.last7Days)).click();
		
	}
	@When("User sould see the Audit and Compliance records")
	public void user_sould_see_the_audit_and_compliance_records() {
		
		System.out.println("Audit Compliance records verified");
	   
	}
	@When("User clicks User and Roles")
	public void user_clicks_user_and_roles() {
	   
		wait.until(ExpectedConditions.elementToBeClickable(details.userRoles)).click();
	}
	@When("User select the Status filter")
	public void user_select_the_status_filter() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.statusAll)).click();
	}
	@When("User select the Suspended users")
	public void user_select_the_suspended_users() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.suspended)).click();
	}
	@When("User should see the user Suspended records")
	public void user_should_see_the_user_suspended_records() {
	    
		System.out.println("User records displayed successfully");
		
	}
	@When("User clicks The Roles and Permissions")
	public void user_clicks_the_roles_and_permissions() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.rolesPermissions)).click();
	}
	@Then("User should see the Users & Role Access Control")
	public void user_should_see_the_users_role_access_control() {
	    
		System.out.println("User should see the Users & Role Access Control");
		
	}
	
	//CheckIn 
	
	
	@Given("User is logged into CareIQ application successfully")
	public void user_is_logged_into_care_iq_application_successfully() {
	    
	}
	
	@When("User clicks CheckIn  menu")
	public void user_clicks_check_in_menu() {
	    
		wait.until(ExpectedConditions.elementToBeClickable(details.checkIn)).click();
	}
	@When("User changes Showing Today to All Dates")
	public void user_changes_showing_today_to_all_dates() {
	    wait.until(ExpectedConditions.elementToBeClickable(details.showingToday)).click();
	    
	    wait.until(ExpectedConditions.elementToBeClickable(details.allDates)).click();
	    
	}
	@When("User scroll down to view all appointment records")
	public void user_scroll_down_to_view_all_appointment_records() {
	    
	}
	@When("User scroll back to top")
	public void user_scroll_back_to_top() {
	    
	}
	@When("User click to view the first No-Show")
	public void user_click_to_view_the_first_no_show() {
		
		wait.until(ExpectedConditions.elementToBeClickable(details.firstNoShowview)).click();
	}
	@When("User views the NO-show details")
	public void user_views_the_no_show_details() {
	    
	}
	@Then("User click Close button")
	public void user_click_close_button() {
				
				wait.until(ExpectedConditions.elementToBeClickable(details.closeButton)).click();
				
				System.out.println("Appointment details closed successfully");
				
	}

//Forgot password
	
	
	@Given("User launches the Application URL")
	public void user_launches_the_application_url() {
	    Baseclass.LaunchBrowser();
	    
	    details = new pomclass(driver);
	}
	@Given("User click the forgot password")
	public void user_click_the_forgot_password() {
	    click(details.ForgotPassword);
	}
	@Given("User Redirect to Reset password page")
	public void user_redirect_to_reset_password_page() {

		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		
		wait.until(ExpectedConditions.visibilityOf(details.resetPasswordHeading));
	}
	@Given("User enters Registered emailID as {string}")
	public void user_enters_registered_email_id_as(String emailId) {
		
	    WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	    
	    WebElement email = wait.until(ExpectedConditions.elementToBeClickable(details.resetEmail));
	    email.clear();
	    email.sendKeys(emailId);
	}
	@Given("User choose verification Delivery method")
	public void user_choose_verification_delivery_method() {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		
		WebElement method = wait.until(ExpectedConditions.elementToBeClickable(details.encrypted));
		
		method.click();
	}
	
	@Then("User clicks Send password Reset Instruction option")
	public void user_clicks_send_password_reset_instruction_option() {
	    
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		
		WebElement send =wait.until(ExpectedConditions.elementToBeClickable(details.sendResetInstructions));
		
		send.click();
	}

}
