Feature: Book Management

  Scenario: the user creates a book and gets it in the list
    Given the user creates the book "Les Misérables" by "Victor Hugo"
    When the user get all books
    Then the list should contains the following books
      | id | title | author | reserved |
      | 1  | Les Misérables | Victor Hugo | false |

  Scenario: the user reserves a book
    Given the user creates the book "1984" by "George Orwell"
    When the user reserves the book "1984"
    And the user get all books
    Then the list should contains the following books
      | id | title | author | reserved |
      | 1 | 1984 | George Orwell | true |
