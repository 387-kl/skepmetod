public class Main {

    public static void ptintSeparator(){
        System.out.println("+++++++++++");
        System.out.println("-------");
    }
    public static void printIssues(int issuesCovnt){
        System.out.println(issuesCovnt);
    }
    public static int sum(){
        return 42;
    }
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        /// teck1
        System.out.println("tesk1");
        int[] issuesByMonths = {4,6,7,9,2,5,12,3,7,10,6,7,1,8,};
        ptintSeparator();
        for (int i = 0; i < issuesByMonths.length; i++) {
            printIssues(issuesByMonths[i]);
            if ((i+1)%3==0) {
                ptintSeparator();
            }
        }
ptintSeparator();
        int total = sum();
        printIssues(total);
        }
    }