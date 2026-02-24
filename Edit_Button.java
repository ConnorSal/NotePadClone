public class Edit_Button
{
            GUI gui;

    public Edit_Button(GUI gui)
    {
        this.gui = gui;
    }

    public void Undo()
    {
        gui.un.undo();
    }

    public void Redo()
    {
        gui.un.redo();
    }


}