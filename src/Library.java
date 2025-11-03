import java.util.ArrayList;
import java.util.List;

public class Library {
    List<Book> catalog = new ArrayList<>();

    //Добавление книги в каталог
    public void addBook(String title, String author, int copies) {


        //Если книга есть в списке, добавляем количество копий
        for (Book book : catalog) {
            if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)) {
                book.setAvailableCopies(book.getAvailableCopies()+copies);
                return;
            }
        }
        catalog.add(new Book(title, author, copies));
    }


    public void takeBook(String title) {
        //Поиск книги в каталоге
        for (Book b : catalog) {
            if (b.getTitle().equalsIgnoreCase(title.trim())) {
                if (b.getAvailableCopies() == 0) {
                    throw new NoAvailableCopiesException(title);
                }
                b.setAvailableCopies(b.getAvailableCopies() - 1);
                return;
            }
        }
        throw new IllegalArgumentException("Книга " +  title + " не найдена в каталоге.");
    }

    //увеличивает copies или бросает исключение
    public void returnBook(String title){
        for(Book book : catalog){
            if(book.getTitle().equalsIgnoreCase(title)){
                book.setAvailableCopies(book.getAvailableCopies()+1);
            }else{
                throw new ItemNotFoundException(title);
            }
        }
    }

    //возвращает список всех книг
    public List<Book> getAllBooks(){
        return new ArrayList<>(catalog);
    }
}
