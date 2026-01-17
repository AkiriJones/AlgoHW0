import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int smallest = 10001;
    public static int smaller = 10001;
    public static void main(String[] args) {
        try {
            java.nio.file.Path path = java.nio.file.Path.of(args[0]);
            java.util.stream.Stream<String> input = java.nio.file.Files.lines(path);
            java.util.Scanner scanner = new Scanner(path);
            int count = Math.toIntExact(input.count());
//            System.out.println(count);
            Integer[] inputs = new Integer[count];
            count = 0;
            while(scanner.hasNext()){
                String line = scanner.nextLine();
//                System.out.println(line);
                inputs[count] = Integer.parseInt(line);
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

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}