import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArrayList<Message> messages = new ArrayList<>();

		// אתחול המערך הדינאמי ב-2 אובייקטים מכל סוג יורש
		try {
			// 1. BoardMessage
			messages.add(new BoardMessage("Admin", "Important update regarding final exams", new Date(), false, PriorityType.URGENT));
			messages.add(new BoardMessage("Student Union", "Party on Thursday at 21:00", false));

			// 2. EmailMessage
			ArrayList<File> files = new ArrayList<>();
			files.add(new File("Project_Guidelines", "pdf"));
			messages.add(new EmailMessage("lecturer@ruppin.ac.il", "Attached the project instructions", new Date(), false, "Project Submission", files));
			messages.add(new EmailMessage("promo@store.com", "Win a free vacation now!", true, "Special Offer"));

			// 3. WhatsAppMessage
			messages.add(new WhatsAppMessage("Dana", "Did you finish section 7?", new Date(), false, "text"));
			messages.add(new WhatsAppMessage("Yossi", "Funny cat animation", new Date(), false, "gif"));
		} catch (Exception e) {
			System.out.println("Initialization error: " + e.getMessage());
		}

		int choice = -1;
		while (choice != 0)
		{
			System.out.println("\n--- Message Management Menu ---");
			System.out.println("1. Add a new message");
			System.out.println("2. Delete a message");
			System.out.println("3. Print all messages");
			System.out.println("4. Count messages containing specific words");
			System.out.println("5. Print digital messages only");
			System.out.println("6. Print previews for all messages");
			System.out.println("0. Exit");
			System.out.print("Enter your choice: ");

			try {
				choice = Integer.parseInt(scanner.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a number.");
				continue;
			}

			switch (choice) {
				case 1:
					addMessage(scanner, messages);
					break;

				case 2:
					deleteMessage(scanner, messages);
					break;

				case 3:
					if (messages.isEmpty()) {
						System.out.println("No messages in the system.");
					} else {
						for (Message m : messages) {
							System.out.println(m);
						}
					}
					break;

				case 4:
					countMessagesWithWords(scanner, messages);
					break;

				case 5:
					for (Message m : messages) {
						if (m instanceof IDigital) {
							System.out.println(m + " | Method: " + ((IDigital) m).printCommunicationMethod());
						}
					}
					break;

				case 6:
					for (Message m : messages) {
						System.out.println(m.generatePreview());
					}
					break;

				case 0:
					System.out.println("Exiting...");
					break;

				default:
					System.out.println("Invalid option. Try again.");
			}
		}

		scanner.close();
	}

	private static void addMessage(Scanner scanner, ArrayList<Message> messages) {
		try {
			System.out.println("Select type: 1-Board, 2-Email, 3-WhatsApp");
			int type = Integer.parseInt(scanner.nextLine());

			System.out.print("Enter sender: ");
			String sender = scanner.nextLine();
			System.out.print("Enter content: ");
			String content = scanner.nextLine();
			System.out.print("Is spam? (true/false): ");
			boolean isSpam = Boolean.parseBoolean(scanner.nextLine());

			if (type == 1) {
				messages.add(new BoardMessage(sender, content, isSpam));
			} else if (type == 2) {
				System.out.print("Enter email subject: ");
				String subject = scanner.nextLine();
				messages.add(new EmailMessage(sender, content, isSpam, subject));
			} else if (type == 3) {
				System.out.print("Enter WhatsApp type (text/image/gif/sticker): ");
				String mType = scanner.nextLine();
				messages.add(new WhatsAppMessage(sender, content, new Date(), isSpam, mType));
			} else {
				System.out.println("Invalid message type.");
				return;
			}
			System.out.println("Message added successfully.");
		} catch (Exception e) {
			System.out.println("Error adding message: " + e.getMessage());
		}
	}

	private static void deleteMessage(Scanner scanner, ArrayList<Message> messages) {
		if (messages.isEmpty()) {
			System.out.println("No messages to delete.");
			return;
		}
		for (int i = 0; i < messages.size(); i++) {
			System.out.println(i + ": " + messages.get(i).generatePreview());
		}
		System.out.print("Enter index to remove: ");
		try {
			int index = Integer.parseInt(scanner.nextLine());
			if (index >= 0 && index < messages.size()) {
				messages.remove(index);
				
				System.out.println("Message deleted.");
			} else {
				System.out.println("Index out of bounds.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Invalid index.");
		}
	}

	private static void countMessagesWithWords(Scanner scanner, ArrayList<Message> messages) {
		System.out.print("Enter words to search (separated by space): ");
		String[] words = scanner.nextLine().toLowerCase().trim().split("\\s+");
		int count = 0;

		for (Message m : messages) {
			String contentLower = m.getContent().toLowerCase();
			for (String w : words) {
				if (!w.isEmpty() && contentLower.contains(w)) {
					count++;
					break; // סופר כל הודעה פעם אחת לכל היותר
				}
			}
		}
		System.out.println("Number of matching messages: " + count);
	}
}