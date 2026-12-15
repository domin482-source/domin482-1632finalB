import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    /*
    RULES:
        Every expression equals 2000
        No non-zero number starts with zero
        Any number that is meant to be zero will be a single zero, not multiple
        Only use +,-,* operators
        All problems follow usual precedence and associativity rules

        program is ended by a line containing only an =

    PSEUDOCODE:
        init:
        read in file, split into array of lines of type String

        algorithm:
        create valid configuration (follows above rules)
            if not already tried,
                return configuration
            continue
    NOTES:
    This alg may share some ideas with search algorithms, probably
    using an array of explored strings.

    Try using a stack like how we did for the pre/in/post fix lab
     */

    final char[] operators = new char[]{'+','-','*'};

    static void findProblems(String line, int problemNum){
        System.out.println("Problem " + problemNum);
        ArrayList<String> answersList = new ArrayList<>();
        doFindProblems(line);
    }
    static void doFindProblems(String line){
        tryAllCombos(findSplit(line, new ArrayList<>(), 0), 0);
    }
    static ArrayList<Integer> findSplit(String line, ArrayList<Integer> split, int pos){
        if (!(line.charAt(pos) == '=')){
            for (int end = pos + 1; end < line.length(); end++){

                //catch leading 0's and =
                if(end > pos + 1 && line.charAt(pos) == '0'){break;}
                if(end > pos + 1 && line.charAt(pos) == '='){break;}

                if (!split.contains(Integer.parseInt(line.substring(pos, end)))){
                    split.add(Integer.parseInt(line.substring(pos, end)));
                }

                findSplit(line, split, end);
            }
        } return split;
    }
    static void tryAllCombos(ArrayList<Integer> split, int index){
        int opsNum = split.size() - 1;

    }


    static void main() throws FileNotFoundException {

        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter file name: ");
        String fileName = sc.nextLine();
    /*temp. disabled for testing
        ReadFile readFile = new ReadFile(fileName);
        ArrayList<String> lines = readFile.getLines();
        for(int i = 0; i < lines.size(); i++){
            System.out.println(lines.get(i));
        }
    */
        ArrayList<String> lines = new ArrayList<>();
        lines.add("2100100=");
        lines.add("77=");
        lines.add("=");

        for (int i = 0; i < lines.size(); i++){
            if (!lines.get(i).equals("=")){
                findProblems(lines.get(i), (i+1));

            }
        }

        sc.close();
    }
}
