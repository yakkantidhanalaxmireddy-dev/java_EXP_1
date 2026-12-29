class book{
    String bname;
    String bauthor;
    int price;
    book(){
        bname="unknown";
        bauthor="unknown";
        price=0;
    }
    book(String n,String a){
        bname=n;
        bauthor=a;
    }
    book(String n1,String a1,int p){
        bname=n1;
        bauthor=a1;
        price=p;
    }
    void display(){
        System.out.println("book name="+bname);
        System.out.println("book author="+bauthor);
        System.out.println("book price="+price);
        System.out.println("---------------------------");
    }
}
class driver{
    public static void main(String[] args) {
        book b1=new book();
        book b2=new book("python","guido van rossum");
        book b3=new book("java","james gosling",500);
        b1.display();
        b2.display();
        b3.display();
    }
}

