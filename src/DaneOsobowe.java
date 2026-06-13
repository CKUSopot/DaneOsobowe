import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Zadanie 15 – CardLayout: Dane osobowe
 * Stwórz aplikację DaneOsobowe z CardLayout, która posiada trzy „karty" (panele):
 * • Karta 1: panel z etykietą "Strona 1 - Dane osobowe" i polem na imię,
 * • Karta 2: panel z etykietą "Strona 2 - Adres" i polem na miasto,
 * • Karta 3: panel z etykietą "Strona 3 - Potwierdzenie" i przyciskiem "Zatwierdź".
 * Na dole okna (BorderLayout.SOUTH) umieść przyciski "Poprzednia" i "Następna", które
 * przełączają widoczne karty. Zablokuj przycisk "Poprzednia" na pierwszej karcie i "Następna"
 * na ostatniej.
 */

public class DaneOsobowe extends JFrame {
    private CardLayout cardLayout;
    private JPanel panelKard;
    private JButton btnPoprzednia;
    private JButton btnNastepna;
    private int numerKarty = 1;

    public  DaneOsobowe() {
        setTitle("DaneOsobowe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450,200);
        setLocationRelativeTo(null);
        setLayout(new  BorderLayout(5,5));

        cardLayout = new CardLayout();//tworzymy układ cardLayout
        panelKard = new JPanel(cardLayout);//ustawiamy w panelKard układ cardLayout

        //karta 1
        JPanel karta1 = new JPanel();
        karta1.setLayout(new BoxLayout(karta1, BoxLayout.Y_AXIS));
        karta1.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JLabel lblStr1 = new JLabel("Strona 1 - dane osobowe");
        lblStr1.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lblImie = new JLabel("Imie:");
        //lblImie.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtImie = new JTextField(20);
        txtImie.setAlignmentX(Component.LEFT_ALIGNMENT);
        //dodajemy komponenty do karty 1
        karta1.add(lblStr1);
        karta1.add(Box.createRigidArea(new Dimension(0, 10)));
        karta1.add(lblImie);
        karta1.add(txtImie);

        //karta 2
        JPanel karta2 = new JPanel();
        karta2.setLayout(new BoxLayout(karta2, BoxLayout.Y_AXIS));
        karta2.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JLabel lblStr2 = new JLabel("Strona 2 - adres");
        lblStr2.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lblMiasto = new JLabel("Miasto:");
        lblMiasto.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtMiasto = new JTextField(20);
        txtMiasto.setAlignmentX(Component.LEFT_ALIGNMENT);
        //dodajemy komponenty do karty 2
        karta2.add(lblStr2);
        karta2.add(Box.createRigidArea(new Dimension(0, 10)));
        karta2.add(lblMiasto);
        karta2.add(txtMiasto);

        //karta 3
        JPanel karta3 = new JPanel();
        karta3.setLayout(new BoxLayout(karta3, BoxLayout.Y_AXIS));
        karta3.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JLabel lblStr3 = new JLabel("Strona 3 - Potwierdzenie");
        lblStr3.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton btnZatw = new JButton("Zatwierdź");
        txtImie.setAlignmentX(Component.LEFT_ALIGNMENT);
        //dodajemy komponenty do karty 3
        karta3.add(lblStr3);
        karta3.add(Box.createRigidArea(new Dimension(0, 10)));
        karta3.add(btnZatw);

        //do panelu dodajemy karty
        panelKard.add(karta1, "karta 1");
        panelKard.add(karta2, "karta 2");
        panelKard.add(karta3, "karta 3");

        //dod. panel z kartami do okienka w centr
        add(panelKard, BorderLayout.CENTER);

        //dod. przeciski następna i poprzednia
        JPanel panelPoludn = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPoprzednia = new JButton("Poprzednia");
        btnNastepna = new JButton("Nastepna");
        panelPoludn.add(btnPoprzednia);
        panelPoludn.add(btnNastepna);
        //dod. panel z przyciskami do poludniowej okienka
        add(panelPoludn, BorderLayout.SOUTH);
        btnPoprzednia.setEnabled(false);

        btnPoprzednia.addActionListener(new  ActionListener() {
            public void actionPerformed(ActionEvent e) {
                numerKarty --;
                odswierzPrzyciski();
            }
        });

        btnNastepna.addActionListener(new  ActionListener() {
            public void actionPerformed(ActionEvent e) {
                numerKarty ++;
                odswierzPrzyciski();
            }
        });

        btnZatw.addActionListener(new  ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String wynik = "Imię: " + txtImie.getText() + "\n Miasto: " + txtMiasto.getText();
                JOptionPane.showMessageDialog(null, wynik,"Zatwierdzono", JOptionPane.INFORMATION_MESSAGE);
            }
        });

    }

    private void odswierzPrzyciski() {
        if (numerKarty > 1) {
            btnPoprzednia.setEnabled(true);
        }else {
            btnPoprzednia.setEnabled(false);
        }
        ;
        if (numerKarty < 3) {
            btnNastepna.setEnabled(true);
        }else {
            btnNastepna.setEnabled(false);
        }
        ;
        cardLayout.show(panelKard, "karta " + numerKarty);
    }

    public static void main(String[] args) {
        new DaneOsobowe().setVisible(true);
    }
}

