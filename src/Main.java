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

    static final char[] operators = new char[]{'+','-','*'};
    static boolean foundSolution;

    static void findProblems(String line, int problemNum){
        System.out.println("Problem " + problemNum);

        foundSolution = false;

        String digits = line.substring(0, line.length() - 1);
        doFindProblems(digits);

        if (!foundSolution){
            System.out.println("  IMPOSSIBLE");
        }
    }

    static void doFindProblems(String digits){
        findSplit(digits, new ArrayList<>(), 0);
    }

    static void findSplit(String digits, ArrayList<Integer> split, int pos){
        if(pos == digits.length()){
            char[] opSet = new char[split.size()-1];
            tryAllCombos(split, opSet, 0);
            return;
        }

        for (int end = pos + 1; end <= digits.length(); end++){

            //catch leading 0's
            if(end > pos + 1 && digits.charAt(pos) == '0'){break;}

            int number = Integer.parseInt(digits.substring(pos, end));
            split.add(number);

            findSplit(digits, split, end);

            split.remove(split.size()-1);
        }
    }

    static int evaluate(ArrayList<Integer> split, char[] opSet){
        int sum = 0;
        int term = split.get(0);
        char sign = '+';

        for (int i = 0; i < opSet.length; i++){
            char operator = opSet[i];
            int nextNumber = split.get(i+1);

            if (operator == '*') {
                term *= nextNumber;
            } else {
                //op can only be + or - at this point
                sum += (sign == '+') ? term: -term;
                term = nextNumber;
                sign = operator;
            }
        }

        //add or subtract last term
        sum += (sign == '+') ? term: -term;

        return sum;
    }

    static void tryAllCombos(ArrayList<Integer> split, char[] opSet, int index){
        if (index == opSet.length){
            if (evaluate(split, opSet) == 2000){
                StringBuilder expression = new StringBuilder();

                for(int i = 0; i < split.size(); i++){
                    if(i > 0){expression.append(opSet[i-1]);}
                    expression.append(split.get(i).toString());
                }
                System.out.println("  " + expression + "=2000");
                if (!foundSolution){ foundSolution = true;}
            }
            return;
        }

        for(char op: operators){
            opSet[index] = op;
            tryAllCombos(split, opSet, index+1);
        }
    }

    public static void main(String[] args) throws FileNotFoundException {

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
