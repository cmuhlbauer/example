public class Main {

    public static void main(String[] args) {
        if (args.length == 3) {
            // great!
            WildKingdom nature =  new WildKingdom(
                    Integer.parseInt(args[0]),
                    Integer.parseInt(args[1]),
                    Integer.parseInt(args[2])
            );
            nature.timePasses();
            System.out.println(nature);
        } else {
            System.out.println("expects 3 arguments for kingdom");
        }
        System.out.println("program done");
    }
}
