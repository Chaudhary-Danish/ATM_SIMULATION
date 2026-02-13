import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Receipt {
    
    private String an;
    private String tid;
    private String dt;
    private String bn;
    private String man;
    private String tt;
    private double ta;
    private double fb;
    
    public Receipt(Account acc, String tt, double ta) {
        this.an = "D&D ATM";
        long t = System.currentTimeMillis();
        this.tid = "TXN" + t;
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        this.dt = sdf.format(new Date());
        
        this.bn = acc.getBName();
        this.man = acc.hideAcc();
        this.tt = tt;
        this.ta = ta;
        this.fb = acc.getBal();
    }
    
    public String getRText() {
        String s = "";
        s += "========================================\n";
        s += "            " + an + "              \n";
        s += "========================================\n\n";
        
        s += "Transaction ID  : " + tid + "\n";
        s += "Date & Time     : " + dt + "\n\n";
        s += "----------------------------------------\n\n";
        
        s += "Bank Name       : " + bn + "\n";
        s += "Account No.     : " + man + "\n\n";
        s += "----------------------------------------\n\n";
        
        s += "Transaction Type: " + tt + "\n";
        
        if (ta > 0) {
            s += "Amount          : Rs. " + String.format("%.2f", ta) + "\n";
        }
        
        s += "Final Balance   : Rs. " + String.format("%.2f", fb) + "\n\n";
        s += "========================================\n";
        s += "     Thank you for using D&D ATM       \n";
        s += "        Have a nice day!               \n";
        s += "========================================\n";
        
        return s;
    }
    
    public boolean save(String fp) {
        try {
            FileWriter w = new FileWriter(fp);
            w.write(getRText());
            w.close();
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
    
    public String getTid() {
        return tid;
    }
    
    public String getDt() {
        return dt;
    }
}
