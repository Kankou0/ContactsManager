public class Main {

    public static void main(String[] args) {

        // Création du gestionnaire de contacts
        ContactsManager myContactsManager = new ContactsManager();

        // Contact 1
        Contact contact1 = new Contact();
        contact1.name = "Yao";
        contact1.phoneNumber = "0101050697";
        myContactsManager.addContact(contact1);

        // Contact 2
        Contact contact2 = new Contact();
        contact2.name = "Bintou";
        contact2.phoneNumber = "0507080910";
        myContactsManager.addContact(contact2);

        // Contact 3
        Contact contact3 = new Contact();
        contact3.name = "Charlie";
        contact3.phoneNumber = "0749635220";
        myContactsManager.addContact(contact3);

        // Contact 4
        Contact contact4 = new Contact();
        contact4.name = "David";
        contact4.phoneNumber = "01056389";
        myContactsManager.addContact(contact4);

        // Contact 5
        Contact contact5 = new Contact();
        contact5.name = "Emma";
        contact5.phoneNumber = "0789635241";
        myContactsManager.addContact(contact5);

        // Recherche d’un contact
        Contact result = myContactsManager.searchContact("Charlie");

        // Affichage du numéro
        if (result != null) {
            System.out.println("Numéro de Charlie : " + result.phoneNumber);
        } else {
            System.out.println("Contact introuvable");
        }
    }
}