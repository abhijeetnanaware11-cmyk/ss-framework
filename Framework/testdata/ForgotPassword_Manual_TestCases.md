# Forgot Password - Manual Test Cases

---

## TC_FORGOTPWD_001: Verify Forgot Password with Valid Registered Email

**Test Case ID:** TC_FORGOTPWD_001  
**Priority:** High  
**Test Type:** Positive  

**Preconditions:**
- User has a registered account with email: testuser@example.com
- User is on the Forgot Password page
- Email service is configured and working

**Test Steps:**
1. Navigate to the Forgot Password page
2. Enter valid registered email: testuser@example.com
3. Click on "Submit" or "Send Reset Link" button
4. Check the registered email inbox

**Expected Result:**
- Success message displayed: "Password reset link has been sent to your email"
- Password reset email received within 2-3 minutes
- Email contains a valid reset link
- User is redirected to confirmation page

---

## TC_FORGOTPWD_002: Verify Forgot Password with Valid Username

**Test Case ID:** TC_FORGOTPWD_002  
**Priority:** High  
**Test Type:** Positive  

**Preconditions:**
- User has a registered account with username: testuser123
- User is on the Forgot Password page
- System supports username-based password reset

**Test Steps:**
1. Navigate to the Forgot Password page
2. Enter valid registered username: testuser123
3. Click on "Submit" button
4. Check the associated email inbox

**Expected Result:**
- Success message displayed
- Password reset email sent to the registered email address
- Email contains valid reset link
- Username is not exposed in the success message for security

---

## TC_FORGOTPWD_003: Verify Password Reset Link Functionality

**Test Case ID:** TC_FORGOTPWD_003  
**Priority:** High  
**Test Type:** Functional  

**Preconditions:**
- User has requested password reset
- Password reset email has been received
- Reset link is valid and not expired

**Test Steps:**
1. Open the password reset email
2. Click on the password reset link
3. Verify the reset password page opens
4. Enter new password: NewPass@123
5. Confirm new password: NewPass@123
6. Click "Reset Password" button

**Expected Result:**
- Reset password page opens successfully
- Password fields are displayed with proper validation
- Password is successfully updated
- Success message displayed: "Password has been reset successfully"
- User is redirected to login page
- User can login with new password

---

## TC_FORGOTPWD_004: Verify Forgot Password with Unregistered Email

**Test Case ID:** TC_FORGOTPWD_004  
**Priority:** High  
**Test Type:** Negative  

**Preconditions:**
- User is on the Forgot Password page
- Email unregistered@example.com does not exist in the system

**Test Steps:**
1. Navigate to the Forgot Password page
2. Enter unregistered email: unregistered@example.com
3. Click on "Submit" button

**Expected Result:**
- Generic success message displayed (for security reasons): "If the email exists, a reset link has been sent"
- No email is actually sent
- No indication given that email doesn't exist (prevents user enumeration)
- User cannot determine if email is registered or not

---

## TC_FORGOTPWD_005: Verify Forgot Password with Empty Email Field

**Test Case ID:** TC_FORGOTPWD_005  
**Priority:** High  
**Test Type:** Negative  

**Preconditions:**
- User is on the Forgot Password page

**Test Steps:**
1. Navigate to the Forgot Password page
2. Leave the email/username field empty
3. Click on "Submit" button

**Expected Result:**
- Error message displayed: "Email/Username is required"
- Submit button remains enabled or shows validation error
- No email is sent
- User remains on the Forgot Password page
- Field is highlighted in red or shows error state

---

## TC_FORGOTPWD_006: Verify Forgot Password with Invalid Email Format

**Test Case ID:** TC_FORGOTPWD_006  
**Priority:** Medium  
**Test Type:** Negative  

**Preconditions:**
- User is on the Forgot Password page

**Test Steps:**
1. Navigate to the Forgot Password page
2. Enter invalid email format: invalidemail@
3. Click on "Submit" button

**Expected Result:**
- Error message displayed: "Please enter a valid email address"
- Form validation prevents submission
- No email is sent
- Email field shows error state
- User remains on the Forgot Password page

---

## TC_FORGOTPWD_007: Verify Password Reset Link Expiration

**Test Case ID:** TC_FORGOTPWD_007  
**Priority:** High  
**Test Type:** Security  

**Preconditions:**
- User has requested password reset
- Password reset email has been received
- Reset link expiration time is 15 minutes (or as per system configuration)

