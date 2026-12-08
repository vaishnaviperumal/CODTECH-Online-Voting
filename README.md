# CODTECH-Online-Voting
A beginner-friendly console-based Online Voting System built in Java with voter authentication, duplicate-vote prevention, and live result tallying.
# OnlineVoting (VoteEase)

## Intern Details
- **Intern ID:** CIS797
- **Name:** Vaishnavi P
- **Duration:** 4 weeks
- **Project Name:** OnlineVoting (VoteEase)

## Project Overview
A simple, beginner-friendly console-based **Online Voting System** built in Java. It demonstrates core object-oriented programming, `HashMap` lookups, input validation, and basic election logic.

## Features
- **Voter Authentication:** Verifies Voter ID and PIN before allowing access to the ballot.
- **One-Vote-Per-Voter Rule:** Tracks `hasVoted` status so a voter cannot vote more than once.
- **Interactive Ballot:** Displays candidates and records votes through console input.
- **Live Results Tally:** Counts votes for each candidate and displays the current leader.

## How It Works
1. **Cast Vote:** A registered voter enters their Voter ID and PIN, chooses a candidate, and submits their vote.
2. **Validation:** Blocks invalid Voter IDs, incorrect PINs, and duplicate voting attempts.
3. **Show Results:** Prints each candidate's vote total and declares the leading candidate.

## Sample Test Data
| Voter ID | Name | PIN |
| :--- | :--- | :--- |
| `V001` | Aarav | `1234` |
| `V002` | Diya | `5678` |
| `V003` | Kabir | `9012` |

## How to Run in Eclipse
1. Open the **OnlineVoting** project in Eclipse.
2. Open `src/voting/VotingSystem.java`.
3. Run it as a **Java Application** and follow the prompts in the Console.
  
