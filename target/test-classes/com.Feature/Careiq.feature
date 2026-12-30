Feature: CareIQ Login Pages 

Scenario Outline: Login

Given User launch the CareIQ applications 
When User enters Email Address as "<email>" 
And User enters valid password "<Password>"
And User clicks the check box
Then User click the signIn to Clinic Console


Examples:
|email                           ||Password|
|test.hospitaladmin1@careiq.local||            |
|testadmin1@careiq.local    |     |Password123!|
|hospitaladmin1@careiq.local|     |Password    |
|test.hospitaladmin1@careiq.local||Password123!|

Scenario Outline: Verify Dashboard Appointment Module

Given User is logged into CareIQ application successfully
When User clicks Dashboard 
And User clicks View Details of first appointment 
And User scrolls down in appointment details 
And User verify  Cancel Appointment button is displayed 
And User closes appointment details 
And User selects Cardiology to view any Appointment is Booked for Today 
And User selects Internal Med to view any Appointment is Booked for Today 
And User selects pediatrics to view any Appointment is Booked for Today 
Then User should be able to view the pediatrics appointments 


Scenario Outline: Verify appointment calendar

Given User is logged into CareIQ application successfully
When User clicks the Appoinments menu 
And User changes Grid View to Roster Table 
And User changes Week view to Month view 
And User scrolls down to Providers section 
And User selected Peds provider 
And User select appointment date "25"
Then User should see the selected appointment date 


Scenario Outline: Register new patient and verify appoinment history

Given User is logged into CareIQ application successfully
When User clicks Patients 
And User click Register New Patient 
And User enters patient name "<name>"
And User enters date of birth "<date>"
And User enter blood group as "<bloodgroup>"
And User enters primary mobile number as"<number>"
And User select Tamil language  
And User clicks Save Patient Only 
And User navigates back to patients page
And User Opens first patient 
Then User clicks Appointment History  

Scenario Outline: Export first five patients 

Given User is logged into CareIQ application successfully
When User clicks Patients 
And User select first 5 patients 
Then User clicks Export Roster CSV 

Examples:
|name   ||date      ||bloodgroup| |number    |
|Qwerasw||21/02/2024||B+        | |9090909090|


Scenario Outline: Verify Doctor Leave Block and slot Templates

Given User is logged into CareIQ application successfully
When User clicks the Doctors menu 
And User opens the San Francisco doctor 
And User clicks Leave and Blocks 
And  User should see Upcoming Leave and Out of Office Blocks 
And User clicks Slot Templates 
Then User should see slot Template Section 

Scenario Outline: Verify Audit Compliance and User Roles Permissions
Given User is logged into CareIQ application successfully
When User clicks Setting menu 
And User clicks Audit and Compliance 
And User select Last 7 Days 
And User sould see the Audit and Compliance records 
And User clicks User and Roles 
And User select the Status filter 
And User select the Suspended users 
And User should see the user Suspended records 
And User clicks The Roles and Permissions 
Then User should see the Users & Role Access Control 
 
Scenario Outline: verify checkin details 
Given User is logged into CareIQ application successfully 
When User clicks CheckIn  menu 
And User changes Showing Today to All Dates 
And User click to view the first No-Show  
And User views the NO-show details 
Then User click Close button 


Scenario Outline: Forgot Password Functiolality

Given User launches the Application URL 
And User click the forgot password 
And User Redirect to Reset password page 
And User enters Registered emailID as "<emailId>"
And User choose verification Delivery method 
Then User clicks Send password Reset Instruction option 

Examples:
|emailId                    |
|hospitaladmin1@careiq.local|


