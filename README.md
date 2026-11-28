# מערכת לניהול הודעות – מטלה 1, Java מונחה עצמים

מגישים: עומר בן עמי, עומר באבא, רון ויצמן

התוכנית מנהלת אוסף של הודעות מכמה סוגים: הודעות לוח, דוא"ל ו-WhatsApp. היא מדגימה עקרונות של תכנות מונחה עצמים: ירושה, מחלקה אבסטרקטית, ממשק, פולימורפיזם, enum וחריגות (Exceptions) מותאמות אישית.

## מבנה המחלקות

```
Message (abstract)
├── BoardMessage
├── EmailMessage    implements IDigital
└── WhatsAppMessage implements IDigital
```

| קובץ | תיאור |
|------|--------|
| `Message` | מחלקת בסיס אבסטרקטית. השדות שלה: שולח, תוכן, תאריך שליחה וסימון ספאם. יש בה את `find` (חיפוש מילים בתוכן), את `isLong` (תוכן ארוך מ-300 תווים) ואת המתודה האבסטרקטית `generatePreview`. |
| `BoardMessage` | הודעת לוח עם עדיפות (`PriorityType`). המתודה `markAsUrgent` מסמנת אותה כדחופה. |
| `EmailMessage` | הודעת דוא"ל עם נושא ורשימת קבצים מצורפים. אפשר להוסיף ולהסיר קבצים מצורפים. |
| `WhatsAppMessage` | הודעת WhatsApp שסוג התוכן שלה הוא `text`, `image`, `gif` או `sticker`. |
| `IDigital` | ממשק להודעות דיגיטליות. המתודה `printCommunicationMethod` מחזירה את שיטת השליחה. |
| `File` | קובץ מצורף עם שם וסוג. המחלקה מממשת `equals` ו-`hashCode`. |
| `PriorityType` | enum של עדיפויות: `REGULAR` או `URGENT`. |
| `AttachmentException` | נזרקת כשמנסים להסיר קובץ מצורף שלא קיים בהודעה. |
| `InvalidWhatsAppTypeException` | נזרקת כשסוג הודעת WhatsApp לא חוקי. |

כל ה-setters בודקים את הקלט וזורקים `IllegalArgumentException` על ערכים לא תקינים, למשל שולח ריק או תוכן ריק.

## התפריט הראשי (`Main`)

בהפעלה המערכת יוצרת שתי הודעות לדוגמה מכל סוג ומציגה את התפריט הזה:

1. הוספת הודעה חדשה (לוח, דוא"ל או WhatsApp)
2. מחיקת הודעה לפי אינדקס
3. הדפסת כל ההודעות
4. ספירת ההודעות שמכילות לפחות אחת מהמילים שהוזנו
5. הדפסת ההודעות הדיגיטליות בלבד (אלה שמממשות `IDigital`), כולל שיטת השליחה
6. הדפסת תצוגה מקדימה (preview) של כל ההודעות
0. יציאה

## הרצה

**ב-Eclipse:** בוחרים File ← Import ← Existing Projects into Workspace, ואז בוחרים את התיקייה `HM1tar1`. אחר כך מריצים את `Main.java`.

**משורת הפקודה:**

```bash
cd HM1tar1
javac -d bin src/*.java
java -cp bin Main
```
