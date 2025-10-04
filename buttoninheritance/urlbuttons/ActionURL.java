package buttoninheritance.urlbuttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 
import java.io.IOException; // now we will use these for the pop-ups
import java.net.URISyntaxException; // same here
import java.net.URI;
import java.awt.Desktop;

public class ActionURL implements ActionListener {
    @Override // implementing the actionPerformed method from ActionListener interface
    public void actionPerformed(ActionEvent e) { // transferring the logic of OpenBrowser to here, following SRP
        String url = e.getActionCommand(); 
        openBrowser(url); // Now, this is when we're calling the method accordingly
    }
        private void openBrowser(String url) { // neeed to implement the pop-ups here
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