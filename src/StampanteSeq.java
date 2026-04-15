public class StampanteSeq {
    private int a;
    private int da;

    public StampanteSeq(int a, int da) {
        this.a = a;
        this.da = da;
    }
    private void print(){
        for (int i = da; i <= a; i++) {
            System.out.println(i+" ");
        }
    }

    public static void main(String[] args) {
        StampanteSeq sq = new StampanteSeq(10,20);
        sq.print();
    }
}
