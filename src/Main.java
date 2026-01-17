//SmallestTwo.java
// Finds the smallest two unique integers, assuming integers are between 1 and 10000.
public class Main {
    public static int smallest = 10001;
    public static int smaller = 10001;
    public static void main(String[] args) {
        try {
            java.nio.file.Path path = java.nio.file.Path.of(args[0]); // Get file
            java.util.stream.Stream<String> input = java.nio.file.Files.lines(path); // Get all lines
            java.util.Scanner scanner = new java.util.Scanner(path);
            int count = Math.toIntExact(input.count());
            Integer[] inputs = new Integer[count]; //Create Integer array of num_of_lines size
            count = 0;
            while(scanner.hasNext()){
                String line = scanner.nextLine();
                inputs[count] = Integer.parseInt(line); // Get each input
                count++;
            }
            int x;
            for(int i = 0; i < inputs.length;i++){
                x = inputs[i];
                if (x < smallest){
                    smallest = x;
                }
            }
            for(int i = 0; i < inputs.length;i++){
                x = inputs[i];
                if ( (smallest < x) && (x < smaller) ){
                    smaller = x;
                }
            }
            System.out.println(smallest );
            System.out.println(smaller);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }
}