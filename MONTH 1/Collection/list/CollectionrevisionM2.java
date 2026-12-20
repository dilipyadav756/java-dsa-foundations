//
//import java.util.*;
//
//public class CollectionFrameworkRevision {
//
//    public static void main(String[] args) {
//
//        // MODULE 1: Iterable and Iterator
//        iterableIteratorMethods();
//
//        // MODULE 2: List implementations
//        arrayListMethods();
//        linkedListMethods();
//        vectorMethods();
//        stackMethods();
//
//        // Collections utility class
//        collectionsMethods();
//    }
//
//
//    // =========================================
//    // 1. ITERABLE AND ITERATOR
//    // =========================================
//
//    static void iterableIteratorMethods() {
//
//        System.out.println("\n--- ITERABLE AND ITERATOR ---");
//
//        List<Integer> numbers =
//                new ArrayList<>(Arrays.asList(10, 20, 30));
//
//        // Iterable: Interface that allows an object
//        // to be traversed using an Iterator or for-each loop.
//
//        Iterable<Integer> iterable = numbers;
//
//        // for-each: Traverses all elements one by one.
//        for (Integer n : iterable) {
//            System.out.println(n);
//        }
//
//        // iterator(): Returns an Iterator to traverse a collection.
//        Iterator<Integer> iterator = numbers.iterator();
//
//        while (iterator.hasNext()) {
//
//            // hasNext(): Checks whether another element is available.
//            System.out.println("Has next: " + iterator.hasNext());
//
//            // next(): Returns the next element.
//            int value = iterator.next();
//
//            System.out.println("Value: " + value);
//
//            // remove(): Removes the last element returned by next().
//            if (value == 20) {
//                iterator.remove();
//            }
//        }
//
//        System.out.println("After Iterator removal: " + numbers);
//    }
//
//
//    // =========================================
//    // 2. ARRAYLIST IMPORTANT METHODS
//    // =========================================
//
//    static void arrayListMethods() {
//
//        System.out.println("\n--- ARRAYLIST ---");
//
//        // ArrayList: A resizable array implementation
//        // of the List interface.
//
//        ArrayList<Integer> list = new ArrayList<>();
//
//        // add(element): Adds an element at the end.
//        list.add(10);
//        list.add(20);
//        list.add(30);
//        list.add(20);
//
//        // add(index, element): Inserts an element at a specific index.
//        list.add(1, 15);
//
//        // addAll(collection): Adds all elements of another collection.
//        list.addAll(Arrays.asList(40, 50));
//
//        System.out.println("List: " + list);
//
//        // get(index): Returns the element at the specified index.
//        System.out.println("Get: " + list.get(0));
//
//        // set(index, element): Replaces the element at a given index.
//        list.set(0, 5);
//
//        // contains(element): Checks whether an element exists.
//        System.out.println("Contains 20: " + list.contains(20));
//
//        // containsAll(collection): Checks whether all given elements exist.
//        System.out.println("Contains all: " +
//                list.containsAll(Arrays.asList(20, 30)));
//
//        // indexOf(element): Returns the first occurrence's index.
//        System.out.println("Index: " + list.indexOf(20));
//
//        // lastIndexOf(element): Returns the last occurrence's index.
//        System.out.println("Last index: " + list.lastIndexOf(20));
//
//        // size(): Returns the total number of elements.
//        System.out.println("Size: " + list.size());
//
//        // isEmpty(): Checks whether the list contains no elements.
//        System.out.println("Empty: " + list.isEmpty());
//
//        // remove(index): Removes the element at the specified index.
//        list.remove(0);
//
//        // remove(Object): Removes the first matching element.
//        list.remove(Integer.valueOf(20));
//
//        // removeAll(collection): Removes all matching elements.
//        list.removeAll(Arrays.asList(40, 50));
//
//        // retainAll(collection): Keeps only the specified matching elements.
//        list.retainAll(Arrays.asList(15, 30, 99));
//
//        System.out.println("After removals: " + list);
//
//        // replaceAll(operator): Replaces every element using a given operation.
//        list.replaceAll(n -> n * 2);
//
//        // sort(): Sorts elements in natural order when passed null.
//        list.sort(null);
//
//        System.out.println("After sort: " + list);
//
//        // toArray(): Converts the list into an array.
//        Object[] arr = list.toArray();
//
//        System.out.println("Array: " + Arrays.toString(arr));
//
//        // iterator(): Returns an Iterator to traverse elements.
//        Iterator<Integer> itr = list.iterator();
//
//        while (itr.hasNext()) {
//            System.out.println("Iterator: " + itr.next());
//        }
//
//        // listIterator(): Returns a ListIterator for
//        // forward and backward traversal.
//        ListIterator<Integer> litr = list.listIterator();
//
//        while (litr.hasNext()) {
//            System.out.println("ListIterator: " + litr.next());
//        }
//
//        // clear(): Removes all elements from the list.
//        list.clear();
//
//        System.out.println("After clear: " + list);
//
//        // isEmpty(): Returns true if the list has no elements.
//        System.out.println("Is empty: " + list.isEmpty());
//    }
//
//
//    // =========================================
//    // 3. LINKEDLIST IMPORTANT METHODS
//    // =========================================
//
//    static void linkedListMethods() {
//
//        System.out.println("\n--- LINKEDLIST ---");
//
//        // LinkedList: A doubly linked list implementation
//        // of List and Deque interfaces.
//
//        LinkedList<Integer> list = new LinkedList<>();
//
//        // add(): Adds an element at the end.
//        list.add(20);
//        list.add(30);
//
//        // addFirst(): Adds an element at the beginning.
//        list.addFirst(10);
//
//        // addLast(): Adds an element at the end.
//        list.addLast(40);
//
//        System.out.println("LinkedList: " + list);
//
//        // getFirst(): Returns the first element.
//        System.out.println("First: " + list.getFirst());
//
//        // getLast(): Returns the last element.
//        System.out.println("Last: " + list.getLast());
//
//        // offer(): Adds an element at the end of the queue.
//        list.offer(50);
//
//        // offerFirst(): Adds an element at the beginning.
//        list.offerFirst(5);
//
//        // offerLast(): Adds an element at the end.
//        list.offerLast(60);
//
//        // peek(): Returns the first element without removing it.
//        System.out.println("Peek: " + list.peek());
//
//        // peekFirst(): Returns the first element without removing it.
//        System.out.println("Peek First: " + list.peekFirst());
//
//        // peekLast(): Returns the last element without removing it.
//        System.out.println("Peek Last: " + list.peekLast());
//
//        // poll(): Retrieves and removes the first element.
//        System.out.println("Poll: " + list.poll());
//
//        // pollFirst(): Retrieves and removes the first element.
//        System.out.println("Poll First: " + list.pollFirst());
//
//        // pollLast(): Retrieves and removes the last element.
//        System.out.println("Poll Last: " + list.pollLast());
//
//        // removeFirst(): Removes the first element.
//        list.removeFirst();
//
//        // removeLast(): Removes the last element.
//        list.removeLast();
//
//        // push(): Adds an element at the beginning (stack operation).
//        list.push(100);
//
//        // pop(): Removes and returns the first element.
//        System.out.println("Pop: " + list.pop());
//
//        // descendingIterator(): Returns an Iterator
//        // that traverses elements from last to first.
//        Iterator<Integer> itr = list.descendingIterator();
//
//        while (itr.hasNext()) {
//            System.out.println("Reverse: " + itr.next());
//        }
//
//        System.out.println("Final LinkedList: " + list);
//    }
//
//
//    // =========================================
//    // 4. VECTOR IMPORTANT METHODS
//    // =========================================
//
//    static void vectorMethods() {
//
//        System.out.println("\n--- VECTOR ---");
//
//        // Vector: A synchronized, resizable array
//        // implementation of the List interface.
//
//        Vector<Integer> v = new Vector<>(2);
//
//        // add(): Adds an element at the end.
//        v.add(10);
//        v.add(20);
//
//        // addElement(): Adds an element to the Vector.
//        v.addElement(30);
//
//        // capacity(): Returns the current internal array capacity.
//        System.out.println("Capacity: " + v.capacity());
//
//        // ensureCapacity(): Ensures that the Vector
//        // can hold at least the specified number of elements.
//        v.ensureCapacity(10);
//
//        System.out.println("After ensureCapacity: " + v.capacity());
//
//        // insertElementAt(): Inserts an element at a specified index.
//        v.insertElementAt(15, 1);
//
//        // elementAt(): Returns the element at the specified index.
//        System.out.println("Element: " + v.elementAt(1));
//
//        // firstElement(): Returns the first element.
//        System.out.println("First: " + v.firstElement());
//
//        // lastElement(): Returns the last element.
//        System.out.println("Last: " + v.lastElement());
//
//        // removeElement(): Removes the first matching element.
//        v.removeElement(Integer.valueOf(30));
//
//        // removeElementAt(): Removes the element at a specified index.
//        v.removeElementAt(0);
//
//        // setSize(): Changes the Vector's size.
//        // Increasing the size adds null elements.
//        v.setSize(3);
//
//        System.out.println("After setSize: " + v);
//
//        // trimToSize(): Reduces capacity to match the current size.
//        v.trimToSize();
//
//        System.out.println("After trimToSize: " + v.capacity());
//
//        // elements(): Returns an Enumeration to traverse Vector elements.
//        Enumeration<Integer> e = v.elements();
//
//        while (e.hasMoreElements()) {
//
//            // hasMoreElements(): Checks whether another element exists.
//            // nextElement(): Returns the next element.
//            System.out.println("Element: " + e.nextElement());
//        }
//
//        // removeAllElements(): Removes all elements from the Vector.
//        v.removeAllElements();
//
//        System.out.println("After removal: " + v);
//    }
//
//
//    // =========================================
//    // 5. STACK IMPORTANT METHODS
//    // =========================================
//
//    static void stackMethods() {
//
//        System.out.println("\n--- STACK ---");
//
//        // Stack: A LIFO (Last In, First Out) data structure.
//        // Java Stack extends Vector.
//
//        Stack<Integer> stack = new Stack<>();
//
//        // push(): Inserts an element at the top of the Stack.
//        stack.push(10);
//        stack.push(20);
//        stack.push(30);
//
//        System.out.println("Stack: " + stack);
//
//        // peek(): Returns the top element without removing it.
//        System.out.println("Peek: " + stack.peek());
//
//        // pop(): Removes and returns the top element.
//        System.out.println("Pop: " + stack.pop());
//
//        // empty(): Checks whether the Stack is empty.
//        System.out.println("Empty: " + stack.empty());
//
//        // search(): Returns the 1-based position from the top.
//        // Returns -1 if the element is not found.
//        System.out.println("Search 10: " + stack.search(10));
//
//        System.out.println("Final Stack: " + stack);
//    }
//
//
//    // =========================================
//    // 6. COLLECTIONS UTILITY METHODS
//    // =========================================
//
//    static void collectionsMethods() {
//
//        System.out.println("\n--- COLLECTIONS CLASS ---");
//
//        // Collections: A utility class that provides
//        // static methods for operating on collections.
//
//        ArrayList<Integer> list =
//                new ArrayList<>(Arrays.asList(4, 2, 8, 2));
//
//        // sort(): Sorts elements in ascending natural order.
//        Collections.sort(list);
//
//        System.out.println("Sort: " + list);
//
//        // binarySearch(): Searches for an element in a sorted list.
//        // Returns the index if found.
//        System.out.println("Binary Search: " +
//                Collections.binarySearch(list, 4));
//
//        // reverse(): Reverses the order of elements.
//        Collections.reverse(list);
//
//        System.out.println("Reverse: " + list);
//
//        // max(): Returns the maximum element.
//        System.out.println("Maximum: " + Collections.max(list));
//
//        // min(): Returns the minimum element.
//        System.out.println("Minimum: " + Collections.min(list));
//
//        // frequency(): Counts how many times an element occurs.
//        System.out.println("Frequency of 2: " +
//                Collections.frequency(list, 2));
//
//        // swap(): Exchanges elements at two specified indexes.
//        Collections.swap(list, 0, 1);
//
//        System.out.println("Swap: " + list);
//
//        // replaceAll(): Replaces all occurrences of an old value
//        // with a new value.
//        Collections.replaceAll(list, 2, 99);
//
//        System.out.println("ReplaceAll: " + list);
//
//        // rotate(): Rotates elements by the specified distance.
//        Collections.rotate(list, 1);
//
//        System.out.println("Rotate: " + list);
//
//        // shuffle(): Randomly rearranges the elements.
//        Collections.shuffle(list);
//
//        System.out.println("Shuffle: " + list);
//
//        // fill(): Replaces every element with the specified value.
//        Collections.fill(list, 7);
//
//        System.out.println("Fill: " + list);
//
//        // copy(): Copies elements from source to destination.
//        // Destination must already have enough space.
//        ArrayList<Integer> source =
//                new ArrayList<>(Arrays.asList(10, 20, 30));
//
//        ArrayList<Integer> destination =
//                new ArrayList<>(Arrays.asList(0, 0, 0));
//
//        Collections.copy(destination, source);
//
//        System.out.println("Copy: " + destination);
//
//        // addAll(): Adds all specified elements to a collection.
//        Collections.addAll(list, 100, 200);
//
//        System.out.println("AddAll: " + list);
//
//        // disjoint(): Returns true if two collections
//        // have no common elements.
//        System.out.println("Disjoint: " +
//                Collections.disjoint(
//                        list, Arrays.asList(500, 600)));
//    }
//}
