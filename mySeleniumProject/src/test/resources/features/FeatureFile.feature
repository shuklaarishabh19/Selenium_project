@manishTest

Feature: first test

  @qwerty
  Scenario Outline: Validate login success with different cases <var>
    Given user opens an url from config
    And fills username "<userName>" with password "secret_sauce"
    And clicks on login button
    Then login should be done successfully

    Examples:
      | var | userName        |
      | 1   | standard_user   |
#      | 2   | locked_out_user |
#      | 3   | problem_user            |
#      | 4   | performance_glitch_user |
#      | 5   | error_user              |
#      | 6   | visual_user             |


  Scenario Outline: Validate login success with different cases 2 <var>
    Given user opens an url from config
    And fills username "standard_user" with password "secret_sauce"
    And clicks on login button
    Then login should be done successfully

    Examples:
      | var |
      | 1   |
      | 2   |
      | 3   |
      | 4   |
      | 5   |

  @API @qwerty
  Scenario Outline: verify post user api request
    Given user hits post api request to create user
    Then api request should be successfully hits status code as <statusCode>

    Examples:
      | statusCode |
      | 201        |