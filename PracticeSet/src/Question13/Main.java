package Question13;

public class Main {
    public static void main(String[] args) {
        // Mix different item classes in a collection referencing the interface type
        Searchable[] libraryCatalogue = {
                new EBook("Introduction to Java", "PDF"),
                new PhysicalBook("The Great Gatsby", "Aisle 3, Shelf B"),
                new EBook("Advanced Design Patterns", "EPUB")
        };

        String targetKeyword = "Java";
        System.out.println("=== Initiating Library Global Search for: \"" + targetKeyword + "\" ===\n");

        // The unified tracking loop
        for (Searchable item : libraryCatalogue) {
            // Polymorphism instantly runs the correct class-specific method block
            item.search(targetKeyword);
        }
    }
}
