

public class ClassList {
    public ClassListNode root;

    public ClassList() {
        root = null;
    }

    public ClassList(String input) {
        root = ClassListUtility.createFromStr(input);
    }

    @Override
    public String toString() {
        return ClassListUtility.toString(this);
    }

    //implement these
    //attempt 1 this probably is gonnna go up in flames

    public ClassListNode findPerson(String fullName) {
        //should be a normal bst traverse
        ClassListNode trav = root;
        ClassListNode search = new ClassListNode(new Person(fullName));

        //iterate through tree
        while (trav != null){
            int compare = trav.data.compareTo(search.data);
            //found a match
            if (compare == 0){
                return trav;
            }
            //trav is larger, go left
            else if (compare > 0){
                trav = trav.left;
            }
            else {
                trav = trav.right;
            }
        }
        return null;
    }

    //bottom up insertion for this one 
    public void addPerson(String fullName) {
        //invalid insertion
        if (findPerson(fullName) != null){
            return;
        }

        ClassListNode toInsert = new ClassListNode(new Person(fullName)); //red by default
        
        //2 pointer thing because the parent is relevant to the cases
        ClassListNode trav = root;
        ClassListNode parent = null;
        
        //traverse and look for insertion spot
        while (trav != null){
            parent = trav;
            int compare = trav.data.compareTo(toInsert.data);
            //trav is larger, go left
            if (compare > 0){
                trav = trav.left;
            }
            else if (compare < 0) {
                trav = trav.right;
            }
            else {
                return; //invalid insertion that somehow wasnt caught already
            }
        }

        //found the spot to insert
        //case 0 : new root
        if (parent == null){
            root = toInsert;
            root.isRed = false; //just to make sure root is always black ig
            return;
        }
        //less than so left child
        else if (toInsert.data.compareTo(parent.data) < 0){
            parent.left = toInsert;
        }
        else {
            parent.right = toInsert;
        }
        //parent is the root and is red

        
        //now to fix the properties of the RB tree so it actually works
        fixProperties(toInsert, parent);

    }

    //i feel like a lot of helper functions are gonna spawn from here
    private void fixProperties(ClassListNode current, ClassListNode parent){
        //do nothing if valid, hopefully handles trivial case 
        //this might be causing some issues
         if (ClassListUtility.validRBTree(this)){
           //System.out.println("valid tree so escaping");
           return;
       }

        //case 0: root and reached the top so all good
        if (current == root){
            current.isRed = false;
           // System.out.println("reached root");
            return;
        }

        //get grandparent
        ClassListNode grandparent = getParent(root, parent, null);
        //if grandparent is null, parent is root, do nothing since parent has to be black
        if (grandparent == null) {
            parent.isRed = false;
            return;
        }

        ClassListNode uncle = null;
        if (grandparent.left != null){ //because we deref grandparent.left so problems if it is null
            uncle = (grandparent.left.data.compareTo(parent.data) == 0) ? grandparent.right : grandparent.left; //uncle is whatever child of gp parent isnt
        }
        //count uncle as a black node if its null:
        boolean uncIsRed = (uncle != null && uncle.isRed);

        //check for case 1: parent and uncle are red (this continues recursively)
        if (uncIsRed){
           // System.out.println("case 1 running");
            //case1(current);
            parent.isRed = false;
            uncle.isRed = false;
            grandparent.isRed = true;
            fixProperties(grandparent, getParent(root, grandparent, null));
        }

        //check for case 2 & 3: parent is red and uncle is black
        else if (parent.isRed){
            //now decide if its case 2 or 3 or mirrors
            //extra null checks for safety
            Boolean isParentLeftChild = false;
            Boolean isCurrentLeftChild = false;
            if (grandparent.left != null){
                isParentLeftChild = grandparent.left.data.compareTo(parent.data) == 0;
            } 
            if (parent.left != null){
                isCurrentLeftChild = parent.left.data.compareTo(parent.data) == 0;
            }
           // System.out.println("case 2 running");

            //left-left - 3a
            if (isParentLeftChild && isCurrentLeftChild){
                //rotate parent and grandparent 
                rightRotate(grandparent);
                parent.isRed = false;
                grandparent.isRed = true;
               // System.out.println("case 2a running");
            }
            //right-right - 3b
            else if (!isParentLeftChild && !isCurrentLeftChild){
                leftRotate(grandparent);
                parent.isRed = false;
                grandparent.isRed = true;
               // System.out.println("case 2b running");
            }
            //left-right - 2a
            else if (isParentLeftChild && !isCurrentLeftChild){
                //can reduce to case 3 recursively but i fear recurstion in this long ass function
                leftRotate(parent);
                rightRotate(grandparent);
                current.isRed = false;
                grandparent.isRed = true;
               // System.out.println("case 2c running");

            }
            //right left -  2b
            else if (!isParentLeftChild && isCurrentLeftChild){
                rightRotate(parent);
                leftRotate(grandparent);
                current.isRed = false;
                grandparent.isRed = true;
               // System.out.println("case 2d running");

            }
        }
        //fixProperties(current, parent);
    }

