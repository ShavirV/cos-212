
public class Library {

    Book firstBook;

    //insert into BST & return root node
    //assume firstbook is the first book in the library
    //so insert after firstbook according to bst rules
    public Book returnBook(Book firstBook, String isbn, String title, String author) {
        //handle null first book, create a new tree
        if (firstBook == null) {
            return new Book(isbn, title, author);
        }
        //recursively insert
        recInsert(firstBook, new Book(isbn, title, author));
        return firstBook;
    }

    //helper function to recursively insert
    private Book recInsert(Book current, Book toInsert) {
        //return case, found place to insert as leaf
        if (current == null) {
            return toInsert;
        }

        //decide which subtree to go down 
        int compare = toInsert.compareTo(current);
        //compareTo returns negative if this isbn less than other

        //left subtree case
        if (compare < 0) {
            current.lowerISBN = recInsert(current.lowerISBN, toInsert);
        } else if (compare > 0) {
            current.higherISBN = recInsert(current.higherISBN, toInsert);
        }
        //if it reaches here, current == 0 so do nothing, duplicate case
        return current;
    }

    //delete function, delete by copying successor (not sure about this one i forgor)
    public Book borrowBook(Book firstBook, String isbn, String title, String author) {
        return recDelete(firstBook, new Book(isbn, title, author));
    }

    //helper function to delete but im actually not sure if this is needed im just lazy
    private Book recDelete(Book current, Book toDelete) {
        //book not found, do nothing
        if (current == null) {
            return null;
        }

        //same idea as the last function for traversal
        int compare = toDelete.compareTo(current);

        if (compare < 0) {
            current.lowerISBN = recDelete(current.lowerISBN, toDelete);
        } else if (compare > 0) {
            current.higherISBN = recDelete(current.higherISBN, toDelete);
        } //now handle cases for removal
        else {
            //trivial cases
            if (current.higherISBN == null) {
                return current.lowerISBN;
            } else if (current.lowerISBN == null) {
                return current.higherISBN;
            } else {
                //found the book so delete by copying
                //leftmost of right subtree
                Book leftmostRight = findLowestISBN(current.higherISBN);
                current.isbn = leftmostRight.isbn;
                current.title = leftmostRight.title;
                current.author = leftmostRight.author;
                current.higherISBN = recDelete(current.higherISBN, leftmostRight);
            }
        }
        return current;
    }

    //pretty self explanatory
    public Book findLowestISBN(Book firstBook) {
        if (firstBook == null) {
            return null;
        }
        if (firstBook.lowerISBN != null) {
            return findLowestISBN(firstBook.lowerISBN);
        }
        return firstBook;
    }

    public boolean checkAvailability(Book firstBook, String isbn) {
        if (firstBook != null) {

            int compare = firstBook.isbn.compareTo(isbn);

            if (compare > 0) {
                return checkAvailability(firstBook.lowerISBN, isbn);
            } else if (compare < 0) {
                return checkAvailability(firstBook.higherISBN, isbn);
            }
            return true;
        }
        return false;
    }

    //recursive inorder traversal(this stuff is new)
    public String inorderPrint(Book root) {
        if (root == null) {
            return "";
        }
        //go all the way down the left child
        //when end is reached
        //go down the right child (get all vals in ascending order)
        //use a stringbuilder because that makes more sense apparently
        //and i just want to know how a stringbuilder works
        return inorderRec(root, new StringBuilder()).toString();
    }

    //i dont really know whats going on here but we'll see if it works
    private StringBuilder inorderRec(Book current, StringBuilder string) {
        if (current.lowerISBN != null) {
            inorderRec(current.lowerISBN, string);
        }
        string.append("Book{ISBN: " + current.isbn + ", Title: " + current.title + ", Author: " + current.author + "}\n");
        if (current.higherISBN != null) {
            inorderRec(current.higherISBN, string);
        }

        return string;
    }

    public String preorderPrint(Book root) {
        if (root == null) {
            return "";
        }
        return preorderRec(root, new StringBuilder()).toString();
    }

    private StringBuilder preorderRec(Book current, StringBuilder string) {
        if (current != null) {
            string.append("Book{ISBN: " + current.isbn + ", Title: " + current.title + ", Author: " + current.author + "}\n");

            //basically just rearrange inorder print
            if (current.lowerISBN != null) {
                preorderRec(current.lowerISBN, string);
            }
            if (current.higherISBN != null) {
                preorderRec(current.higherISBN, string);
            }
        }
        return string;
    }

    //its the same thing again so i really hope everything before was right
    public String postorderPrint(Book root) {
        if (root == null) {
            return "";
        }
        return postorderRec(root, new StringBuilder()).toString();

    }

    private StringBuilder postorderRec(Book current, StringBuilder string) {
        if (current != null) {
            //basically just rearrange inorder print
            if (current.lowerISBN != null) {
                postorderRec(current.lowerISBN, string);
            }
            if (current.higherISBN != null) {
                postorderRec(current.higherISBN, string);
            }

            string.append("Book{ISBN: " + current.isbn + ", Title: " + current.title + ", Author: " + current.author + "}\n");
        }
        return string;
    }

    public int getShelfHeight(Book firstBook) {
        if (firstBook == null) {
            return 0;
        }
        //rec check longest path
        return recHeight(firstBook);
    }

    private int recHeight(Book current) {
        if (current == null) {
            return 0;
        }
        //rec check left and right path and take max
        int leftH = recHeight(current.lowerISBN);
        int rightH = recHeight(current.higherISBN);

        return Math.max(leftH, rightH) + 1;
    }

    // Do not Change this function as it will negatively affect your marks
    @Override
    public String toString() {
        if (firstBook == null) {
            return "Library is empty.";
        }
        return firstBook.toString();
    }
}
