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

    public void findProblems(ArrayList<String> lines){
        HashMap<String, Boolean> explored = new HashMap<>();
        for (int i = 0; i < lines.size(); i++){
            System.out.println("Problem " + (i+1));
            findProbsForLine(lines.get(i), explored);
        }
    }
    //recursive method
    public boolean findProbsForLine(String line, HashMap<String, Boolean> explored){
        if (line.equals("=")){
            //stop code
        }
        //find a solution
        Stack<Character> stack = new Stack<>(); //use stack to split the digits into numbers
        //if solution exists in explored, skip it and try another one
        //else print solution with proper indentation and
    }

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

}
