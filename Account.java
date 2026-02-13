public class Account {
    private String bName;
    private String accNo;
    private double bal;
    private String p;

    public Account(String bName, String accNo, double bal, String p) {
        this.bName = bName;
        this.accNo = accNo;
        this.bal = bal;
        this.p = p;
    }

    public String getBName() {
        return bName;
    }

    public String getAccNo() {
        return accNo;
    }

    public double getBal() {
        return bal;
    }

    public String getP() {
        return p;
    }

    public void dep(double amt) {
        if (amt > 0) {
            this.bal = this.bal + amt;
        }
    }

    public boolean wdraw(double amt) {
        if (amt > 0 && amt <= this.bal) {
            this.bal = this.bal - amt;
            return true;
        }
        return false;
    }

    public boolean checkPin(String ep) {
        return this.p.equals(ep);
    }

    public String hideAcc() {
        if (accNo.length() >= 4) {
            String l4 = accNo.substring(accNo.length() - 4);
            return "XXXX" + l4;
        }
        return accNo;
    }
}
