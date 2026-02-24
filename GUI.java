import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.event.UndoableEditEvent;
import javax.swing.event.UndoableEditListener;
import javax.swing.undo.UndoManager;

public class GUI implements ActionListener
{
    JFrame window;

    //Text Area
    JTextArea textArea;
    JScrollPane scrollPane;
    boolean wordWrapOn;

    //Top Menu Bar
    JMenuBar menuBar;
    JMenu menuFile, menuEdit, menuFormat, menuCustomize;

    //File Menu
    JMenuItem iNew, iOpen, iSave, iSaveAs, iExit;

    //Edit Menu
    JMenuItem iUndo, iRedo;

    //Format Menu
    JMenuItem iWrap, iFontArial, iFontCSMS, iFontTNR, iFontSize8, iFontSize12, iFontSize16, iFontSize20, iFontSize24, iFontSize28, iFontSize32;
    JMenu menuFont, menuFontSize;

    //Customize Menu
    JMenuItem iColor1, iColor2, iColor3;

    File_Button file = new File_Button(this);
    Format_Button format = new Format_Button(this);
    Edit_Button edit = new Edit_Button(this);
    Customize_Button customize = new Customize_Button(this);

    UndoManager un = new UndoManager();

    public static void main(String[] args)
    {
        new GUI();
    }

    public GUI()
    {
        CreateWindow();
        CreateTextArea();
        CreateMenuBar();
        CreateFileMenu();
        CreateFormatMenu();
        CreateEditMenu();
        CreateCustomizeMenu();

        format.selectedFont = "Arial"; //Default font
        format.CreateFont(16); //Default size
        format.WordWrap(); //Word wrap on by default
        customize.ChangeColor("Light"); //Default color
        window.setVisible(true);
    }

