import java.util.*;

class Voter {
    String name;
    boolean hasVoted;

    Voter(String name) {
        this.name = name;
        this.hasVoted = false;
    }
}

public class VotingSystem {

    static Map<String, Voter> voters = new HashMap<>();
    static Map<String, Integer> votes = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Candidates
        votes.put("Alice", 0);
        votes.put("Bob", 0);
        votes.put("Charlie", 0);

        while (true) {
            System.out.println("\n===== Voting System =====");
            System.out.println("1. Register Voter");
            System.out.println("2. Cast Vote");
            System.out.println("3. View Results");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter voter name: ");
                    String name = sc.nextLine();

                    if (voters.containsKey(name)) {
                        System.out.println("Voter already registered!");
                    } else {
                        voters.put(name, new Voter(name));
                        System.out.println("Voter registered successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter voter name: ");
                    String voterName = sc.nextLine();

                    if (!voters.containsKey(voterName)) {
                        System.out.println("Voter not registered!");
                        break;
                    }

                    Voter voter = voters.get(voterName);

                    if (voter.hasVoted) {
                        System.out.println("You have already voted!");
                        break;
                    }

                    System.out.println("Candidates:");
                    for (String candidate : votes.keySet()) {
                        System.out.println("- " + candidate);
                    }

                    System.out.print("Enter candidate name: ");
                    String candidateChoice = sc.nextLine();

                    if (!votes.containsKey(candidateChoice)) {
                        System.out.println("Invalid candidate!");
                    } else {
                        votes.put(candidateChoice, votes.get(candidateChoice) + 1);
                        voter.hasVoted = true;
                        System.out.println("Vote cast successfully!");
                    }
                    break;

                case 3:
                    System.out.println("\n===== Results =====");
                    for (Map.Entry<String, Integer> entry : votes.entrySet()) {
                        System.out.println(entry.getKey() + " : " + entry.getValue() + " votes");
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}