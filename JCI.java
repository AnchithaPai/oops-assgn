// 1.	Write a java program with class named “book”. The class should contain various attributes such as “title, author, yearofpublication”. It should also contain a “constructor” with parameters which initializes “title”, ”author”, and “yearofpublication”.Create a method which displays the details of the book i.e. “author, title, yearofpublication”.(Display the details of two books i.e. create 2 objects and display their details).
class book{
    public String title;
    public String author;
    public int yearofpublication;
    book(String title,String author,int yearofpublication){
        this.title=title;
        this.author=author;
        this.yearofpublication=yearofpublication;
    }
    public void displayinfo(){
        System.out.println("title:"+title);
        System.out.println("author:"+author);
        System.out.println("yearofpublication:"+yearofpublication);
    }
}
class JCI{
    public static void main(String[] args){
        System.out.println("Anchitha.R.Pai CSE-C 23256");
        book obj=new book("Wings of Wire","Dr A.P.J.Abdul Kalam",1999);
        book obj1=new book("Java Programming","John Doe",2010);
        obj.displayinfo();
        obj1.displayinfo();
    }
}