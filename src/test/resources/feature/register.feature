Feature: Register the user

  Scenario: Complete end-to-end user registration and account deletion flow
    Given user opens the website "http://automationexercise.com"
    Then user is redirected to the home page with title "Automation Exercise"

    When user clicks on the Signup/Login button
    Then "New User Signup!" text is visible on Signin/Login page

    When user enters name "John" and email "john111@example.com"
    And user clicks on the Signup button
    Then "ENTER ACCOUNT INFORMATION" text is visible on signup page

    When user selects title "Mr"
    And user enters account information:
      | Name     | John                |
      | Email    | john111@example.com |
      | Password | Test@123            |
      | Day      | 10                  |
      | Month    | November            |
      | Year     | 1994                |

    And user selects the checkbox Sign up for our newsletter
    And user selects the checkbox Receive special offers from our partners

    And user enters address details:
      | FirstName    | John       |
      | LastName     | Doe        |
      | Company      | XYZ Corp   |
      | Address1     | 123 Street |
      | Address2     | Suite 2    |
      | Country      | India      |
      | State        | Maharashtra|
      | City         | Pune       |
      | Zipcode      | 411001     |
      | Mobile       | 9876543210 |

    When user clicks the Create Account button
    Then "ACCOUNT CREATED!" text is visible after clicking on Create Account button

    When user clicks the Continue button after creating user
    Then Logged in as "John" should be visible

    When user clicks the Delete Account button
    Then "ACCOUNT DELETED!" text is visible
    And user clicks the Continue button after deleting user
