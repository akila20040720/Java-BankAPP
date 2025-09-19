public class Bank {
    private String AcHolder;
    private int AcNum;
    private String AcType;
    private double CurBal;

    public Bank(String AcHolder, int AcNum, String AcType, double CurBal){
        this.AcHolder = AcHolder;
        this.AcNum = AcNum;
        this.AcType =  AcType;
        this.CurBal = CurBal;
    }
public String getAcHolder(){
    return this.AcHolder;
}
public int getAcNum(){
    return this.AcNum;
}
public String getAcType(){
    return this.AcType;
}
public double getCurBal(){
    return this.CurBal;
}
public void depositMoney(double dep){
    this.CurBal = this.CurBal + dep;
    System.out.println(CurBal); 
}
public void withdrawMoney(double wit){
    this.CurBal = this.CurBal - wit;
    System.out.println(CurBal);
}
public void displayAccountDetails(){
    System.out.println(AcHolder);
    System.out.println(AcType);
}
public void checkBalance(){
    System.out.println(CurBal);
}
}
