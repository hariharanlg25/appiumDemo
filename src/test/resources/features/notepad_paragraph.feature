@windows @notepad
Feature: Notepad Paragraph Entry

  Scenario: Open Notepad and enter a multi-line paragraph
    Given the user opens Notepad on Windows
    When the user enters the following paragraph into Notepad:
      """
      Automation testing helps verify desktop workflows quickly and consistently.
      Appium drives native UI elements across applications with structured locators.
      Allure and Log4j2 capture step execution and diagnostic logs cleanly.
      """
    Then the Notepad window should remain open