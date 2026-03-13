package kindergarten;

import java.util.ArrayList;

import javax.crypto.MacSpi;

/**
 * This class represents a Classroom, with:
 * - an SNode instance variable for students in line,
 * - an SNode instance variable for musical chairs, pointing to the last student
 * in the list,
 * - a boolean array for seating availability (eg. can a student sit in a given
 * seat), and
 * - a Student array parallel to seatingAvailability to show students filed into
 * seats
 * --- (more formally, seatingAvailability[i][j] also refers to the same seat in
 * studentsSitting[i][j])
 * 
 * @author Ethan Chou
 * @author Kal Pandit
 * @author Maksims Kurjanovics Kravcenko
 */
public class Classroom {
    private SNode studentsInLine; // when students are in line: references the FIRST student in the LL
    private SNode musicalChairs; // when students are in musical chairs: references the LAST student in the CLL
    private boolean[][] seatingAvailability; // represents the classroom seats that are available to students
    private Student[][] studentsSitting; // when students are sitting in the classroom: contains the students

    /**
     * Constructor for classrooms. Do not edit.
     * 
     * @param l passes in students in line
     * @param m passes in musical chairs
     * @param a passes in availability
     * @param s passes in students sitting
     */
    public Classroom(SNode l, SNode m, boolean[][] a, Student[][] s) {
        studentsInLine = l;
        musicalChairs = m;
        seatingAvailability = a;
        studentsSitting = s;
    }

    /**
     * Default constructor starts an empty classroom. Do not edit.
     */
    public Classroom() {
        this(null, null, null, null);
    }

    /**
     * This method simulates students coming into the classroom and standing in line.
     * 
     * Reads students from input file and inserts these students in alphabetical 
     * order to studentsInLine singly linked list.
     * 
     * Input file has:
     * 1) one line containing an integer representing the number of students in the file, say x
     * 2) x lines containing one student per line. Each line has the following student 
     * information separated by spaces: FirstName LastName Height
     * 
     * @param filename the student information input file
     */
    public void makeClassroom ( String filename ) {
        //WRITE YOUR CODE HERE
        StdIn.setFile(filename);
        int numStudents = StdIn.readInt(); // first number in file == number of students, LL length

        String first = StdIn.readString(); // student's first name
        String last = StdIn.readString();  // student's last name
        int height = StdIn.readInt();      // student's height 

        Student firStudent = new Student(first, last, height);  // creates Student with given info
        SNode studNode = new SNode(firStudent, studentsInLine); // temp SNode with info of the first Student
        studentsInLine = studNode;                              // sets the SNode n as the first student

        for (int i = 1; i < numStudents; i ++){ // going through the file            
            String f = StdIn.readString();  // student's first name
            String l = StdIn.readString();  // student's last name
            int h = StdIn.readInt();        // student's height

            Student newStud = new Student(f, l, h);
            SNode newStNode = new SNode();
            newStNode.setStudent(newStud);
            
            SNode current = studentsInLine;
            SNode prev = null;

            if (current.getStudent().compareNameTo(newStud) > 0){   // put new student before current
                prev = current;
                studentsInLine = newStNode;
                newStNode.setNext(prev);
            }

            else if (current.getStudent().compareNameTo(newStud) < 0){  // put new student after current
                while (current !=null && current.getStudent().compareNameTo(newStud) < 0){
                    prev = current;
                    current = current.getNext();
                }
                prev.setNext(newStNode);
                newStNode.setNext(current);
            }
        }
    }

