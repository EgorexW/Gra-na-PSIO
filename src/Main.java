import javax.swing.JFrame;
public class Main{
    public void main(){
        JFrame window = new JFrame("gra");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Mapa mapa = new Mapa();
        window.add(mapa);
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
        window.setResizable(false);
    }
}