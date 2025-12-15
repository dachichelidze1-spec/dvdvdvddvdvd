package figura;

public class rectangle extends shape1{
    rectangle(int x, int y){
        super(x,y);


    }
    void w2(){
        System.out.println(x+" "+y);
    }
    void w3(){
        System.out.println("martkutxedi");

    }
    @Override
    protected int perimeter() {
        return 2*(x+y);
    }

}