    public void CreateWindow()
    {
        window = new JFrame("Notepad");
        window.setSize(800, 600); //size of window
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void CreateTextArea()
    {
        textArea = new JTextArea();

        textArea.getDocument().addUndoableEditListener(new UndoableEditListener() 
        {
            public void undoableEditHappened(UndoableEditEvent e) 
            {
                un.addEdit(e.getEdit());
            }
        });

        scrollPane = new JScrollPane(textArea, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        window.add(scrollPane);
    }

    public void CreateMenuBar()
    {
        menuBar = new JMenuBar();

        menuFile = new JMenu("File");
        menuBar.add(menuFile);

        menuEdit = new JMenu("Edit");
        menuBar.add(menuEdit);

        menuFormat = new JMenu("Format");
        menuBar.add(menuFormat);

        menuCustomize = new JMenu("Customize");
        menuBar.add(menuCustomize);

        window.setJMenuBar(menuBar);

        menuBar.setBorderPainted(false);
    }

    public void CreateFileMenu()
    {
        iNew = new JMenuItem("New");
        iNew.addActionListener(this);
        iNew.setActionCommand("New");
        menuFile.add(iNew);

        iOpen = new JMenuItem("Open");
        iOpen.addActionListener(this);
        iOpen.setActionCommand("Open");
        menuFile.add(iOpen);

        iSave = new JMenuItem("Save");
        iSave.addActionListener(this);
        iSave.setActionCommand("Save");
        menuFile.add(iSave);

        iSaveAs = new JMenuItem("Save As");
        iSaveAs.addActionListener(this);
        iSaveAs.setActionCommand("Save As");
        menuFile.add(iSaveAs);

        iExit = new JMenuItem("Exit");
        iExit.addActionListener(this);
        iExit.setActionCommand("Exit");
        menuFile.add(iExit);

    }

        public void CreateFormatMenu()
    {
        iWrap = new JMenuItem("Word Wrap: Off");
        iWrap.addActionListener(this);
        iWrap.setActionCommand("Word Wrap");
        menuFormat.add(iWrap);

        menuFont = new JMenu("Font");
        menuFormat.add(menuFont);

        iFontArial = new JMenuItem("Arial");
        iFontArial.addActionListener(this);
        iFontArial.setActionCommand("Arial");
        menuFont.add(iFontArial);

        iFontCSMS = new JMenuItem("Comic Sans MS");
        iFontCSMS.addActionListener(this);
        iFontCSMS.setActionCommand("Comic Sans MS");
        menuFont.add(iFontCSMS);

        iFontTNR = new JMenuItem("Times New Roman");
        iFontTNR.addActionListener(this);
        iFontTNR.setActionCommand("Times New Roman");
        menuFont.add(iFontTNR);

        menuFontSize = new JMenu("Font Size");
        menuFormat.add(menuFontSize);

        iFontSize8 = new JMenuItem("8");
        iFontSize8.addActionListener(this);
        iFontSize8.setActionCommand("size8");
        menuFontSize.add(iFontSize8);

        iFontSize12 = new JMenuItem("12");
        iFontSize12.addActionListener(this);
        iFontSize12.setActionCommand("size12");
        menuFontSize.add(iFontSize12);

        iFontSize16 = new JMenuItem("16");
        iFontSize16.addActionListener(this);
        iFontSize16.setActionCommand("size16");
        menuFontSize.add(iFontSize16);

        iFontSize20 = new JMenuItem("20");
        iFontSize20.addActionListener(this);
        iFontSize20.setActionCommand("size20");
        menuFontSize.add(iFontSize20);

        iFontSize24 = new JMenuItem("24");
        iFontSize24.addActionListener(this);
        iFontSize24.setActionCommand("size24");
        menuFontSize.add(iFontSize24);

        iFontSize28 = new JMenuItem("28");
        iFontSize28.addActionListener(this);
        iFontSize28.setActionCommand("size28");
        menuFontSize.add(iFontSize28);

        iFontSize32 = new JMenuItem("32");
        iFontSize32.addActionListener(this);
        iFontSize32.setActionCommand("size32");
        menuFontSize.add(iFontSize32);

    }

    public void CreateEditMenu()
    {
        iUndo = new JMenuItem("Undo");
        iUndo.addActionListener(this);
        iUndo.setActionCommand("Undo");
        menuEdit.add(iUndo);

        iRedo = new JMenuItem("Redo");
        iRedo.addActionListener(this);
        iRedo.setActionCommand("Redo");
        menuEdit.add(iRedo);
    }

    public void CreateCustomizeMenu()
    {
        iColor1 = new JMenuItem("Light");
        iColor1.addActionListener(this);
        iColor1.setActionCommand("Light");
        menuCustomize.add(iColor1);
        
        iColor2 = new JMenuItem("Dark");
        iColor2.addActionListener(this);
        iColor2.setActionCommand("Dark");
        menuCustomize.add(iColor2);

        iColor3 = new JMenuItem("CyberPunk");
        iColor3.addActionListener(this);
        iColor3.setActionCommand("CyberPunk");
        menuCustomize.add(iColor3);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        String command = e.getActionCommand();

        switch(command)
        {
            //File
            case "New": file.newFile(); break;
            case "Open": file.Open(); break;
            case "Save": file.Save(); break;
            case "Save As": file.SaveAs(); break;
            case "Exit": file.Exit(); break;

            //Format
            case "Word Wrap": format.WordWrap(); break;

            case "Arial": format.SetFont(command); break;
            case "Comic Sans MS": format.SetFont(command); break;
            case "Times New Roman": format.SetFont(command); break;

            case "size8": format.CreateFont(8); break;
            case "size12": format.CreateFont(12); break;
            case "size16": format.CreateFont(16); break;
            case "size20": format.CreateFont(20); break;
            case "size24": format.CreateFont(24); break;
            case "size28": format.CreateFont(28); break;
            case "size32": format.CreateFont(32); break;

            //Edit
            case "Undo": edit.Undo(); break;
            case "Redo": edit.Redo(); break;

            //Customize
            case "Light": customize.ChangeColor(command); break;
            case "Dark": customize.ChangeColor(command); break;
            case "CyberPunk": customize.ChangeColor(command); break;
            
        }
    }

}