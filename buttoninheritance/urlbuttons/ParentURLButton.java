package buttoninheritance.urlbuttons;

import javax.swing.JButton;
import java.awt.Color; 
import java.awt.Dimension;


// Parent class: URL Buttons

public class ParentURLButton extends JButton { 
    protected String url;

    public ParentURLButton(String text, String url){
        this(text, url, null);
    } // Call the other constructor with a null color to avoid duplication (might change later not sure)

    public ParentURLButton(String text, String url, Color colorSomething) {
        super(text);
        this.url = url;
        setActionCommand(this.url);  // setting the action command to the url for the ActionURL class to use
        setPreferredSize(new Dimension(150, 100));
    }

    protected void reNameButton(String name) {
        this.setText(name);
    }

}
