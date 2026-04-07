# Manual Test Cases for Login Functionality

## Test Case 1: Successful Login with Valid Credentials
**Test Case ID:** TC_LOGIN_001  
**Priority:** High  
**Test Type:** Positive

**Preconditions:**
- User account exists in the system
- User has valid username and password

**Test Steps:**
1. Navigate to the login page
2. Enter valid username in the username field
3. Enter valid password in the password field
4. Click on the "Login" button

**Expected Result:**
- User is successfully logged in
- User is redirected to the dashboard/home page
- Welcome message or user profile is displayed

---

## Test Case 2: Login with Invalid Username
**Test Case ID:** TC_LOGIN_002  
**Priority:** High  
**Test Type:** Negative

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Enter invalid/non-existent username
3. Enter valid password
4. Click on the "Login" button

**Expected Result:**
- Login fails
- Error message displayed: "Invalid username or password"
- User remains on the login page

---

## Test Case 3: Login with Invalid Password
**Test Case ID:** TC_LOGIN_003  
**Priority:** High  
**Test Type:** Negative

**Preconditions:**
- User account exists in the system

**Test Steps:**
1. Navigate to the login page
2. Enter valid username
3. Enter incorrect password
4. Click on the "Login" button

**Expected Result:**
- Login fails
- Error message displayed: "Invalid username or password"
- User remains on the login page

---

## Test Case 4: Login with Empty Username
**Test Case ID:** TC_LOGIN_004  
**Priority:** Medium  
**Test Type:** Negative

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Leave username field empty
3. Enter valid password
4. Click on the "Login" button

**Expected Result:**
- Login fails
- Validation error displayed: "Username is required"
- Login button may be disabled or form validation prevents submission

---

## Test Case 5: Login with Empty Password
**Test Case ID:** TC_LOGIN_005  
**Priority:** Medium  
**Test Type:** Negative

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Enter valid username
3. Leave password field empty
4. Click on the "Login" button

**Expected Result:**
- Login fails
- Validation error displayed: "Password is required"
- Login button may be disabled or form validation prevents submission

---

## Test Case 6: Login with Both Fields Empty
**Test Case ID:** TC_LOGIN_006  
**Priority:** Medium  
**Test Type:** Negative

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Leave both username and password fields empty
3. Click on the "Login" button

**Expected Result:**
- Login fails
- Validation errors displayed for both fields
- User remains on the login page

---

## Test Case 7: Password Masking Verification
**Test Case ID:** TC_LOGIN_007  
**Priority:** Medium  
**Test Type:** Functional

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Enter password in the password field
3. Observe the password field

**Expected Result:**
- Password characters are masked (displayed as dots or asterisks)
- Actual password text is not visible

---

## Test Case 8: Show/Hide Password Toggle
**Test Case ID:** TC_LOGIN_008  
**Priority:** Low  
**Test Type:** Functional

**Preconditions:**
- Login page has show/hide password feature

**Test Steps:**
1. Navigate to the login page
2. Enter password in the password field
3. Click on the "Show Password" icon/button
4. Click on the "Hide Password" icon/button

**Expected Result:**
- Password becomes visible when "Show" is clicked
- Password becomes masked when "Hide" is clicked

---

## Test Case 9: Case Sensitivity of Username
**Test Case ID:** TC_LOGIN_009  
**Priority:** Medium  
**Test Type:** Functional

**Preconditions:**
- User account exists with specific case username

**Test Steps:**
1. Navigate to the login page
2. Enter username with different case (e.g., "USER" instead of "user")
3. Enter valid password
4. Click on the "Login" button

**Expected Result:**
- Behavior depends on system requirements:
  - If case-insensitive: Login successful
  - If case-sensitive: Login fails with error message

---

## Test Case 10: Case Sensitivity of Password
**Test Case ID:** TC_LOGIN_010  
**Priority:** High  
**Test Type:** Functional

**Preconditions:**
- User account exists

**Test Steps:**
1. Navigate to the login page
2. Enter valid username
3. Enter password with incorrect case
4. Click on the "Login" button

**Expected Result:**
- Login fails
- Error message displayed: "Invalid username or password"

---

## Test Case 11: SQL Injection in Username Field
**Test Case ID:** TC_LOGIN_011  
**Priority:** High  
**Test Type:** Security

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Enter SQL injection string in username field (e.g., "admin' OR '1'='1")
3. Enter any password
4. Click on the "Login" button

**Expected Result:**
- Login fails
- System handles input securely without SQL injection
- Appropriate error message displayed

---

## Test Case 12: XSS Attack in Login Fields
**Test Case ID:** TC_LOGIN_012  
**Priority:** High  
**Test Type:** Security

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Enter XSS script in username field (e.g., "<script>alert('XSS')</script>")
3. Enter any password
4. Click on the "Login" button

**Expected Result:**
- Script is not executed
- Input is sanitized or escaped
- Login fails with appropriate error message

---

## Test Case 13: Remember Me Functionality
**Test Case ID:** TC_LOGIN_013  
**Priority:** Medium  
**Test Type:** Functional

**Preconditions:**
- Login page has "Remember Me" checkbox

**Test Steps:**
1. Navigate to the login page
2. Enter valid credentials
3. Check the "Remember Me" checkbox
4. Click on the "Login" button
5. Close the browser
6. Reopen browser and navigate to the application

**Expected Result:**
- User remains logged in after browser restart
- Session persists based on "Remember Me" duration

