package Question13;

class PhysicalBook implements Searchable {
    private final String title;
    private final String shelfLocation; // e.g., Aisle 4, Shelf C

    public PhysicalBook(String title, String shelfLocation) {
        this.title = title;
        this.shelfLocation = shelfLocation;
    }

    @Override
    public void search(String keyword) {
        // Physical search logic simulation
        System.out.println("Inventory Database: Querying physical catalog for keyword \"" + keyword + "\"...");
        System.out.println("-> Matching Title: '" + title + "'");
        System.out.println("-> Location: Please find this item at [ " + shelfLocation + " ].\n");
    }
}
