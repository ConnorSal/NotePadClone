import java.awt.Font;

public class Format_Button
{
    GUI gui;
    Font arial, comicSansMS, timesNewRoman;
    String selectedFont;

    public Format_Button(GUI gui)
    {
        this.gui = gui;
    }
    public void WordWrap()
    {
        if (gui.wordWrapOn == false) 
        {
            gui.wordWrapOn = true;
            gui.textArea.setLineWrap(true);
            gui.textArea.setWrapStyleWord(true);//so line doesn't wrap in the middle of a word 
            gui.iWrap.setText("Word Wrap: On");
        }
        else if(gui.wordWrapOn == false)
        {
            gui.wordWrapOn = false;
            gui.textArea.setLineWrap(false);
            gui.textArea.setWrapStyleWord(false);//so line doesn't wrap in the middle of a word 
            gui.iWrap.setText("Word Wrap: Off");
        }
    }

    public void CreateFont(int fontSize)
    {
        arial = new Font("Arial", Font.PLAIN, fontSize);
        comicSansMS = new Font("Comic Sans MS", Font.PLAIN, fontSize);
        timesNewRoman = new Font("Times New Roman", Font.PLAIN, fontSize);

        SetFont(selectedFont);
    }

    public void SetFont(String font)
    {
        selectedFont = font;

        switch(selectedFont)
        {
            case "Arial": gui.textArea.setFont(arial); break;
            case "Comic Sans MS": gui.textArea.setFont(comicSansMS); break;
            case "Times New Roman": gui.textArea.setFont(timesNewRoman); break;
        }
    }


}