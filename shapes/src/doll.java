public class doll extends toy{
    private int hair;
    private int clothe;
    doll(int otherthings,int hair, int clothe){
        super(otherthings);
        this.hair=hair;
        this.clothe=clothe;
    }

    @Override
    public int price() {
        return hair+clothe+otherthings;
    }
}
