import java.awt.Color;

public class Customize_Button
{
    GUI gui;

    public Customize_Button(GUI gui)
    {
        this.gui = gui;
    }

    public void ChangeColor(String color)
    {
        switch(color)
        {
            case "Light":
                 gui.textArea.setBackground(new Color(224, 224, 224));
                 gui.textArea.setForeground(Color.black);//foreground = text color

                 gui.menuBar.setBackground(Color.white);
                 gui.menuFile.setForeground(Color.black);
                 gui.menuEdit.setForeground(Color.black);
                 gui.menuFormat.setForeground(Color.black);
                 gui.menuCustomize.setForeground(Color.black);
                  break;
            case "Dark":
                 gui.textArea.setBackground(new Color(32, 32, 32));
                 gui.textArea.setForeground(Color.white);

                 gui.menuBar.setBackground(new Color(16, 16, 16));
                 gui.menuFile.setForeground(Color.white);
                 gui.menuEdit.setForeground(Color.white);
                 gui.menuFormat.setForeground(Color.white);
                 gui.menuCustomize.setForeground(Color.white);
                  break;
            case "CyberPunk":
                 gui.textArea.setBackground(new Color(11, 0, 27));
                 gui.textArea.setForeground(new Color(15, 149, 149));

                 gui.menuBar.setBackground(new Color(193, 70, 90));
                 gui.menuFile.setForeground(new Color(83, 235, 228));
                 gui.menuEdit.setForeground(new Color(83, 235, 228));
                 gui.menuFormat.setForeground(new Color(83, 235, 228));
                 gui.menuCustomize.setForeground(new Color(83, 235, 228));
                  break;

        }
    }
}