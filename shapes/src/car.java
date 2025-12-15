public class car extends toy{
    private int saloneprice;
    private int ballprice;
    private int ballnumber;
    car(int saloneprice,int ballprice,int ballnumber,int otherthings){
        super(otherthings);
        this.saloneprice=saloneprice;
        this.ballprice=ballprice;
        this.ballnumber=ballnumber;
    }

    @Override
    public int price() {
        return saloneprice+ballprice*ballnumber+otherthings;
    }
}
