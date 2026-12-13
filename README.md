
# Library Manager

**Name:** Jethro Joash M. Aguanta 
**Section:** G8

## Description
Library Manager is a desktop application built with Java Swing that helps a user keep track of a personal collection of books and magazines. Items are shown in a table, and the user can add, edit, delete, search, and borrow or return them through a simple form and button interface. The project applies object-oriented principles (abstraction, inheritance, encapsulation, polymorphism, and interfaces) and keeps the data handling in a separate `Library` class from the GUI.

## Features
- View all items in a table with title, author, year, genre, and status
- Add a book using a form (text fields for title, author, and year; a drop-down for genre)
- Edit or delete the selected book (deleting asks for confirmation)
- Search by title or author, with a Clear button to show all items again
- Borrow and return items, asking for the borrower's name when borrowing
- Status column shows "Available" or "Borrowed (name)"
- Double-click a row to see the item's full details
- Input validation with error messages: title and author cannot be empty, and the year must be a whole number between 1450 and the current year
- Includes both books and magazines, which can be borrowed and returned

## How to Run
1. Install JDK 17 or newer and IntelliJ IDEA.
2. Clone or download the repository and open the project folder in IntelliJ IDEA.
3. Make sure the project SDK is set to JDK 17 or newer (File > Project Structure).
4. Open `src/com/library/Main.java` and click the green Run button next to `main` (or press Shift+F10).
5. The Library Manager window will open, centered on the screen.
   
# Screenshoot
<img width="1155" height="743" alt="d771537b-4884-4ea8-b12c-cf634ea6bc01" src="https://github.com/user-attachments/assets/b167add6-7815-41a7-bf31-82947a983028" />

# Class Diagram
<img width="1163" height="1110" alt="image" src="https://github.com/user-attachments/assets/4b519b11-26f6-41cb-a0e4-839cb9a1ad40" />

Starting on this library system felt like entering unfamiliar territory since building a Swing user interface was never covered in our lectures. 

Figuring out layouts, panels, tables, and action listeners took a lot of trial and error, and there were plenty of times I got stuck tracing why something wasn't updating or behaving right. 

I spent hours checking my notes and watching tutorial videos just to get a clearer picture of how the UI talks to the rest of the program.

Even with how rough the UI part was, putting the whole project together helped me see how everything fits into an object-oriented design. 

I kept class fields private and used getters and setters in LibraryItem, Book, and Magazine, while Library manages its item list and validates inputs before saving.

Book and Magazine extend LibraryItem so common properties like ID, title, year, and borrow status live in one shared parent class instead of being duplicated.

Handling items through LibraryItem references lets getDetails() and instanceof Book checks adapt to whichever item type is selected or displayed.

LibraryItem as an abstract class and Borrowable as an interface set up the required structure and borrowing actions without exposing internal details.

I still have plenty of room to grow especially with Swing UI design building this project gave me a much stronger practical grasp of how OOP concepts work together.