**Test Steps:**
1. Request password reset for valid email
2. Receive the password reset email
3. Wait for the link to expire (15+ minutes)
4. Click on the expired reset link

**Expected Result:**
- Error message displayed: "This password reset link has expired"
- User is not able to reset password
- Option provided to request a new reset link
- User is redirected to Forgot Password page or shown "Request New Link" button

---

## TC_FORGOTPWD_008: Verify Password Reset Token Cannot Be Reused

**Test Case ID:** TC_FORGOTPWD_008  
**Priority:** High  
**Test Type:** Security  

**Preconditions:**
- User has successfully reset password using a reset link
- The same reset link is still available

**Test Steps:**
1. Request password reset and receive email
2. Click reset link and successfully reset password
3. Try to use the same reset link again

**Expected Result:**
- Error message displayed: "This reset link has already been used"
- User cannot reset password again with same link
- User is redirected to Forgot Password page
- Option to request new reset link is provided

---

## TC_FORGOTPWD_009: Verify Multiple Password Reset Requests

**Test Case ID:** TC_FORGOTPWD_009  
**Priority:** Medium  
**Test Type:** Functional  

**Preconditions:**
- User has a registered account
- User is on the Forgot Password page

**Test Steps:**
1. Request password reset for email: testuser@example.com
2. Immediately request password reset again for the same email
3. Check email inbox for reset emails

**Expected Result:**
- Both reset requests are processed
- Latest reset link invalidates the previous one
- Only the most recent reset link works
- Previous reset link shows error: "This link is no longer valid"
- User receives multiple emails (or system may limit to prevent spam)

---

## TC_FORGOTPWD_010: Verify Password Reset with Invalid Token

**Test Case ID:** TC_FORGOTPWD_010  
**Priority:** High  
**Test Type:** Security  

**Preconditions:**
- User has access to a password reset URL structure

**Test Steps:**
1. Manually create or modify a reset URL with invalid token
2. Example: https://example.com/reset-password?token=invalidtoken123
3. Try to access the URL

**Expected Result:**
- Error message displayed: "Invalid or expired reset link"
- User cannot access the reset password form
- User is redirected to Forgot Password page
- No password reset is possible with invalid token

---

## TC_FORGOTPWD_011: Verify Rate Limiting on Forgot Password Requests

**Test Case ID:** TC_FORGOTPWD_011  
**Priority:** High  
**Test Type:** Security  

**Preconditions:**
- User is on the Forgot Password page
- Rate limiting is configured (e.g., max 3 requests per 15 minutes)

**Test Steps:**
1. Submit forgot password request for testuser@example.com
2. Immediately submit another request
3. Submit a third request
4. Attempt to submit a fourth request within the time limit

**Expected Result:**
- First 3 requests are processed successfully
- Fourth request is blocked
- Error message displayed: "Too many requests. Please try again later"
- User must wait for the rate limit period to expire
- System prevents brute force attacks

---

## TC_FORGOTPWD_012: Verify Password Reset Email Content

**Test Case ID:** TC_FORGOTPWD_012  
**Priority:** Medium  
**Test Type:** Functional  

**Preconditions:**
- User has requested password reset
- Email has been received

**Test Steps:**
1. Request password reset for valid email
2. Open the received email
3. Verify email content

**Expected Result:**
- Email subject is clear: "Password Reset Request" or similar
- Email contains user's name or username (if applicable)
- Reset link is clearly visible and clickable
- Email mentions link expiration time
- Email includes security note: "If you didn't request this, ignore this email"
- Email is properly formatted (HTML/text)
- Sender email is from official domain

---

## TC_FORGOTPWD_013: Verify New Password Meets Complexity Requirements

**Test Case ID:** TC_FORGOTPWD_013  
**Priority:** High  
**Test Type:** Functional  

**Preconditions:**
- User has clicked on valid reset link
- User is on the Reset Password page
- Password policy: min 8 chars, 1 uppercase, 1 lowercase, 1 number, 1 special char

**Test Steps:**
1. Click on valid password reset link
2. Enter weak password: password
3. Confirm password: password
4. Click "Reset Password" button

**Expected Result:**
- Error message displayed: "Password must contain at least 8 characters, 1 uppercase, 1 lowercase, 1 number, and 1 special character"
- Password is not updated
- User remains on reset password page
- Password requirements are clearly displayed

