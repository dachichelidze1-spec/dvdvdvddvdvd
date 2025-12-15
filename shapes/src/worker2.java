public class worker2 extends worknum{
    private int days;
    private int moneyss;
    worker2(int number,String name, String name2,int moneyss,int days){
        super(number,name,name2);
        this.moneyss=moneyss;
        this.days=days;
    }


    public void mon1(){
        System.out.println(moneyss+" "+days+" "+name+" "+name2+" "+" "+number);
    }

    @Override
    public int money() {
        return moneyss*days;
    }


}

