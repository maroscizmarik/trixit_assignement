Feature: Post.ch login with SwissID

  # NOTE:
  # In real-world testing, we would need valid SwissID credentials.
  # Since we don't have access to SwissID test accounts, the login flow is
  # partially adapted: we verify navigation to the login modal but skip
  # actual authentication.

  Scenario: Open Post.ch and navigate to login
    Given Open the Post.ch homepage
    When Click on the Login button
    Then Verify SwissID login page is displayed
    And Skip actual login due to environment limitations