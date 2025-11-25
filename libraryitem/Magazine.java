class Magazine extends LibraryItem implements Borrowable {
    private String edition;
    private boolean isBorrowed = false;

    Magazine(String title, int year, String edition) {
        super(title, year);
        this.edition = edition;
    }

    @Override
    void showInfo() {
        System.out.println("=== Majalah ===");
        System.out.println("Judul   : " + title);
        System.out.println("Tahun   : " + year);
        System.out.println("Edisi    : " + edition);
    }

    @Override
    public void borrow() {
        if(!isBorrowed){
            isBorrowed = true;
            System.out.println("Majalah \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Majalah \"" + title + "\" sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if(isBorrowed){
            isBorrowed = false;
            System.out.println("Majalah \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Majalah \"" + title + "\" belum dipinjam.");
        }
    }
}