    /**
     * 
     * This method creates and initializes the seatingAvailability (2D array) of
     * available seats inside the classroom. Imagine that unavailable seats are
     * broken and cannot be used.
     * 
     * Reads seating chart input file with the format:
     * An integer representing the number of rows in the classroom, say r
     * An integer representing the number of columns in the classroom, say c
     * Number of r lines, each containing c true or false values (true denotes an
     * available seat)
     * 
     * This method also creates the studentsSitting array with the same number of
     * rows and columns as the seatingAvailability array
     * 
     * This method does not seat students on the seats.
     * 
     * @param seatingChart the seating chart input file
     */
    public void setupSeats(String seatingChart) {
        StdIn.setFile(seatingChart);

        int row = StdIn.readInt();
        int col = StdIn.readInt();

        seatingAvailability = new boolean[row][col]; // sets seatingAvailability to given size for rows and columns
        studentsSitting = new Student[row][col];     // sets studentSitting to the same size as seatingAvailability

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                seatingAvailability[i][j] = StdIn.readBoolean();
            }
        }
    }

    /**
     * 
     * This method simulates students taking their seats in the classroom.
     * 
     * 1. seats any remaining students from the musicalChairs starting from the
     * front of the list
     * 2. starting from the front of the studentsInLine singly linked list
     * 3. removes one student at a time from the list and inserts them into
     * studentsSitting according to
     * seatingAvailability
     * 
     * studentsInLine will then be empty
     */
    public void seatStudents() {
        int row = seatingAvailability.length;
        int col = seatingAvailability[0].length;

        if (musicalChairs != null){
            for (int i = 0; i < row; i ++){
                for (int j = 0; j < col; j ++){
                    if (musicalChairs != null && seatingAvailability[i][j] == true){
                        if (musicalChairs.getNext() == musicalChairs){ // only one element left
                            studentsSitting[i][j] = musicalChairs.getStudent();
                            musicalChairs = null;
                        }
                        else if(musicalChairs.getNext() != musicalChairs){
                            studentsSitting[i][j] = musicalChairs.getNext().getStudent();
                            musicalChairs.setNext(musicalChairs.getNext().getNext());
                        }
                    }
                    else if (seatingAvailability[i][j] == false){
                        studentsSitting[i][j] = null;
                    }
                }
            }
        }

        if (studentsInLine != null){
            for (int i = 0; i < row; i ++){
                for (int j = 0; j < col; j ++){
                    if (studentsInLine != null && seatingAvailability[i][j] == true && studentsSitting[i][j] == null){
                        studentsSitting[i][j] = studentsInLine.getStudent();
                        studentsInLine = studentsInLine.getNext();
                    }
                    else if (seatingAvailability[i][j] == false){
                        studentsSitting[i][j] = null;
                    }
                }
            }
        }
    }

    /**
     * Traverses studentsSitting row-wise (starting at row 0) removing a seated
     * student and adding that student to the end of the musicalChairs list.
     * 
     * row-wise: starts at index [0][0] traverses the entire first row and then
     * moves
     * into second row.
     */
    public void insertMusicalChairs() {
        int row = studentsSitting.length;
        int col = studentsSitting[0].length;

        for(int i = 0; i < row; i ++){
            for(int j = 0; j < col; j ++){
                // only add to musicalChairs if there's a student and spot in not null
                if(studentsSitting[i][j] != null){ 
                    SNode oldLast = musicalChairs;

                    if (musicalChairs != null ) {
                        musicalChairs = new SNode();
                        musicalChairs.setStudent(studentsSitting[i][j]);
                        musicalChairs.setNext(oldLast.getNext()); // points to front
                        oldLast.setNext(musicalChairs);
                    } 
                    else {
                        // list is empty
                        musicalChairs = new SNode();
                        musicalChairs.setStudent(studentsSitting[i][j]);
                        musicalChairs.setNext(musicalChairs);
                    }
                    studentsSitting[i][j] = null;
                }
                // else do nothing because there's no student
            }
        }
    }

    /**
     * 
     * This method repeatedly removes students from the musicalChairs until there is
     * only one
     * student (the winner).
     * 
     * Choose a student to be elimnated from the musicalChairs using
     * StdRandom.uniform(int b),
     * where b is the number of students in the musicalChairs. 0 is the first
     * student in the
     * list, b-1 is the last.
     * 
     * Removes eliminated student from the list and inserts students back in
     * studentsInLine
     * in ascending height order (shortest to tallest).
     * 
     * The last line of this method calls the seatStudents() method so that students
     * can be seated.
     */
    public void playMusicalChairs() {
        ArrayList<Student> studentsMus = new ArrayList<Student>();
        studentsMus.add(musicalChairs.getNext().getStudent()); // front student

        // copies students from musicalChairs from into the ArrayList
        for(SNode ptr = musicalChairs.getNext().getNext(); ptr != musicalChairs.getNext(); ptr = ptr.getNext()){
            studentsMus.add(ptr.getStudent());
        }

        // eliminates random student until there's only one student left
        for(int b = studentsMus.size(); b > 1; b --){
            int eliminated = StdRandom.uniform(b);              // unifrom [0, b) 

            SNode loser = new SNode();                          // makes a node of the random LOSER
            Student loserStud = studentsMus.get(eliminated);    // set the student that corresponds with the eliminated
            loser.setStudent(loserStud);                        // as the student for the loser
            
            // remove from musicalChairs and ArrayList
            deleteLeavingStudent(loserStud.getFirstName(), loserStud.getLastName());
            studentsMus.remove(eliminated);

            SNode current = studentsInLine;                     // copied from makeClassroom
            SNode prev = null;                                  // copied from makeClassroom

            if (studentsInLine == null){                       // studentsInLine is empty 
                loser.setNext(studentsInLine);
                studentsInLine = loser;
            }
            // new student is shorter
            else if (current.getStudent().getHeight() > loserStud.getHeight() || current.getStudent().getHeight() == loserStud.getHeight()){
                prev = current;
                studentsInLine = loser;
                loser.setNext(prev);
            }
            // new student is taller 
            else if (current.getStudent().getHeight() < loserStud.getHeight()){
                while (current !=null && current.getStudent().getHeight() < loserStud.getHeight()){
                    prev = current;
                    current = current.getNext();
                }
                prev.setNext(loser);
                loser.setNext(current);
            }
        }
        // after the loop, b (size) == 1
        seatStudents();
    }

    /**
     * Insert a student to wherever the students are at (ie. whatever activity is
     * not empty)
     * Note: adds to the end of either linked list or the next available empty seat
     * 
     * @param firstName the first name
     * @param lastName  the last name
     * @param height    the height of the student
     */
    public void addLateStudent(String firstName, String lastName, int height) {
        Student lateStudent = new Student(firstName, lastName, height);
        if (studentsInLine != null){ // insert to studentsInLine, students are in line
            SNode lateStNode = new SNode();
            lateStNode.setStudent(lateStudent);

            SNode ptr = studentsInLine;

            while(ptr.getNext() != null){
                ptr = ptr.getNext();
            }
            ptr.setNext(lateStNode);
        }
        if (musicalChairs != null){ // insert to musicalChairs, students
            SNode oldLast = musicalChairs;
            musicalChairs = new SNode();
            musicalChairs.setStudent(lateStudent);
            musicalChairs.setNext(oldLast.getNext());; // points to front
            oldLast.setNext(musicalChairs);
            return;
        }
        if (studentsSitting != null){ // insert to studentsSitting, if room (check availability) students are seated
            for(int i = 0; i < studentsSitting.length; i ++){
                for(int j = 0; j < studentsSitting[0].length; j ++){
                    if(studentsSitting[i][j] == null && seatingAvailability[i][j] == true){
                        studentsSitting[i][j] = lateStudent;
                        lateStudent = null;
                    }
                }
            }
        } 
    }

    /**
     * A student decides to leave early
     * This method deletes an early-leaving student from wherever the students
     * are at (ie. whatever activity is not empty)
     * 
     * Assume the student's name is unique
     * 
     * @param firstName the student's first name
     * @param lastName  the student's last name
     */
    public void deleteLeavingStudent(String firstName, String lastName) {
        Student leavingStudent = new Student();
        leavingStudent.setFirstName(firstName);
        leavingStudent.setLastName(lastName);

        if (studentsInLine != null){
            SNode current = studentsInLine;
            SNode prev = null;

            while (current != null && current.getStudent().compareNameTo(leavingStudent) != 0){
                prev = current;
                current = current.getNext();
            }
            if (current == studentsInLine){
                // target is the front node
                studentsInLine = studentsInLine.getNext();
            }
            else if (current != null && current.getStudent().compareNameTo(leavingStudent) == 0){
                prev.setNext(current.getNext());
            }
        }
        if (musicalChairs != null){
            SNode current2 = musicalChairs.getNext();
            SNode prev2 = musicalChairs;

            while (/*current2 != null && */current2.getStudent().compareNameTo(leavingStudent) != 0){
                prev2 = current2;
                current2 = current2.getNext();
            }
            //prev2.setNext(current2.getNext());
            /*if (current2 == studentsInLine){
                // target is the front node
                musicalChairs = musicalChairs.getNext();
            }*/
            if (current2 == musicalChairs){
                // target is the LAST node
                prev2.setNext(musicalChairs.getNext());
                musicalChairs = prev2;
            }
            else {
                prev2.setNext(current2.getNext());
            }
        }

        else if (studentsSitting != null){
            for(int i = 0; i < studentsSitting.length; i ++){
                for(int j = 0; j < studentsSitting[0].length; j ++){
                    if(studentsSitting[i][j] != null){
                        if(studentsSitting[i][j].compareNameTo(leavingStudent) == 0){
                            studentsSitting[i][j] = null;
                            j = studentsSitting[0].length;
                            i = studentsSitting.length;
                        }
                    }
                }
            }
        }
    }

    /**
     * Used by driver to display students in line
     * DO NOT edit.
     */
    public void printStudentsInLine() {

        // Print studentsInLine
        StdOut.println("Students in Line:");
        if (studentsInLine == null) {
            StdOut.println("EMPTY");
        }

        for (SNode ptr = studentsInLine; ptr != null; ptr = ptr.getNext()) {
            StdOut.print(ptr.getStudent().print());
            if (ptr.getNext() != null) {
                StdOut.print(" -> ");
            }
        }
        StdOut.println();
        StdOut.println();
    }

    /**
     * Prints the seated students; can use this method to debug.
     * DO NOT edit.
     */
    public void printSeatedStudents() {

        StdOut.println("Sitting Students:");

        if (studentsSitting != null) {

            for (int i = 0; i < studentsSitting.length; i++) {
                for (int j = 0; j < studentsSitting[i].length; j++) {

                    String stringToPrint = "";
                    if (studentsSitting[i][j] == null) {

                        if (seatingAvailability[i][j] == false) {
                            stringToPrint = "X";
                        } else {
                            stringToPrint = "EMPTY";
                        }

                    } else {
                        stringToPrint = studentsSitting[i][j].print();
                    }

                    StdOut.print(stringToPrint);

                    for (int o = 0; o < (10 - stringToPrint.length()); o++) {
                        StdOut.print(" ");
                    }
                }
                StdOut.println();
            }
        } else {
            StdOut.println("EMPTY");
        }
        StdOut.println();
    }

    /**
     * Prints the musical chairs; can use this method to debug.
     * DO NOT edit.
     */
    public void printMusicalChairs() {
        StdOut.println("Students in Musical Chairs:");

        if (musicalChairs == null) {
            StdOut.println("EMPTY");
            StdOut.println();
            return;
        }
        SNode ptr;
        for (ptr = musicalChairs.getNext(); ptr != musicalChairs; ptr = ptr.getNext()) {
            StdOut.print(ptr.getStudent().print() + " -> ");
        }
        if (ptr == musicalChairs) {
            StdOut.print(musicalChairs.getStudent().print() + " - POINTS TO FRONT");
        }
        StdOut.println();
    }

    /**
     * Prints the state of the classroom; can use this method to debug.
     * DO NOT edit.
     */
    public void printClassroom() {
        printStudentsInLine();
        printSeatedStudents();
        printMusicalChairs();
    }

    /**
     * Used to get and set objects.
     * DO NOT edit.
     */

    public SNode getStudentsInLine() {
        return studentsInLine;
    }

    public void setStudentsInLine(SNode l) {
        studentsInLine = l;
    }

    public SNode getMusicalChairs() {
        return musicalChairs;
    }

    public void setMusicalChairs(SNode m) {
        musicalChairs = m;
    }

    public boolean[][] getSeatingAvailability() {
        return seatingAvailability;
    }

    public void setSeatingAvailability(boolean[][] a) {
        seatingAvailability = a;
    }

    public Student[][] getStudentsSitting() {
        return studentsSitting;
    }

    public void setStudentsSitting(Student[][] s) {
        studentsSitting = s;
    }

}
