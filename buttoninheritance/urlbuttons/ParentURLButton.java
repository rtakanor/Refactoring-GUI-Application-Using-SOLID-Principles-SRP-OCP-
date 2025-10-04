package buttoninheritance.urlbuttons;

// Comentted out imports that are useless here and need to be
// migrated to ActionURL

// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener; 
// import java.io.IOException;
// import java.net.URI;
// import java.net.URISyntaxException;
import javax.swing.JButton;
import java.awt.Color; 
import java.awt.Dimension;
// import java.awt.Desktop;

// New objective now: refactor the ParenURLButton class to only handle UI stuff,
// not the URL opening logic. Openbrowser logic should be in another class (SRP)

// Parent class: URL Buttons
// public class ParentURLButton extends JButton implements ActionListener {
public class ParentURLButton extends JButton { // removed ActionListener implementation
    protected String url;

    public ParentURLButton(String text, String url){
        this(text, url, null);
    } // Call the other constructor with a null color to avoid duplication (might change later not sure)

    public ParentURLButton(String text, String url, Color colorSomething) {
        super(text);
        this.url = url;
       // addActionListener(this); no longer the responsability of this class
        setPreferredSize(new Dimension(150, 100));
    }

    /* need to move this to ActionURL 

    @Override
    public void actionPerformed(ActionEvent e) {
        openBrowser(url);
    }

    protected void reNameButton(String name) {
        this.setText(name);
    }

    private void openBrowser(String url) {
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new URI(url));
            } catch (IOException | URISyntaxException ex) {
                ex.printStackTrace(System.out);
            }
        } else {
            System.out.println("Desktop is not supported on this platform.");
        }
    }
        */

}