---

## TC_FORGOTPWD_014: Verify Password and Confirm Password Mismatch

**Test Case ID:** TC_FORGOTPWD_014  
**Priority:** High  
**Test Type:** Negative  

**Preconditions:**
- User has clicked on valid reset link
- User is on the Reset Password page

**Test Steps:**
1. Click on valid password reset link
2. Enter new password: NewPass@123
3. Enter confirm password: NewPass@456
4. Click "Reset Password" button

**Expected Result:**
- Error message displayed: "Passwords do not match"
- Password is not updated
- User remains on reset password page
- Both password fields may be cleared or highlighted
- User can re-enter matching passwords

---

## TC_FORGOTPWD_015: Verify Password Masking in Reset Password Form

**Test Case ID:** TC_FORGOTPWD_015  
**Priority:** Medium  
**Test Type:** UI  

**Preconditions:**
- User has clicked on valid reset link
- User is on the Reset Password page

**Test Steps:**
1. Click on valid password reset link
2. Enter password in "New Password" field
3. Enter password in "Confirm Password" field
4. Observe the password fields

**Expected Result:**
- Password characters are masked (shown as dots or asterisks)
- Password is not visible in plain text
- Eye icon or "Show/Hide" toggle is available (optional)
- Clicking show/hide toggle reveals/hides password
- Both password fields have masking functionality

---

## TC_FORGOTPWD_016: Verify SQL Injection in Email Field

**Test Case ID:** TC_FORGOTPWD_016  
**Priority:** High  
**Test Type:** Security  

**Preconditions:**
- User is on the Forgot Password page

**Test Steps:**
1. Navigate to the Forgot Password page
2. Enter SQL injection string: admin'--
3. Click "Submit" button
4. Verify system behavior

**Expected Result:**
- Input is sanitized and treated as plain text
- No SQL error messages are displayed
- Generic success message shown (if applicable)
- No database breach occurs
- System logs the attempt (optional)
- No sensitive information is exposed

---

## TC_FORGOTPWD_017: Verify XSS Attack in Email Field

**Test Case ID:** TC_FORGOTPWD_017  
**Priority:** High  
**Test Type:** Security  

**Preconditions:**
- User is on the Forgot Password page

**Test Steps:**
1. Navigate to the Forgot Password page
2. Enter XSS script: <script>alert('XSS')</script>
3. Click "Submit" button
4. Observe system behavior

**Expected Result:**
- Script is not executed
- Input is sanitized and treated as plain text
- No alert popup appears
- Generic success or error message is displayed
- Script tags are escaped or removed
- No XSS vulnerability exists

---

## TC_FORGOTPWD_018: Verify Cancel/Back Button on Forgot Password Page

**Test Case ID:** TC_FORGOTPWD_018  
**Priority:** Low  
**Test Type:** Usability  

**Preconditions:**
- User is on the Forgot Password page

**Test Steps:**
1. Navigate to the Forgot Password page
2. Enter email: testuser@example.com
3. Click "Cancel" or "Back to Login" link/button

**Expected Result:**
- User is redirected to the Login page
- No password reset request is submitted
- Entered data is not saved
- No email is sent
- User can navigate back without issues

---

## TC_FORGOTPWD_019: Verify Forgot Password Link from Login Page

**Test Case ID:** TC_FORGOTPWD_019  
**Priority:** High  
**Test Type:** Functional  

**Preconditions:**
- User is on the Login page

**Test Steps:**
1. Navigate to the Login page
2. Locate "Forgot Password?" link
3. Click on the "Forgot Password?" link

**Expected Result:**
- User is redirected to Forgot Password page
- Forgot Password page loads successfully
- Email/Username field is displayed
- Submit button is visible and enabled
- Page title shows "Forgot Password" or similar

---

## TC_FORGOTPWD_020: Verify Tab Navigation on Forgot Password Form

**Test Case ID:** TC_FORGOTPWD_020  
**Priority:** Low  
**Test Type:** Usability  

**Preconditions:**
- User is on the Forgot Password page

**Test Steps:**
1. Navigate to the Forgot Password page
2. Click on the email/username field
3. Press Tab key
4. Continue pressing Tab to navigate through all elements

**Expected Result:**
- Tab key moves focus to next element in logical order
- Focus order: Email field → Submit button → Cancel/Back link
- Focus indicator is clearly visible
- All interactive elements are accessible via keyboard
- Tab navigation follows logical flow

