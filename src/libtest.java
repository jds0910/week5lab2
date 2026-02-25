public class libtest {
    public static void main(String[] args) {
        Professor prof = new Professor("Prof.Pinto");
        Book book = new Book("Calc2", "Diyorbek");
        libsystem library = new libsystem();
        library.checkout(prof, book);
    }
}