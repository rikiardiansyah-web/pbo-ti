class DigitalMedia extends LibraryItem implements Borrowable {
    private double fileSize;
    private String format;
    private boolean isBorrowed = false;

    DigitalMedia(String title, int year, double fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    void showInfo() {
        System.out.println("=== Digital Media ===");
        System.out.println("Judul     : " + title);
        System.out.println("Tahun     : " + year);
        System.out.println("Ukuran    : " + fileSize + " MB");
        System.out.println("Format    : " + format);
    }

    @Override
    public void borrow() {
        if(!isBorrowed){
            isBorrowed = true;
            System.out.println("Digital media \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Digital media \"" + title + "\" sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if(isBorrowed){
            isBorrowed = false;
            System.out.println("Digital media \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Digital media \"" + title + "\" belum dipinjam.");
        }
    }
}
