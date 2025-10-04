package buttoninheritance.urlbuttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 
import javax.swing.JOptionPane; // import to show pop-up messages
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
                // pop-up message to inform the user that the URL is being opened (optional implementation just for the sake of it)
                Desktop.getDesktop().browse(new URI(url));
                JOptionPane.showMessageDialog(null, "Opening URL: " + url); //  implementation of the pop-up
            } catch (Exception ex) {
                // show an error message if the string is not valid
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); // UI improvement
                // final implemetation of the error pop-up (final now)
            }
        } else {
            System.out.println("Desktop is not supported on this platform.");
        }
    }
}