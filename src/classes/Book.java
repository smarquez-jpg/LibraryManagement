package classes;

public class Book {
    private String title;
    private String author;
    private Double idNumber;
    private Genre genre;

    public String getTitle(){
        return this.title;
    }
    public String getAuthor(){
        return this.author;
    }
    public String getGenre(){
        return this.genre.getGenre();
    }

}
