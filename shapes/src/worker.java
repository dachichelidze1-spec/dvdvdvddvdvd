public class worker extends worknum{
    private int moneys;
    worker(int number,String name, String name2,int moneys){
        super(number,name,name2);
        this.moneys=moneys;
    }

    @Override
    public int money() {
        return moneys;
    }
    public void mon(){
        System.out.println(moneys+" "+name+" "+name2+" "+" "+number);
    }
}
