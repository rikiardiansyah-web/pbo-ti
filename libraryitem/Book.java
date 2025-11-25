class Book extends LibraryItem implements Borrowable {
    private String author;
    private boolean isBorrowed = false;

    Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
    }

    @Override
    void showInfo() {
        System.out.println("=== Buku ===");
        System.out.println("Judul : " + title);
        System.out.println("Tahun : " + year);
        System.out.println("Author: " + author);
    }

    @Override
    public void borrow() {
        if(!isBorrowed){
            isBorrowed = true;
            System.out.println("Buku \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku \"" + title + "\" sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if(isBorrowed){
            isBorrowed = false;
            System.out.println("Buku \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Buku \"" + title + "\" belum dipinjam.");
        }
    }
}
