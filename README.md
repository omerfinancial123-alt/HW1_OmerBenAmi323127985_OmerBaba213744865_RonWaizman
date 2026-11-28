# Message Management System – HW1, Object-Oriented Java

Authors: Omer Ben Ami, Omer Baba, Ron Waizman

A console program that manages a collection of messages of several kinds: board messages, emails and WhatsApp messages. It demonstrates core object-oriented concepts: inheritance, an abstract class, an interface, polymorphism, an enum and custom exceptions.

## Class structure

```
Message (abstract)
├── BoardMessage
├── EmailMessage    implements IDigital
└── WhatsAppMessage implements IDigital
```

| File | Description |
|------|-------------|
| `Message` | Abstract base class. Fields: sender, content, send date and a spam flag. Provides `find` (searches the content for words), `isLong` (content longer than 300 characters) and the abstract method `generatePreview`. |
| `BoardMessage` | A board message with a priority (`PriorityType`). `markAsUrgent` marks it as urgent. |
| `EmailMessage` | An email with a subject and a list of attachments. Attachments can be added and removed. |
| `WhatsAppMessage` | A WhatsApp message whose type is `text`, `image`, `gif` or `sticker`. |
| `IDigital` | Interface for digital messages. `printCommunicationMethod` returns how the message was sent. |
| `File` | An attachment with a name and a type. Implements `equals` and `hashCode`. |
| `PriorityType` | Priority enum: `REGULAR` or `URGENT`. |
| `AttachmentException` | Thrown when removing an attachment that is not in the email. |
| `InvalidWhatsAppTypeException` | Thrown when a WhatsApp message type is invalid. |

All setters validate their input and throw `IllegalArgumentException` on invalid values, such as an empty sender or empty content.

## Main menu (`Main`)

On startup the program creates two sample messages of each type and shows this menu:

1. Add a new message (board, email or WhatsApp)
2. Delete a message by index
3. Print all messages
4. Count the messages that contain at least one of the entered words
5. Print digital messages only (those implementing `IDigital`), including how they were sent
6. Print a preview of every message
0. Exit

## Running

**In Eclipse:** choose File → Import → Existing Projects into Workspace, select the `HM1tar1` folder, then run `Main.java`.

**From the command line:**

```bash
cd HM1tar1
javac -d bin src/*.java
java -cp bin Main
```