    public void case1(ClassListNode node) {
        if (node == root) {
            node.isRed = false;
            return;
        }
        ClassListNode parent = getParent(root, node, null);
        ClassListNode grandparent = (parent != null) ? getParent(root, parent, null) : null;
        if (grandparent == null) return;
        ClassListNode uncle = (grandparent.left != null && grandparent.left.data.compareTo(parent.data) == 0) ? grandparent.right : grandparent.left;
        if (uncle != null && uncle.isRed) {
            parent.isRed = false;
            uncle.isRed = false;
            grandparent.isRed = true;
            case1(grandparent);
        } else {
            if (parent.right == node && grandparent.left == parent) {
                leftRotate(parent);
                node = parent;
                parent = getParent(root, node, null);
            } else if (parent.left == node && grandparent.right == parent) {
                rightRotate(parent);
                node = parent;
                parent = getParent(root, node, null);
            }
            parent.isRed = false;
            grandparent.isRed = true;
            if (parent.left == node) rightRotate(grandparent);
            else leftRotate(grandparent);
        }
    }

    //rotations ( i think this is the problem)
    private void rightRotate(ClassListNode x){
        if (x == null || x.left == null) {
            return;
        }
        
        ClassListNode y = x.left;
        x.left = y.right;
        y.right = x;
    
        // Update the parent's child reference
        ClassListNode parent = getParent(root, x, null);
        if (parent == null) {
            root = y;
        } else if (parent.left == x) {
            parent.left = y;
        } else {
            parent.right = y;
        }
    }

    private void leftRotate(ClassListNode x){
        if (x == null || x.right == null) {
            return;
        }
        
        ClassListNode y = x.right;
        x.right = y.left;
        y.left = x;
        
        ClassListNode parent = getParent(root, x, null);
        
        if (parent == null) {
            root = y;
        } else if (parent.left == x) {
            parent.left = y;
        } else {
            parent.right = y;
        }
    }

    private ClassListNode getParent(ClassListNode current, ClassListNode toFind, ClassListNode parent){
        if (root == null || toFind == root || current == null){
            return null;
        }

        int compare = current.data.compareTo(toFind.data);

        if (compare == 0){
            return parent;
        } else if (compare < 0){
            return getParent(current.right, toFind, current);
        } else {
            return getParent(current.left, toFind, current);
        }
    }

    //i find it hard to believe that this is the hard part :(
    //top down deletion 
    public void removePerson(String fullName) {
        ClassListNode toDelete = findPerson(fullName);
        //handle invalid input
        if (toDelete == null) return;
        //idk maybe extra case more marks
        if(toDelete.left  == null && toDelete.right == null && getParent(root, toDelete, null) == null){
            root = null;
            return;
        }
        recDelete(toDelete);
        fixDeletion(root);
    }

    private void recDelete(ClassListNode node) {
        if (node.left != null && node.right != null) {
            //2 children case
            ClassListNode predecessor = findPredecessor(node);
            node.data = predecessor.data;
            node = predecessor; //delete the predecessor now
        }
        //now at most one child of node
        ClassListNode child = (node.left != null) ? node.left : node.right;
        if (child != null) {
            replaceNode(node, child);
            if (!node.isRed) {
                if (child.isRed) {
                    child.isRed = false;
                } else {
                    fixDeletion(child);
                }
            }
        } else if (!node.isRed) {
            fixDeletion(node);
            replaceNode(node, null);
        } else {
            replaceNode(node, null);
        }
    }

    private ClassListNode findPredecessor(ClassListNode current){
        if (current.left != null){
            return findPredecessor(current.left);
        }
        return current;
    }

    private void replaceNode(ClassListNode oldNode, ClassListNode newNode) {
        ClassListNode parent = getParent(root, oldNode, null);
        if (parent == null) {
            root = newNode;
        } else if (parent.left == oldNode) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }

        if (newNode != null) {
            newNode.isRed = oldNode.isRed;
        }
    }

    private void fixDeletion(ClassListNode node) {
        while (node != root && !node.isRed) {
            ClassListNode parent = getParent(root, node, null);
            if (parent == null) break; //root
            boolean isLeftChild = (parent.left.data.compareTo(node.data) == 0);
            ClassListNode sibling = isLeftChild ? parent.right : parent.left;
            if (sibling == null) break;
            if (sibling.isRed) {
                sibling.isRed = false;
                parent.isRed = true;
                if (isLeftChild) leftRotate(parent);
                else rightRotate(parent);
                sibling = isLeftChild ? parent.right : parent.left;
            }
            if ((sibling.left == null || !sibling.left.isRed) && (sibling.right == null || !sibling.right.isRed)) {
                sibling.isRed = true;
                node = parent;
            } else {
                if (isLeftChild && (sibling.right == null || !sibling.right.isRed)) {
                    if (sibling.left != null) sibling.left.isRed = false;
                    sibling.isRed = true;
                    rightRotate(sibling);
                    sibling = parent.right;
                } else if (!isLeftChild && (sibling.left == null || !sibling.left.isRed)) {
                    if (sibling.right != null) sibling.right.isRed = false;
                    sibling.isRed = true;
                    leftRotate(sibling);
                    sibling = parent.left;
                }
                sibling.isRed = parent.isRed;
                parent.isRed = false;
                if (isLeftChild) {
                    if (sibling.right != null) sibling.right.isRed = false;
                    leftRotate(parent);
                } else {
                    if (sibling.left != null) sibling.left.isRed = false;
                    rightRotate(parent);
                }
                node = root;
            }
        }
        node.isRed = false;
    }
}