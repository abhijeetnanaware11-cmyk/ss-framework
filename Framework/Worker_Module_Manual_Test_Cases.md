# Worker Module - Manual Test Cases

## Document Information
- **Module**: Worker Management
- **Application**: SkillSignal
- **Version**: 1.0
- **Last Updated**: March 2026
- **Prepared By**: QA Team

---

## Table of Contents
1. [Add Worker Functionality](#1-add-worker-functionality)
2. [View Workers](#2-view-workers)
3. [Edit Worker](#3-edit-worker)
4. [Deactivate/Reactivate Workers](#4-deactivatereactivate-workers)
5. [Archived Workers](#5-archived-workers)
6. [Certifications Management](#6-certifications-management)
7. [Download Attendance](#7-download-attendance)
8. [Arcoro Sync Integration](#8-arcoro-sync-integration)
9. [Search and Filter](#9-search-and-filter)
10. [Validation and Error Handling](#10-validation-and-error-handling)
11. [Pagination and Sorting](#11-pagination-and-sorting)
12. [Bulk Operations](#12-bulk-operations)

---

## 1. ADD WORKER FUNCTIONALITY

### TC_WM_001: Add New Worker with Valid Data
**Priority**: High  
**Test Type**: Functional  
**Module**: Worker Management - Add Worker

**Preconditions**:
- User is logged into SkillSignal application
- User has permission to add workers
- User is on the Workers page

**Test Steps**:
1. Click on "Add Worker" button
2. Enter valid First Name (e.g., "John")
3. Enter valid Last Name (e.g., "Doe")
4. Enter valid Email (e.g., "john.doe@example.com")
5. Enter valid Phone Number (e.g., "+1-555-0123")
6. Select Employment Type from dropdown (e.g., "Full-Time")
7. Select Department from dropdown (e.g., "Engineering")
8. Enter Employee ID (if applicable)
9. Select Join Date
10. Fill in any other mandatory fields
11. Click "Save" or "Submit" button

**Expected Results**:
- Worker should be added successfully
- Success message should be displayed: "Worker added successfully"
- New worker should appear in the workers list
- All entered data should be saved correctly
- User should be redirected to workers list or worker details page

**Test Data**:
```
First Name: John
Last Name: Doe
Email: john.doe@example.com
Phone: +1-555-0123
Employment Type: Full-Time
Department: Engineering
Employee ID: EMP001
```

**Postconditions**:
- New worker record exists in database
- Worker appears in active workers list

---

### TC_WM_002: Add Worker with Missing Mandatory Fields
**Priority**: High  
**Test Type**: Negative Testing  
**Module**: Worker Management - Add Worker

**Preconditions**:
- User is logged into SkillSignal application
- User is on the Add Worker page

**Test Steps**:
1. Click on "Add Worker" button
2. Leave First Name field empty
3. Enter Last Name: "Smith"
4. Enter Email: "smith@example.com"
5. Leave other mandatory fields empty
6. Click "Save" button

**Expected Results**:
- Validation errors should be displayed for all empty mandatory fields
- Error messages should clearly indicate which fields are required
- Examples of error messages:
  - "First Name is required"
  - "Department is required"
  - "Employment Type is required"
- Worker should NOT be saved to database
- User should remain on the Add Worker page
- Form data should be retained (not cleared)

**Test Data**:
```
First Name: [Empty]
Last Name: Smith
Email: smith@example.com
```

---

### TC_WM_003: Add Worker with Invalid Email Format
**Priority**: High  
**Test Type**: Negative Testing  
**Module**: Worker Management - Add Worker

**Preconditions**:
- User is on the Add Worker page

**Test Steps**:
1. Click on "Add Worker" button
2. Enter valid First Name: "Jane"
3. Enter valid Last Name: "Smith"
4. Enter invalid email format: "invalidemail.com"
5. Fill other mandatory fields with valid data
6. Click "Save" button

**Expected Results**:
- Validation error should be displayed for Email field
- Error message should indicate: "Please enter a valid email address"
- Worker should NOT be saved
- Cursor should focus on email field
- Example of valid format should be shown (optional)

**Test Data - Invalid Email Formats**:
```
- "test" (no @ symbol)
- "test@" (incomplete)
- "@example.com" (missing username)
- "test@.com" (missing domain)
- "test..user@example.com" (consecutive dots)
- "test user@example.com" (space in email)
```

---

### TC_WM_004: Add Worker with Duplicate Email
**Priority**: Medium  
**Test Type**: Negative Testing  
**Module**: Worker Management - Add Worker

**Preconditions**:
- At least one worker exists with email "existing@example.com"
- User is on Add Worker page

**Test Steps**:
1. Click on "Add Worker" button
2. Enter First Name: "Michael"
3. Enter Last Name: "Johnson"
4. Enter email that already exists: "existing@example.com"
5. Fill other mandatory fields
6. Click "Save" button

**Expected Results**:
- Error message should be displayed
- Message should indicate: "Email already exists" or "This email is already registered"
- Worker should NOT be saved
- User should be prompted to use a different email
- Existing worker data should remain unchanged

---

