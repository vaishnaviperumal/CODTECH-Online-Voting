package voting;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class VotingSystem {

	static class Voter {
		String name;
		String pin;
		boolean hasVoted;

		Voter(String name, String pin) {
			this.name = name;
			this.pin = pin;
			this.hasVoted = false;
		}
	}

	static class Candidate {
		int id;
		String name;
		int votes;

		Candidate(int id, String name) {
			this.id = id;
			this.name = name;
			this.votes = 0;
		}
	}

	private final Map<String, Voter> voters = new HashMap<>();
	private final Map<Integer, Candidate> candidates = new HashMap<>();

	public VotingSystem() {
		voters.put("V001", new Voter("Aarav", "1234"));
		voters.put("V002", new Voter("Diya", "5678"));
		voters.put("V003", new Voter("Kabir", "9012"));

		candidates.put(1, new Candidate(1, "Alice"));
		candidates.put(2, new Candidate(2, "Bob"));
		candidates.put(3, new Candidate(3, "Charlie"));
	}

	public void showCandidates() {
		System.out.println("\n--- Candidates ---");
		for (Candidate c : candidates.values()) {
			System.out.println(c.id + ". " + c.name);
		}
	}

	public void castVote(Scanner scanner) {
		System.out.print("Enter Voter ID (e.g., V001): ");
		String voterId = scanner.nextLine().trim();

		Voter voter = voters.get(voterId);
		if (voter == null) {
			System.out.println("Error: Voter ID not found.");
			return;
		}

		System.out.print("Enter PIN: ");
		String pin = scanner.nextLine().trim();

		if (!voter.pin.equals(pin)) {
			System.out.println("Error: Incorrect PIN.");
			return;
		}

		if (voter.hasVoted) {
			System.out.println("Sorry " + voter.name + ", you have already cast your vote!");
			return;
		}

		showCandidates();
		System.out.print("Enter candidate number to vote: ");
		String input = scanner.nextLine().trim();

		int choice;
		try {
			choice = Integer.parseInt(input);
		} catch (NumberFormatException e) {
			System.out.println("Please enter a valid number.");
			return;
		}

		Candidate selected = candidates.get(choice);
		if (selected == null) {
			System.out.println("Invalid candidate choice.");
			return;
		}

		selected.votes++;
		voter.hasVoted = true;
		System.out.println("Thank you, " + voter.name + "! Your vote for " + selected.name + " is recorded.");
	}

	public void showResults() {
		System.out.println("\n--- Election Results ---");
		Candidate leader = null;

		for (Candidate c : candidates.values()) {
			System.out.println(c.name + ": " + c.votes + " votes");
			if (leader == null || c.votes > leader.votes) {
				leader = c;
			}
		}

		if (leader != null) {
			System.out.println("\nCurrent Leader: " + leader.name + " (" + leader.votes + " votes)");
		}
	}

	public static void main(String[] args) {
		VotingSystem system = new VotingSystem();
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("\n=== OnlineVoting ===");
			System.out.println("1. Cast Vote");
			System.out.println("2. Show Results");
			System.out.println("3. Exit");
			System.out.print("Choose an option: ");

			String option = scanner.nextLine().trim();

			if (option.equals("1")) {
				system.castVote(scanner);
			} else if (option.equals("2")) {
				system.showResults();
			} else if (option.equals("3")) {
				System.out.println("Exiting...");
				break;
			} else {
				System.out.println("Invalid option. Try 1, 2, or 3.");
			}
		}

		scanner.close();
	}
}
