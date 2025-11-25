abstract class LibraryItem {
    String title;
    int year;

    LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
    }

    abstract void showInfo();
}

