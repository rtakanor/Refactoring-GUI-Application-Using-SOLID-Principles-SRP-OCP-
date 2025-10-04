package buttoninheritance.urlbuttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 
// import java.io.IOException; we will use this later for the pop-ups (got myself ahead)
// import java.net.URISyntaxException;
import java.net.URI;
import java.awt.Desktop;

public class ActionURL implements ActionListener {
    @Override // implementing the actionPerformed method from ActionListener interface
    public void actionPerformed(ActionEvent e) { // transferring the logic of OpenBrowser to here, following SRP
        String url = e.getActionCommand(); 
        openBrowser(url); // Now, this is when we're calling the method accordingly
    }
        private void openBrowser(String url) {
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new URI(url));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else {
            System.out.println("Desktop is not supported on this platform.");
        }
    }
}