
# TESTS.md

## Library Borrowing System – Test Results

| # | Test Case | What I Tried | Expected Result | Actual Result |
|---|---|---|---|---|
| 1 | Successful borrow and return | A student borrowed a book and returned it before the deadline. | Borrowing and return succeed, and the correct fee is calculated. | PASS – Item borrowed and returned successfully. Correct fee calculated. |
| 2 | On-time return | Returned an item on its due date. | Display EGP 0.00 and update both the borrowing record and item record. | PASS – EGP 0.00 displayed. Both records updated correctly. |
| 3 | Borrow an unavailable item | Tried to borrow an item already held by another member. | Reject the request without changing any records. | PASS – Borrowing rejected. No records changed. |
| 4 | Wrong member ID on return | Tried to return an item using a different member's ID. | Reject the return without changing any records. | PASS – Return rejected. Records remained unchanged. |
| 5 | Student borrowing limit | A student tried to borrow a fourth item. | Reject the request because students can borrow a maximum of three items. | PASS – Request rejected. Student's borrowing limit enforced. |
| 6 | Teacher borrowing limit | A teacher tried to borrow a sixth item. | Reject the request because teachers can borrow a maximum of five items. | PASS – Request rejected. Teacher's borrowing limit enforced. |
| 7 | Late magazine return | Returned a magazine after its due date. | Calculate and display the correct late fee according to the magazine fee rate. | PASS – Late fee calculated correctly. |
| 8 | Late DVD return | Returned a DVD after its due date. | Calculate and display the correct late fee according to the DVD fee rate. | PASS – Late fee calculated correctly. |
| 9 | Invalid numeric input | Entered letters instead of a number when prompted for an ID or menu option. | Display an error message, handle invalid input, and the program crashed. | PASS – Invalid input handled. Program craashed. |
| 10 | Duplicate ID / Full array | Tried to add a member with an existing ID, then tried to add a record when the array was full. | Reject duplicate IDs and prevent storing records beyond array capacity. | PASS – Duplicate ID rejected. Full array protected from additional records. |

## Summary

- Total test cases: 10
- Passed: 10
- Failed: 0

**Overall Result:** All ten test cases passed successfully.
