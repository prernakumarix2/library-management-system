# Database design

## Entities

- **Book**: one row per catalogue title/ISBN; tracks total and available copies.
- **Member**: one row per registered library member; email is unique.
- **Loan**: one row per issue transaction; references one book and one member.

## Relationships

- Book 1 --- many Loan
- Member 1 --- many Loan

A loan is active while `return_date` is `NULL`. Issuing a book decrements `available_copies`; returning it increments the count. Fine is calculated as overdue days multiplied by the configured daily fine.

## Integrity rules

1. `available_copies` cannot be negative.
2. `available_copies` cannot exceed `total_copies`.
3. A book cannot be deleted while copies are on loan.
4. A member cannot be deleted while they have an active loan.
5. Email and ISBN are unique when provided.