/*
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DaneOsobowe extends JFrame{
    private CardLayout cardLayout;
    private JPanel panelKart;
    private  JButton btnPoprzednia;
    private  JButton btnNastepna;
    private int numerKarty = 1;

    public DaneOsobowe(){
        setTitle("Dane osobowe");
        setSize(450, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5,5));

        cardLayout = new CardLayout(); //tworzymy ukłacd cardLayout
        panelKart = new JPanel(cardLayout); //ustawiamy w panelKard układ cardLayout

        //karta 1
        JPanel karta1 = new JPanel();
        karta1.setLayout(new BoxLayout(karta1, BoxLayout.Y_AXIS));
        karta1.setBorder(BorderFactory.createEmptyBorder(20,20, 20,20));
        JLabel lblStr1 = new JLabel("Strona 1 - dane osobowe");
        lblStr1.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lblImie = new JLabel("Imię: ");
        lblImie.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtImie = new JTextField(20);
        txtImie.setAlignmentX(Component.LEFT_ALIGNMENT);
        //dodajemy komponenty do karty 1
        karta1.add(lblStr1);
        karta1.add(Box.createRigidArea(new Dimension(0, 10)));
        karta1.add(lblImie);
        karta1.add(txtImie);

        //karta 2
        JPanel karta2 = new JPanel();
        karta2.setLayout(new BoxLayout(karta2, BoxLayout.Y_AXIS));
        karta2.setBorder(BorderFactory.createEmptyBorder(20,20, 20,20));
        JLabel lblStr2 = new JLabel("Strona 2 - adres");
        lblStr2.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lblMiasto = new JLabel("Miasto: ");
        lblMiasto.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtMiasto = new JTextField(20);
        txtMiasto.setAlignmentX(Component.LEFT_ALIGNMENT);
        //dodajemy komponenty do karty 2
        karta2.add(lblStr2);
        karta2.add(Box.createRigidArea(new Dimension(0, 10)));
        karta2.add(lblMiasto);
        karta2.add(txtMiasto);

        //karta 3
        JPanel karta3 = new JPanel();
        karta3.setLayout(new BoxLayout(karta3, BoxLayout.Y_AXIS));
        karta3.setBorder(BorderFactory.createEmptyBorder(20,20, 20,20));
        JLabel lblStr3 = new JLabel("Strona 3 - Potwierdzenie");
        lblStr3.setAlignmentX(Component.LEFT_ALIGNMENT);
        //JLabel lblMiasto = new JLabel("Miasto: ");
        //lblMiasto.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton btnZatwierdz = new JButton("Zatwierdź");
        btnZatwierdz.setAlignmentX(Component.LEFT_ALIGNMENT);
        //dodajemy komponenty do karty 3
        karta3.add(lblStr3);
        karta3.add(Box.createRigidArea(new Dimension(0, 10)));
        //karta2.add(lblMiasto);
        karta3.add(btnZatwierdz);

        //Do panelu kart dodajemy karty:
        panelKart.add(karta1, "karta 1");
        panelKart.add(karta2, "karta 2");
        panelKart.add(karta3, "karta 3");

        //dodajemy poanel z kartami do części centralnej okienka
        add(panelKart,BorderLayout.CENTER);

        //dodaje przyciski następna i poprzednia
        JPanel panelPoludniowy = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPoprzednia = new JButton("Poprzednia");
        btnNastepna = new JButton("Następna");
        panelPoludniowy.add(btnPoprzednia);
        panelPoludniowy.add(btnNastepna);
        //dodajemy panel z przyciskami do części południowej okienka
        add(panelPoludniowy,BorderLayout.SOUTH);
        btnPoprzednia.setEnabled(false);

        btnPoprzednia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numerKarty--;
                odswierzPrzyciski();
            }
        });

        btnNastepna.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numerKarty++;
                odswierzPrzyciski();
            }
        });

        btnZatwierdz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String wynikStr = "Imię: " + txtImie.getText() + "\n Miasto: " + txtMiasto.getText();
                JOptionPane.showMessageDialog(null, wynikStr, "Zatwierdzono",  JOptionPane.INFORMATION_MESSAGE);
            }
        });


        setVisible(true);
    }

    private void odswierzPrzyciski() {
        if(numerKarty>1) btnPoprzednia.setEnabled(true);
        else btnPoprzednia.setEnabled(false);
        if(numerKarty<3) btnNastepna.setEnabled(true);
        else btnNastepna.setEnabled(false);
        cardLayout.show(panelKart, "karta " + numerKarty);
    }

    public static void main(String[] args) {
        new DaneOsobowe();
    }
}
 */