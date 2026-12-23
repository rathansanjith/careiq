Feature: CareIQ Login Pages 

Scenario Outline: Login

Given User launch the CareIQ applications 
When User enters Email Address as "<email>" 
And User enters valid password "<Password>"
And User clicks the check box
Then User click the signIn to Clinic Console


Examples:
|email                      ||Password|
|hospitaladmin1@careiq.local||            |
|                           ||Password123!|
|hospital@careiq.local      ||Password123!|
|testadmin1@careiq.local    ||Password123!|
|hospitaladmin1@careiq.local||Password    |
|hospitaladmin1@careiq.local||Password123!|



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


Scenario Outline: Verify appointment calendar

Given User is logged into CareIQ application 
When User clicks the Appoinments menu 
And User changes Grid View to Roster Table 
And User changes Week view to Month view 
And User scrolls down to Providers section 
And User selected Peds provider 
And User select appointment date "18"
Then User should see the selected appointment date 


Scenario Outline: Register new patient and verify appoinment history

Given User is logged into CareIQ application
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
Then  User clicks Appointment History  


Examples:
|name|  |date      | |bloodgroup| |number|
|Qwerasw||21/02/2024| |B+|        |9090909090|


Scenario Outline: Verify Doctor Leave Block and slot Templates

Given User is logged into CareIQ application
When User clicks the Doctors menu 
And User opens the San Francisco doctor 
And User clicks Leave and Blocks 
And  User should see Upcoming Leave and Out of Office Blocks 
And User clicks Slot Templates 
Then User should see slot Template Section 

Scenario Outline: Verify Audit Compliance and User Roles Permissions
Given User is logged into CareIQ application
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

