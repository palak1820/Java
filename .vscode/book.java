class Publication{
    String title;
    int price;
    Publication(String title,int price){
    this.title=title;
    this.price=price;
}
}

class Book extends Publication{
    String author;
    int page_count;
    Book(String title,int price,int page_count,String author){
        super(title,price);
        this.author=author;
        this.page_count=page_count;
    }
    void putData(){
        System.out.println("Book Title "+title+", written by "+author+" has "+page_count+" pages and of "+price+" rupees.");
    }
}
class CD extends Publication{
    int playingTime;
    CD(String title,int price,int playingTime){
        super(title,price);
        this.playingTime=playingTime;
    }
}
class Main{
    public static void main(String[] args) {
        Book b1=new Book("java Fundamentals",250,200,"James Gosling");
        b1.putData();
    }
}

