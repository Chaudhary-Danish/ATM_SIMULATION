import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.HashMap;
import java.util.ArrayList;

public class ATMMain extends JFrame {
    
    private CardLayout cl;
    private JPanel mp;
    private HashMap<String, Account> accs;
    private Account curr;
    private int pa;
    private static final int MAX_PA = 3;
    private String tt;
    private double ta;
    private ArrayList<String> th;
    private Receipt lr;
    private String sel;
    
    private Color c1 = new Color(70, 130, 180);
    private Color c2 = new Color(34, 85, 51);
    private Color c3 = new Color(198, 218, 181);
    private Color c4 = new Color(139, 90, 43);
    private Color c5 = new Color(160, 110, 60);
    private Color c6 = new Color(218, 165, 32);
    private Color c7 = new Color(255, 248, 220);
    private Color c8 = new Color(50, 50, 50);
    
    private Color bc1 = new Color(0, 68, 137);
    private Color bc2 = new Color(0, 102, 178);
    private Color bc3 = new Color(226, 103, 0);
    
    public ATMMain() {
        setTitle("ATM Machine Simulation - D&D ATM");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        init();
        th = new ArrayList<String>();
        pa = 0;
        
        cl = new CardLayout();
        mp = new JPanel(cl);
        
        view1();
        view2();
        view2b();
        view3();
        view4();
        view5();
        view6();
        view7();
        view9();
        view8();
        
        add(mp);
        cl.show(mp, "START");
    }
    
    private void init() {
        accs = new HashMap<String, Account>();
        accs.put("HDFC", new Account("HDFC Bank", "1234567890", 10000.00, "1234"));
        accs.put("SBI", new Account("State Bank of India", "9876543210", 15000.00, "1234"));
        accs.put("BOB", new Account("Bank of Baroda", "5678901234", 8000.00, "1234"));
    }
    