---

## Test Case 14: Forgot Password Link
**Test Case ID:** TC_LOGIN_014  
**Priority:** Medium  
**Test Type:** Functional

**Preconditions:**
- Login page has "Forgot Password" link

**Test Steps:**
1. Navigate to the login page
2. Click on "Forgot Password" link

**Expected Result:**
- User is redirected to password recovery page
- Password reset process is initiated

---

## Test Case 15: Login with Special Characters in Password
**Test Case ID:** TC_LOGIN_015  
**Priority:** Medium  
**Test Type:** Positive

**Preconditions:**
- User account with special characters in password exists

**Test Steps:**
1. Navigate to the login page
2. Enter valid username
3. Enter password containing special characters (!@#$%^&*)
4. Click on the "Login" button

**Expected Result:**
- Login is successful
- Special characters are handled correctly

---

## Test Case 16: Maximum Login Attempts
**Test Case ID:** TC_LOGIN_016  
**Priority:** High  
**Test Type:** Security

**Preconditions:**
- System has maximum login attempt limit

**Test Steps:**
1. Navigate to the login page
2. Enter valid username and invalid password
3. Repeat step 2 until maximum attempts reached
4. Try to login again

**Expected Result:**
- After maximum attempts, account is locked or CAPTCHA is displayed
- Appropriate message shown: "Account locked" or "Too many attempts"

---

## Test Case 17: Session Timeout After Login
**Test Case ID:** TC_LOGIN_017  
**Priority:** Medium  
**Test Type:** Functional

**Preconditions:**
- User is logged in

**Test Steps:**
1. Login with valid credentials
2. Remain idle for the session timeout period
3. Try to perform any action

**Expected Result:**
- Session expires after timeout period
- User is redirected to login page
- Message displayed: "Session expired, please login again"

---

## Test Case 18: Login Button Disabled State
**Test Case ID:** TC_LOGIN_018  
**Priority:** Low  
**Test Type:** UI

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Observe the login button without entering credentials
3. Enter only username
4. Enter both username and password

**Expected Result:**
- Login button is disabled when fields are empty (if applicable)
- Login button becomes enabled when required fields are filled

---

## Test Case 19: Tab Navigation Between Fields
**Test Case ID:** TC_LOGIN_019  
**Priority:** Low  
**Test Type:** Usability

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Click on username field
3. Press Tab key
4. Press Tab key again

**Expected Result:**
- Tab moves focus from username to password field
- Tab moves focus from password to login button or next element
- Tab order is logical and user-friendly

---

## Test Case 20: Enter Key to Submit Login
**Test Case ID:** TC_LOGIN_020  
**Priority:** Medium  
**Test Type:** Usability

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Enter valid username
3. Enter valid password
4. Press Enter key

**Expected Result:**
- Login form is submitted
- User is logged in successfully
- Same behavior as clicking the login button

---

## Test Case 21: Login Page Responsiveness
**Test Case ID:** TC_LOGIN_021  
**Priority:** Medium  
**Test Type:** UI

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Open login page on desktop browser
2. Resize browser window to tablet size
3. Resize browser window to mobile size

**Expected Result:**
- Login page adapts to different screen sizes
- All elements remain accessible and functional
- Layout is user-friendly on all devices

---

## Test Case 22: Browser Back Button After Login
**Test Case ID:** TC_LOGIN_022  
**Priority:** Medium  
**Test Type:** Functional

**Preconditions:**
- User is logged in

**Test Steps:**
1. Login with valid credentials
2. Navigate to dashboard/home page
3. Click browser back button

**Expected Result:**
- User should not be redirected back to login page
- Or if redirected, should be automatically forwarded to dashboard
- Session remains active

---

## Test Case 23: Multiple Spaces in Username/Password
**Test Case ID:** TC_LOGIN_023  
**Priority:** Low  
**Test Type:** Negative

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Enter username with leading/trailing spaces
3. Enter password with leading/trailing spaces
4. Click on the "Login" button

**Expected Result:**
- System trims spaces or handles them appropriately
- Login succeeds if credentials are valid after trimming
- Or appropriate error message if spaces are not allowed

---

## Test Case 24: Copy-Paste in Password Field
**Test Case ID:** TC_LOGIN_024  
**Priority:** Low  
**Test Type:** Functional

**Preconditions:**
- Login page is accessible

**Test Steps:**
1. Navigate to the login page
2. Copy password from external source
3. Paste password into password field
4. Enter valid username
5. Click on the "Login" button

**Expected Result:**
- Password can be pasted (or blocked based on security policy)
- If allowed, login succeeds with valid credentials
- If blocked, appropriate message or behavior is shown

---

## Test Case 25: Logout and Re-login
**Test Case ID:** TC_LOGIN_025  
**Priority:** Medium  
**Test Type:** Functional

**Preconditions:**
- User is logged in

**Test Steps:**
1. Login with valid credentials
2. Click on logout button
3. Verify redirection to login page
4. Login again with same credentials

**Expected Result:**
- User is successfully logged out
- User is redirected to login page
- User can login again successfully
- Previous session is terminated

---

**Test Environment:**
- Browser: Chrome, Firefox, Safari, Edge
- OS: Windows, macOS, Linux
- Device: Desktop, Tablet, Mobile

**Notes:**
- All test cases should be executed in different browsers for cross-browser compatibility
- Security test cases should be prioritized and executed regularly
- Update test cases based on application-specific requirements
