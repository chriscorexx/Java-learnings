
import java.awt.*;
import java.awt.event.*;

class newAwt extends Frame implements ActionListener {
  Button b1, b2, b3;

  newAwt() {
    b1 = new Button("RED");
    b2 = new Button("GREEN");
    b3 = new Button("BLUE");

    setLayout(new FlowLayout());
    add(b1);
    add(b2);
    add(b3);

    b1.addActionListener(this);
    b2.addActionListener(this);
    b3.addActionListener(this);

    // Allows the window to close when clicking the 'X' button
    addWindowListener(new WindowAdapter() {
      public void windowClosing(WindowEvent e) {
        dispose();
      }
    });

    setSize(500, 500);
    setVisible(true);
  }

  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == b1) {
      setBackground(Color.RED);
    } else if (e.getSource() == b2) {
      setBackground(Color.GREEN);
    } else if (e.getSource() == b3) {
      setBackground(Color.BLUE);
    }
  }

  public static void main(String[] args) {
    new newAwt();
  }
}

