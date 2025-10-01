public class AssignmentFour {
    public static void main(String[] args) {
        int[] myArray = {10,3,295,38,20,3,4,267,2445,10,5566,87,93,17,10,2,87,267,3176,3,82};
        
        for (int i = 0; i < myArray.length; i++) { // outer loop goes through each element in the array one at a time (setting the current num for the inner loop to use)
            int occurrences = 1;

            for (int index = i + 1; index < myArray.length; index++) { // inner loop checks for duplicates of the number that the outer loop is on
                if (myArray[index] == myArray[i]) { // if a duplicate is found-
                    occurrences++; // -add one to the count for additional occurrences
                }
            }

            if (occurrences > 1) { // just for sake of printing only the count for duplicates
                System.out.println("There are " + (occurrences) + " occurrences of " + myArray[i]);
            }
        }
    }
}

//I learned more on how to implement nested loops to work together to compare elements in an array, in this case
//to count duplicates.