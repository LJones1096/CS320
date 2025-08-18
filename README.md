# CS320 Portfolio

## Project One
Includes Contact Service files:  
- Contact.java  
- ContactService.java  
- ContactTest.java  
- ContactServiceTest.java  

These files demonstrate unit testing, validation, and test-driven development.

## Project Two
Includes the Summary and Reflection Report, which highlights testing strategies, automation, and quality assurance approaches.

## Reflection
**How can I ensure that my code, program, or software is functional and secure?**  
I make sure my code is functional by writing unit tests that check different scenarios, not just the “happy path.” Testing edge cases like invalid inputs or missing data helped me find bugs early. To keep it secure, I follow good practices like validating inputs and avoiding assumptions about the data. Even simple checks, like making sure IDs are unique or dates aren’t in the past, can prevent bigger issues.  

**How do I interpret user needs and incorporate them into a program?**  
I usually start by looking at the project requirements and turning them into specific rules for my code. For example, in the contact service, the requirements about field lengths and valid IDs guided how I built my validation checks. Thinking about what the user actually needs the program to do (like preventing errors when creating a new contact) makes it easier to design useful features and tests.  

**How do I approach designing software?**  
I approach design by breaking the program down into smaller pieces that each handle one clear job. For instance, I separated the `Contact` class (which just holds the data) from the `ContactService` class (which manages the contacts). That way the code is easier to read, test, and update. I’ve also learned that writing tests early in the design process helps me make sure the program meets requirements before I get too far into coding.  
