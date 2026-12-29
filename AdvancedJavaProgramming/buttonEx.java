import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class buttonEx{
  public static void main(String[] args){
    Frame f = new Frame("Button example");

    Button b = new Button ("CLick Here!");
    b.setBounds (80, 100, 64, 30);

    f.add(b);
    
    f.setSize(300, 300);
    f.setLayout(null);
    f.setVisible(true);

    f.addWindowListener( new WindowAdapter(){
      @Override
      public void windowClosing(WindowEvent e){
        System.exit(0);
      }
    });
  }
}
