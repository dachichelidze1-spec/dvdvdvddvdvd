package figura;

public class three extends shape1{
    private int z;
    three(int x, int y,int z){
        super(x,y);
        this.z=z;

    }
void w(){
        System.out.println(x+" "+y+" "+z);
}
    void w1(){
        System.out.println("samkutxedi");
    }

    @Override
    protected int perimeter() {
        return x+y+z;
    }
}
