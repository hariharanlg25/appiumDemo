@android @dialer

Feature: Google Dialer Call Flow

  Scenario: Open dialer, enter number, dial, wait, and click action button
    Given the user opens the Google Dialer app
    When the user clicks on the dial pad
    And the user taps the digits in sequence:
      | 1      |
      | 9,WXYZ |
      | 5,JKL  |
      | 3,DEF  |
      | 4,GHI  |
      | 3,DEF  |
      | 3,DEF  |
      | 5,JKL  |
      | 5,JKL  |
      | 4,GHI  |
    And the user clicks on dial and waits 3 seconds
    Then the user clicks on the post-dial button