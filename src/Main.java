import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Logger logger = Logger.getLogger(Main.class.getName());
    private static Library library = new Library();

    public static void main(String[] args) {
        boolean flag = true;


        while(flag){
            try {
                menu();
                System.out.println("Выберите пункт меню");
                int choice = scanner.nextInt();

                switch (choice){
                    case 1:
                        displayCatalog();
                        break;
                    case 2:
                        add();
                        break;
                    case 3:
                        displayCatalog();
                        getBook();
                        break;
                    case 4:
                        returnBook();
                        break;
                    case 5:
                        System.out.println("До свидания!");
                        flag = false;
                        break;

                    default:
                        System.out.println("Не верный пункт!");
                }

            } catch (NumberFormatException e) {
                logger.log(Level.SEVERE,"Ошибка! Введите число от 1 до 5");
            }

        }
    }

    //Меню
    public static void menu(){
        System.out.println("1. Вывести каталог.\n" +
                "2. Добавить книгу.\n" +
                "3. Выдать книгу.\n" +
                "4. Вернуть книгу.\n" +
                "5. Выйти из приложения.\n");
    }

    //Вывод каталога
    private static void displayCatalog(){
        List<Book> books = library.getAllBooks();
        if(books.isEmpty()){
            System.out.println("Каталог пуст");
        }else {
            for(Book book : books){
                System.out.println(book);
            }
        }

    }



    // Добавление в библиотеку
    private static void add(){
        try{
            System.out.println("Введите название книги");
            scanner.nextLine();
            String title = scanner.nextLine();
            System.out.println("Введите автора");
            String author = scanner.nextLine();
            System.out.println("Введите количество копий");
            int copies = scanner.nextInt();
            library.addBook(title,author,copies);
        } catch (IllegalArgumentException e){
            logger.log(Level.SEVERE, e.getMessage());
        }
    }

    //Выдача книги
    public static void getBook(){
        scanner.nextLine();
        System.out.println("Введите название книги, которую хотите взять");
        String title = scanner.nextLine();
        try {
            library.takeBook(title);
        } catch (IllegalArgumentException e) {
            logger.log(Level.SEVERE, e.getMessage());
        }
    }

    //Возврат книги
    public static void returnBook(){
        try {
            scanner.nextLine();
            System.out.println("Введите название книги, которую хотите вернуть");
            String title = scanner.nextLine();
            library.returnBook(title);
        } catch (IllegalArgumentException e) {
            logger.log(Level.SEVERE, e.getMessage());
        }
    }





}


