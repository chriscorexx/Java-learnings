import java.awt.*;

class awt_codes{
  public static void main(String[] args){
    Frame f = new Frame("Color Demo");
    Label l = new Label("Welcome to java Programming language");

    f.setBackground(Color.YELLOW);
    l.setForeground(Color.BLUE);
    l.setFont(new Font("Arial", Font.BOLD, 25));
    f.setLayout(new FlowLayout());
    f.add(l);

    f.setSize(500, 500);
    f.setVisible(true);

  }
}