---

## TC_FORGOTPWD_021: Verify Enter Key Submission on Forgot Password Form

**Test Case ID:** TC_FORGOTPWD_021  
**Priority:** Medium  
**Test Type:** Usability  

**Preconditions:**
- User is on the Forgot Password page

**Test Steps:**
1. Navigate to the Forgot Password page
2. Enter valid email: testuser@example.com
3. Press Enter key (without clicking Submit button)

**Expected Result:**
- Form is submitted automatically
- Same behavior as clicking Submit button
- Success message is displayed
- Password reset email is sent
- User experience is smooth and intuitive

---

## TC_FORGOTPWD_022: Verify Responsive Design of Forgot Password Page

**Test Case ID:** TC_FORGOTPWD_022  
**Priority:** Medium  
**Test Type:** UI  

**Preconditions:**
- User has access to different devices/screen sizes

**Test Steps:**
1. Open Forgot Password page on desktop (1920x1080)
2. Open Forgot Password page on tablet (768x1024)
3. Open Forgot Password page on mobile (375x667)
4. Verify layout and functionality on each device

**Expected Result:**
- Page is fully responsive on all screen sizes
- All elements are visible and accessible
- No horizontal scrolling required
- Buttons and fields are appropriately sized for touch
- Text is readable without zooming
- Layout adjusts gracefully to different viewports

---

## TC_FORGOTPWD_023: Verify Copy-Paste in Password Reset Fields

**Test Case ID:** TC_FORGOTPWD_023  
**Priority:** Low  
**Test Type:** Usability  

**Preconditions:**
- User has clicked on valid reset link
- User is on the Reset Password page

**Test Steps:**
1. Click on valid password reset link
2. Enter password in "New Password" field: SecurePass@123
3. Copy the password (Ctrl+C)
4. Paste in "Confirm Password" field (Ctrl+V)
5. Click "Reset Password" button

**Expected Result:**
- Copy-paste functionality works in password fields
- Password is successfully reset
- Success message is displayed
- User can login with new password
- No security warning about copy-paste (unless policy restricts it)

---

## TC_FORGOTPWD_024: Verify Browser Back Button After Password Reset

**Test Case ID:** TC_FORGOTPWD_024  
**Priority:** Medium  
**Test Type:** Usability  

**Preconditions:**
- User has successfully reset password
- User is on the success/confirmation page

**Test Steps:**
1. Complete password reset successfully
2. View success message
3. Click browser back button

**Expected Result:**
- User cannot access the reset password form again with same token
- Error message displayed: "This link has already been used"
- User is redirected to appropriate page (Login or Forgot Password)
- No security vulnerability exists
- Session is properly managed

---

## TC_FORGOTPWD_025: Verify Password Reset with Special Characters in Email

**Test Case ID:** TC_FORGOTPWD_025  
**Priority:** Medium  
**Test Type:** Positive  

**Preconditions:**
- User has registered account with email containing special characters
- Email: test.user+tag@example.com

**Test Steps:**
1. Navigate to the Forgot Password page
2. Enter email with special characters: test.user+tag@example.com
3. Click "Submit" button
4. Check email inbox

**Expected Result:**
- Email with special characters is accepted
- Success message is displayed
- Password reset email is sent successfully
- Email is delivered to correct address
- Reset link works properly
- System handles special characters in email correctly

---

## Test Environment

**Browsers:** Chrome (latest), Firefox (latest), Safari (latest), Edge (latest)  
**Devices:** Desktop, Tablet, Mobile  
**Operating Systems:** Windows 10/11, macOS, iOS, Android  
**Email Clients:** Gmail, Outlook, Yahoo Mail, Apple Mail  

---

## Notes

- All test cases should be executed in multiple browsers for cross-browser compatibility
- Password reset link expiration time may vary based on system configuration (typically 15-60 minutes)
- Rate limiting thresholds may vary based on security policies
- Email delivery time may vary (typically 1-5 minutes)
- Password complexity requirements should match system password policy
- Security test cases (SQL injection, XSS) should be performed in a test environment only
- Generic success messages are recommended to prevent user enumeration attacks
- All timestamps in emails should reflect user's timezone
- Reset tokens should be cryptographically secure and unique
- System should log all password reset attempts for security auditing

---
