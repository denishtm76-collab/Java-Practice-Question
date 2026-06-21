package Question13;

class EBook implements Searchable {
    private final String title;
    private final String fileFormat; // e.g., EPUB, PDF

    public EBook(String title, String fileFormat) {
        this.title = title;
        this.fileFormat = fileFormat;
    }

    @Override
    public void search(String keyword) {
        // Digital search logic simulation
        System.out.println("Digital Indexer: Scanning text strings inside '" + title + "' (" + fileFormat + ")...");
        System.out.println("-> Success: Found occurrences of \"" + keyword + "\" on virtual pages 14 and 82.\n");
    }
}