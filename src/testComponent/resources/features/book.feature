Feature: Book Management

  Scenario: the user creates a book and gets it in the list
    Given the user creates the book "Les Misérables" by "Victor Hugo"
    When the user get all books
    Then the list should contains the following books
      | title          | author      |
      | Les Misérables | Victor Hugo |
