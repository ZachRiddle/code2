public class Examine {
    
    public static void print2darray(int[][] my) {
        String v = "";
        for(int[] a:my) {
            for(int x=0; x<a.length; x++) {
                if(x==0) v = v + "[";
                if(x!=a.length-1) v = v + a[x] + " ";
                if(x==a.length-1) v = v + a[x] + "]";
            }
        System.out.println(v);
        /* basically, this makes a string for each array in a 2darray, 
        which has the contents of that array, and then it prints that string out.
        the a variable is the current array, and x is the int in the array */
        v = "";
        }
    }
    public static int[][] setRow(int[][] array, int row, int val) {
        int[] a = array[row];
        for(int v=0; v<a.length; v++) {
            a[v] = val;
        /* so each number in the choosen array in the 2d grid is updated too the chosen value */
        }
        return array;
    }
    public static int[][] setColumn(int[][] array, int column, int val) {
    for(int v=0; v<array.length; v++) {
        array[v][column] = val;
    }
    /* v is the current array in the grid, and then column is the choosen column.
    each array in the grid has the number at column updated to the choosen value. */
        return array;
    }
    public static int[][] diagonal(int[][] array, boolean direction, int val) {
        if(direction == true) {
        /*left to right*/
            for(int v=0; v<array.length; v++) {
                array[v][v] = val;
            }
        /* since it changes array[v][v], the column and row changes each time.
        so it's going more down and further by 1 each time, because v++ */
        }
        if(direction == false) {
        /*right to left*/
            int size = array[0].length-1;
            for(int v=0; v<=size; v++) {
                array[v][size-v] = val;
            }
        /* so size is a value thats 1 less than the length of the rows because
        index starts at 0 in java, so v counts up until it is v<=size instead of v<size
        then it subtracts the current value of how far down we are from size, so it starts
        at the rightmost column and moves to the leftmost column. */
        }
        return array;
    }


    public static void main (String[] args) {
        int[][] aa = {
        {0, 0, 0, 0, 0}, 
        {0, 0, 0, 0, 0}, 
        {0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0} };
        /* i made all the int's on the base on 0 so i can reset it and see what's changed on it more easily.
        it works no matter what the numbers here are. */


        /* test for right to left */
        diagonal(aa, false, 2);
        print2darray(aa);
        diagonal(aa, false, 0);
        System.out.println("\n");
        /* test for left to right */
        diagonal(aa, true, 2);
        print2darray(aa);
        diagonal(aa, true, 0);
        System.out.println("\n");
       /* test for rows and columns */
        setRow(aa, 1, 2);
        setColumn(aa, 0, 1);
        print2darray(aa);
    }
}