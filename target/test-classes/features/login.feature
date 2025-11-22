Feature: Login Feature

@smoke
Scenario Outline: invalid login
  Given user is on login page
  When user logs in with username "<user>" and password "<pwd>"
  Then login should fail

Examples:
  | user    | pwd     |
  | invalid | abc     |
  | user2   | wrong   |