    private JButton sBtn(String t) {
        JButton b = new JButton(t);
        b.setBackground(c4);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Monospaced", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(c8, 2),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(c5); }
            public void mouseExited(MouseEvent e) { b.setBackground(c4); }
        });
        return b;
    }
    
    private JLabel sLbl(String t, int s) {
        JLabel l = new JLabel(t, JLabel.CENTER);
        l.setFont(new Font("Monospaced", Font.BOLD, s));
        l.setForeground(Color.WHITE);
        return l;
    }
    
    private void view1() {
        JPanel p = new JPanel();
        p.setBackground(c1);
        p.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = 0; g.insets = new Insets(10, 10, 10, 10);
        
        JLabel l1 = sLbl("D&D ATM", 28);
        l1.setForeground(c6);
        p.add(l1, g);
        
        g.gridy = 1;
        p.add(sLbl("ATM Machine Simulation", 16), g);
        
        g.gridy = 2; g.insets = new Insets(40, 10, 10, 10);
        JButton b = sBtn("Start Simulation");
        b.setFont(new Font("Monospaced", Font.BOLD, 16));
        b.addActionListener(e -> {
            th.clear();
            cl.show(mp, "BANK_SELECT");
        });
        p.add(b, g);
        
        g.gridy = 3; g.insets = new Insets(80, 10, 10, 10);
        JLabel l3 = sLbl("Press button to begin", 12);
        l3.setForeground(c7);
        p.add(l3, g);
        
        mp.add(p, "START");
    }
    
    private void view2() {
        JPanel p = new JPanel();
        p.setBackground(c2);
        p.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.insets = new Insets(10, 10, 10, 10);
        
        g.gridy = 0;
        JLabel l1 = sLbl("SELECT YOUR BANK", 20);
        l1.setForeground(c6);
        p.add(l1, g);
        
        g.gridy = 1;
        JLabel l2 = sLbl("Choose your card", 14);
        l2.setForeground(c7);
        p.add(l2, g);
        
        g.gridy = 2; g.insets = new Insets(20, 10, 10, 10);
        JButton b1 = sBtn("    HDFC Bank    ");
        b1.setBackground(bc1);
        b1.addActionListener(e -> selBank("HDFC"));
        p.add(b1, g);
        
        g.gridy = 3; g.insets = new Insets(10, 10, 10, 10);
        JButton b2 = sBtn("      SBI Bank      ");
        b2.setBackground(bc2);
        b2.addActionListener(e -> selBank("SBI"));
        p.add(b2, g);
        
        g.gridy = 4;
        JButton b3 = sBtn("  Bank of Baroda  ");
        b3.setBackground(bc3);
        b3.addActionListener(e -> selBank("BOB"));
        p.add(b3, g);
        
        g.gridy = 5; g.insets = new Insets(40, 10, 10, 10);
        JPanel cs = new JPanel();
        cs.setPreferredSize(new Dimension(200, 15));
        cs.setBackground(Color.BLACK);
        cs.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        p.add(cs, g);
        
        g.gridy = 6; g.insets = new Insets(5, 10, 10, 10);
        JLabel sl = sLbl("[ Card Slot ]", 10);
        sl.setForeground(Color.LIGHT_GRAY);
        p.add(sl, g);
        
        mp.add(p, "BANK_SELECT");
    }
    
    private void selBank(String b) {
        curr = accs.get(b);
        sel = b;
        pa = 0;
        cl.show(mp, "CARD_ANIMATION");
        startCa();
    }
    
    private JPanel cap;
    private JPanel ac;
    private JLabel cas;
    
    private void view2b() {
        cap = new JPanel();
        cap.setBackground(c2);
        cap.setLayout(null);
        
        cas = new JLabel("Inserting Card...", JLabel.CENTER);
        cas.setFont(new Font("Monospaced", Font.BOLD, 18));
        cas.setForeground(c6);
        cas.setBounds(0, 30, 400, 30);
        cap.add(cas);
        
        JPanel csv = new JPanel();
        csv.setBounds(100, 450, 200, 20);
        csv.setBackground(Color.BLACK);
        csv.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
        cap.add(csv);
        
        JLabel sl = new JLabel("[ Card Slot ]", JLabel.CENTER);
        sl.setFont(new Font("Monospaced", Font.PLAIN, 10));
        sl.setForeground(Color.LIGHT_GRAY);
        sl.setBounds(140, 475, 120, 20);
        cap.add(sl);
        
        ac = new JPanel();
        ac.setBounds(125, 150, 150, 90);
        ac.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        cap.add(ac);
        
        JLabel ct = new JLabel("BANK CARD", JLabel.CENTER);
        ct.setFont(new Font("Monospaced", Font.BOLD, 12));
        ct.setForeground(Color.WHITE);
        ac.setLayout(new BorderLayout());
        ac.add(ct, BorderLayout.CENTER);
        
        mp.add(cap, "CARD_ANIMATION");
    }
    
    private void startCa() {
        Color cc = c4;
        if ("HDFC".equals(sel)) cc = bc1;
        else if ("SBI".equals(sel)) cc = bc2;
        else if ("BOB".equals(sel)) cc = bc3;
        ac.setBackground(cc);
        
        ac.setBounds(125, 150, 150, 90);
        cas.setText("Inserting Card...");
        
        Timer t = new Timer(30, null);
        t.addActionListener(new ActionListener() {
            int y = 150;
            int ty = 420;
            public void actionPerformed(ActionEvent e) {
                y += 8;
                if (y >= ty) {
                    y = ty;
                    ac.setBounds(125, y, 150, 90);
                    t.stop();
                    cas.setText("Card Inserted!");
                    Timer d = new Timer(500, ex -> {
                        ((Timer)ex.getSource()).stop();
                        cl.show(mp, "FETCHING");
                    });
                    d.setRepeats(false);
                    d.start();
                } else {
                    ac.setBounds(125, y, 150, 90);
                }
            }
        });
        t.start();
    }
    
    private void view3() {
        JPanel p = new JPanel();
        p.setBackground(c2);
        p.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.insets = new Insets(10, 10, 10, 10);
        
        g.gridy = 0;
        JLabel l = sLbl("Fetching Account Details...", 16);
        l.setForeground(c3);
        p.add(l, g);
        
        g.gridy = 1;
        JLabel l2 = sLbl("Please wait...", 14);
        l2.setForeground(c7);
        p.add(l2, g);
        
        g.gridy = 2; g.insets = new Insets(30, 10, 10, 10);
        JButton b = sBtn("Continue");
        b.addActionListener(e -> cl.show(mp, "MAIN_MENU"));
        p.add(b, g);
        
        mp.add(p, "FETCHING");
    }
    
    private void view4() {
        JPanel p = new JPanel();
        p.setBackground(c2);
        p.setLayout(new BorderLayout());
        
        JPanel hp = new JPanel();
        hp.setBackground(new Color(25, 60, 35));
        hp.setPreferredSize(new Dimension(400, 60));
        hp.setBorder(BorderFactory.createLineBorder(c8, 3));
        
        JLabel l = new JLabel("D&D ATM", JLabel.CENTER);
        l.setFont(new Font("Monospaced", Font.BOLD, 24));
        l.setForeground(c6);
        hp.add(l);
        p.add(hp, BorderLayout.NORTH);
        
        JPanel cp = new JPanel();
        cp.setBackground(c2);
        cp.setLayout(new GridBagLayout());
        
        JPanel sp = new JPanel();
        sp.setPreferredSize(new Dimension(300, 280));
        sp.setBackground(c3);
        sp.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(c8, 3),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        sp.setLayout(new GridBagLayout());
        
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.fill = GridBagConstraints.HORIZONTAL; g.insets = new Insets(10, 10, 10, 10);
        
        g.gridy = 0;
        JLabel wl = new JLabel("Welcome!", JLabel.CENTER);
        wl.setFont(new Font("Monospaced", Font.BOLD, 16));
        wl.setForeground(c2);
        sp.add(wl, g);
        
        g.gridy = 1;
        JButton b1 = mb("Check Balance");
        b1.addActionListener(e -> {
            tt = "BALANCE CHECK";
            ta = 0; pa = 0;
            cl.show(mp, "CHECK_BALANCE");
        });
        sp.add(b1, g);
        
        g.gridy = 2;
        JButton b2 = mb("Money Withdraw");
        b2.addActionListener(e -> {
            tt = "WITHDRAWAL";
            ta = 0; pa = 0;
            cl.show(mp, "WITHDRAW");
        });
        sp.add(b2, g);
        
        g.gridy = 3;
        JButton b3 = mb("Money Deposit");
        b3.addActionListener(e -> {
            tt = "DEPOSIT";
            ta = 0; pa = 0;
            cl.show(mp, "DEPOSIT");
        });
        sp.add(b3, g);
        
        g.gridy = 4;
        JButton b4 = mb("Exit / Eject Card");
        b4.setBackground(new Color(150, 60, 60));
        b4.addActionListener(e -> {
            if (th.isEmpty()) {
                tt = "NO TRANSACTION";
                ta = 0;
            } else {
                tt = th.get(th.size() - 1);
            }
            genRec();
        });
        sp.add(b4, g);
        
        cp.add(sp);
        p.add(cp, BorderLayout.CENTER);
        
        JPanel bp = new JPanel();
        bp.setBackground(c2);
        bp.setPreferredSize(new Dimension(400, 100));
        bp.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20));
        
        JPanel ms = new JPanel();
        ms.setPreferredSize(new Dimension(120, 20));
        ms.setBackground(Color.BLACK);
        ms.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        
        JLabel ml = new JLabel("Money Slot");
        ml.setFont(new Font("Monospaced", Font.PLAIN, 10));
        ml.setForeground(Color.LIGHT_GRAY);
        
        JPanel cs = new JPanel();
        cs.setPreferredSize(new Dimension(100, 12));
        cs.setBackground(Color.BLACK);
        cs.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        
        JLabel cll = new JLabel("Card Slot");
        cll.setFont(new Font("Monospaced", Font.PLAIN, 10));
        cll.setForeground(Color.LIGHT_GRAY);
        
        JPanel sc1 = new JPanel();
        sc1.setBackground(c2);
        sc1.setLayout(new BoxLayout(sc1, BoxLayout.Y_AXIS));
        sc1.add(ms); sc1.add(Box.createVerticalStrut(5)); sc1.add(ml);
        
        JPanel sc2 = new JPanel();
        sc2.setBackground(c2);
        sc2.setLayout(new BoxLayout(sc2, BoxLayout.Y_AXIS));
        sc2.add(cs); sc2.add(Box.createVerticalStrut(5)); sc2.add(cll);
        
        bp.add(sc1); bp.add(sc2);
        p.add(bp, BorderLayout.SOUTH);
        
        mp.add(p, "MAIN_MENU");
    }
    
    private JButton mb(String t) {
        JButton b = new JButton(t);
        b.setBackground(c4);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Monospaced", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(c8, 2),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(200, 40));
        final Color ob = b.getBackground();
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(c5); }
            public void mouseExited(MouseEvent e) { b.setBackground(ob); }
        });
        return b;
    }
    
    private void view5() {
        JPanel p = new JPanel();
        p.setBackground(c2);
        p.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.insets = new Insets(10, 10, 10, 10);
        
        g.gridy = 0;
        JLabel l = sLbl("CHECK BALANCE", 20);
        l.setForeground(c6);
        p.add(l, g);
        
        g.gridy = 1;
        JLabel l2 = sLbl("Enter your 4-digit PIN:", 14);
        l2.setForeground(c7);
        p.add(l2, g);
        
        g.gridy = 2;
        JPasswordField pf = new JPasswordField(10);
        pf.setFont(new Font("Monospaced", Font.BOLD, 18));
        pf.setHorizontalAlignment(JTextField.CENTER);
        p.add(pf, g);
        
        g.gridy = 3;
        JLabel rl = sLbl("", 14);
        p.add(rl, g);
        
        g.gridy = 4;
        JButton b = sBtn("Submit");
        b.addActionListener(e -> {
            String ep = new String(pf.getPassword());
            if (curr.checkPin(ep)) {
                double bal = curr.getBal();
                rl.setText("Balance: Rs. " + String.format("%.2f", bal));
                rl.setForeground(Color.GREEN);
                pf.setText("");
                tt = "BALANCE CHECK";
                ta = 0;
                th.add("BALANCE CHECK - Rs. " + String.format("%.2f", bal));
            } else {
                pa++;
                int r = MAX_PA - pa;
                if (r > 0) {
                    rl.setText("Wrong PIN! " + r + " attempts left");
                    rl.setForeground(Color.RED);
                } else {
                    rl.setText("Card Ejected! Too many wrong attempts.");
                    rl.setForeground(Color.RED);
                    pf.setEnabled(false);
                    b.setEnabled(false);
                }
                pf.setText("");
            }
        });
        p.add(b, g);
        
        g.gridy = 5; g.insets = new Insets(20, 10, 10, 10);
        JButton bb = sBtn("Back to Menu");
        bb.addActionListener(e -> {
            pf.setText("");
            pf.setEnabled(true);
            b.setEnabled(true);
            rl.setText("");
            pa = 0;
            cl.show(mp, "MAIN_MENU");
        });
        p.add(bb, g);
        
        mp.add(p, "CHECK_BALANCE");
    }
    
    private void view6() {
        JPanel p = new JPanel();
        p.setBackground(c2);
        p.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.insets = new Insets(8, 10, 8, 10);
        
        g.gridy = 0;
        JLabel l = sLbl("MONEY WITHDRAW", 20);
        l.setForeground(c6);
        p.add(l, g);
        
        g.gridy = 1;
        JLabel l2 = sLbl("Enter amount (Rs.):", 14);
        l2.setForeground(c7);
        p.add(l2, g);
        
        g.gridy = 2;
        JTextField af = new JTextField(10);
        af.setFont(new Font("Monospaced", Font.BOLD, 18));
        af.setHorizontalAlignment(JTextField.CENTER);
        p.add(af, g);
        
        g.gridy = 3;
        JLabel l3 = sLbl("Enter your PIN:", 14);
        l3.setForeground(c7);
        p.add(l3, g);
        
        g.gridy = 4;
        JPasswordField pf = new JPasswordField(10);
        pf.setFont(new Font("Monospaced", Font.BOLD, 18));
        pf.setHorizontalAlignment(JTextField.CENTER);
        p.add(pf, g);
        
        g.gridy = 5;
        JLabel rl = sLbl("", 12);
        p.add(rl, g);
        
        g.gridy = 6;
        JButton b = sBtn("Withdraw");
        b.addActionListener(e -> {
            String as = af.getText().trim();
            String ep = new String(pf.getPassword());
            double a = 0;
            try {
                a = Double.parseDouble(as);
                if (a <= 0) {
                    rl.setText("Enter a valid amount!");
                    rl.setForeground(Color.RED);
                    return;
                }
            } catch (Exception ex) {
                rl.setText("Invalid amount format!");
                rl.setForeground(Color.RED);
                return;
            }
            
            if (!curr.checkPin(ep)) {
                pa++;
                int r = MAX_PA - pa;
                if (r > 0) {
                    rl.setText("Wrong PIN! " + r + " attempts left");
                    rl.setForeground(Color.RED);
                } else {
                    rl.setText("Card Ejected! Too many wrong attempts.");
                    rl.setForeground(Color.RED);
                    af.setEnabled(false);
                    pf.setEnabled(false);
                    b.setEnabled(false);
                }
                pf.setText("");
                return;
            }
            
            if (a > curr.getBal()) {
                rl.setText("Insufficient balance!");
                rl.setForeground(Color.RED);
                return;
            }
            
            if (curr.wdraw(a)) {
                ta = a;
                tt = "WITHDRAWAL";
                th.add("WITHDRAWAL - Rs. " + String.format("%.2f", a));
                af.setText("");
                pf.setText("");
                sa("WITHDRAW", a);
            }
        });
        p.add(b, g);
        
        g.gridy = 7;
        JButton bb = sBtn("Back to Menu");
        bb.addActionListener(e -> {
            af.setText("");
            af.setEnabled(true);
            pf.setText("");
            pf.setEnabled(true);
            b.setEnabled(true);
            rl.setText("");
            pa = 0;
            cl.show(mp, "MAIN_MENU");
        });
        p.add(bb, g);
        
        mp.add(p, "WITHDRAW");
    }
    
    private void view7() {
        JPanel p = new JPanel();
        p.setBackground(c2);
        p.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.insets = new Insets(8, 10, 8, 10);
        
        g.gridy = 0;
        JLabel l = sLbl("MONEY DEPOSIT", 20);
        l.setForeground(c6);
        p.add(l, g);
        
        g.gridy = 1;
        JLabel l2 = sLbl("Enter amount (Rs.):", 14);
        l2.setForeground(c7);
        p.add(l2, g);
        
        g.gridy = 2;
        JTextField af = new JTextField(10);
        af.setFont(new Font("Monospaced", Font.BOLD, 18));
        af.setHorizontalAlignment(JTextField.CENTER);
        p.add(af, g);
        
        g.gridy = 3;
        JLabel l3 = sLbl("Enter your PIN:", 14);
        l3.setForeground(c7);
        p.add(l3, g);
        
        g.gridy = 4;
        JPasswordField pf = new JPasswordField(10);
        pf.setFont(new Font("Monospaced", Font.BOLD, 18));
        pf.setHorizontalAlignment(JTextField.CENTER);
        p.add(pf, g);
        
        g.gridy = 5;
        JLabel rl = sLbl("", 12);
        p.add(rl, g);
        
        g.gridy = 6;
        JButton b = sBtn("Deposit");
        b.addActionListener(e -> {
            String as = af.getText().trim();
            String ep = new String(pf.getPassword());
            double a = 0;
            try {
                a = Double.parseDouble(as);
                if (a <= 0) {
                    rl.setText("Enter a valid amount!");
                    rl.setForeground(Color.RED);
                    return;
                }
            } catch (Exception ex) {
                rl.setText("Invalid amount format!");
                rl.setForeground(Color.RED);
                return;
            }
            
            if (!curr.checkPin(ep)) {
                pa++;
                int r = MAX_PA - pa;
                if (r > 0) {
                    rl.setText("Wrong PIN! " + r + " attempts left");
                    rl.setForeground(Color.RED);
                } else {
                    rl.setText("Card Ejected! Too many wrong attempts.");
                    rl.setForeground(Color.RED);
                    af.setEnabled(false);
                    pf.setEnabled(false);
                    b.setEnabled(false);
                }
                pf.setText("");
                return;
            }
            
            curr.dep(a);
            ta = a;
            tt = "DEPOSIT";
            th.add("DEPOSIT - Rs. " + String.format("%.2f", a));
            af.setText("");
            pf.setText("");
            sa("DEPOSIT", a);
        });
        p.add(b, g);
        
        g.gridy = 7;
        JButton bb = sBtn("Back to Menu");
        bb.addActionListener(e -> {
            af.setText("");
            af.setEnabled(true);
            pf.setText("");
            pf.setEnabled(true);
            b.setEnabled(true);
            rl.setText("");
            pa = 0;
            cl.show(mp, "MAIN_MENU");
        });
        p.add(bb, g);
        
        mp.add(p, "DEPOSIT");
    }
    
    private JPanel map;
    private JPanel am;
    private JLabel mas;
    private JLabel mal;
    
    private void view9() {
        map = new JPanel();
        map.setBackground(c2);
        map.setLayout(null);
        
        mas = new JLabel("Processing...", JLabel.CENTER);
        mas.setFont(new Font("Monospaced", Font.BOLD, 18));
        mas.setForeground(c6);
        mas.setBounds(0, 40, 400, 30);
        map.add(mas);
        
        mal = new JLabel("Rs. 0.00", JLabel.CENTER);
        mal.setFont(new Font("Monospaced", Font.BOLD, 24));
        mal.setForeground(Color.GREEN);
        mal.setBounds(0, 80, 400, 30);
        map.add(mal);
        
        JPanel msv = new JPanel();
        msv.setBounds(100, 400, 200, 25);
        msv.setBackground(Color.BLACK);
        msv.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
        map.add(msv);
        
        JLabel sl = new JLabel("[ Money Slot ]", JLabel.CENTER);
        sl.setFont(new Font("Monospaced", Font.PLAIN, 10));
        sl.setForeground(Color.LIGHT_GRAY);
        sl.setBounds(130, 430, 140, 20);
        map.add(sl);
        
        am = new JPanel();
        am.setBounds(120, 250, 160, 80);
        am.setBackground(new Color(85, 170, 85));
        am.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(50, 120, 50), 3),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        map.add(am);
        
        JLabel cl = new JLabel("CASH", JLabel.CENTER);
        cl.setFont(new Font("Monospaced", Font.BOLD, 16));
        cl.setForeground(Color.WHITE);
        am.setLayout(new BorderLayout());
        am.add(cl, BorderLayout.CENTER);
        
        mp.add(map, "MONEY_ANIMATION");
    }
    
    private void sa(String t, double a) {
        mal.setText("Rs. " + String.format("%.2f", a));
        cl.show(mp, "MONEY_ANIMATION");
        
        if ("WITHDRAW".equals(t)) {
            mas.setText("Dispensing Cash...");
            am.setBounds(120, 380, 160, 80);
            
            Timer mt = new Timer(30, null);
            mt.addActionListener(new ActionListener() {
                int y = 380;
                int ty = 200;
                public void actionPerformed(ActionEvent e) {
                    y -= 6;
                    if (y <= ty) {
                        y = ty;
                        am.setBounds(120, y, 160, 80);
                        mt.stop();
                        mas.setText("Please collect your cash!");
                        Timer d = new Timer(1200, ex -> {
                            ((Timer)ex.getSource()).stop();
                            cl.show(mp, "MAIN_MENU");
                        });
                        d.setRepeats(false);
                        d.start();
                    } else {
                        am.setBounds(120, y, 160, 80);
                    }
                }
            });
            mt.start();
        } else if ("DEPOSIT".equals(t)) {
            mas.setText("Accepting Cash...");
            am.setBounds(120, 180, 160, 80);
            
            Timer mt = new Timer(30, null);
            mt.addActionListener(new ActionListener() {
                int y = 180;
                int ty = 380;
                public void actionPerformed(ActionEvent e) {
                    y += 6;
                    if (y >= ty) {
                        y = ty;
                        am.setBounds(120, y, 160, 80);
                        mt.stop();
                        mas.setText("Cash deposited successfully!");
                        Timer d = new Timer(1200, ex -> {
                            ((Timer)ex.getSource()).stop();
                            cl.show(mp, "MAIN_MENU");
                        });
                        d.setRepeats(false);
                        d.start();
                    } else {
                        am.setBounds(120, y, 160, 80);
                    }
                }
            });
            mt.start();
        }
    }
    
    private void view8() {
        JPanel p = new JPanel();
        p.setBackground(c2);
        p.setLayout(new BorderLayout());
        
        JPanel tp = new JPanel();
        tp.setBackground(c2);
        tp.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        
        JButton eb = sBtn("Export to File");
        eb.addActionListener(e -> {
            if (lr != null) {
                String fn = "receipt_" + lr.getTid() + ".txt";
                String fp = System.getProperty("user.dir") + File.separator + fn;
                if (lr.save(fp)) {
                    JOptionPane.showMessageDialog(p, "Receipt saved to:\n" + fp, "Export Successful", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(p, "Failed to save receipt!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        tp.add(eb);
        p.add(tp, BorderLayout.NORTH);
        
        JTextArea ra = new JTextArea();
        ra.setFont(new Font("Monospaced", Font.PLAIN, 12));
        ra.setBackground(c7);
        ra.setForeground(Color.BLACK);
        ra.setEditable(false);
        ra.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        ra.setName("rta");
        
        JScrollPane sp = new JScrollPane(ra);
        sp.setBorder(BorderFactory.createLineBorder(c8, 3));
        p.add(sp, BorderLayout.CENTER);
        
        JPanel bp = new JPanel();
        bp.setBackground(c2);
        bp.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));
        
        JButton nb = sBtn("New Transaction");
        nb.addActionListener(e -> cl.show(mp, "START"));
        bp.add(nb);
        p.add(bp, BorderLayout.SOUTH);
        
        mp.add(p, "RECEIPT");
    }
    
    private void genRec() {
        lr = new Receipt(curr, tt, ta);
        for (Component c : mp.getComponents()) {
            if (c instanceof JPanel) {
                uTa((JPanel) c, lr.getRText());
            }
        }
        cl.show(mp, "RECEIPT");
    }
    
    private void uTa(Container c, String t) {
        for (Component comp : c.getComponents()) {
            if (comp instanceof JScrollPane) {
                Component v = ((JScrollPane) comp).getViewport().getView();
                if (v instanceof JTextArea) {
                    JTextArea a = (JTextArea) v;
                    if ("rta".equals(a.getName())) {
                        a.setText(t);
                        a.setCaretPosition(0);
                        return;
                    }
                }
            } else if (comp instanceof Container) {
                uTa((Container) comp, t);
            }
        }
    }
    
    public static void main(String[] args) {
        new ATMMain().setVisible(true);
    }
}
