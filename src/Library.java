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
            }
            catalog.add(new Book(title, author, copies));
        }
    }

    //уменьшает copies или бросает исключение
    public void takeBook(String title){
        for(Book book : catalog){
            if(book.getTitle().equalsIgnoreCase(title)){
                if(book.getAvailableCopies() == 0) {
                    throw new NoAvailableCopiesException(title);
                }
            }else{
                throw new ItemNotFoundException(title);
            }
        }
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
        return catalog;
    }
}
