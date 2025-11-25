import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class ShapeCreationApp extends Frame implements ActionListener {

    Button circleBtn, squareBtn, rectBtn, triBtn, ovalBtn;
    Button pentagonBtn, hexagonBtn, starBtn, diamondBtn, paraBtn;
    Button clearBtn;

    String shapeToDraw = "";
    Random rand = new Random();

    public ShapeCreationApp() {

        setTitle("Shape Creation App - AWT");
        setSize(1400, 600);   // wider window for horizontal buttons
        setLayout(null);
        setBackground(new Color(240, 255, 255));

        // Center window
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((d.width - getWidth()) / 2, (d.height - getHeight()) / 2);

        // Buttons (sequence unchanged)
        circleBtn = new Button("Circle");
        squareBtn = new Button("Square");
        rectBtn = new Button("Rectangle");
        triBtn = new Button("Triangle");
        ovalBtn = new Button("Oval");
        pentagonBtn = new Button("Pentagon");
        hexagonBtn = new Button("Hexagon");
        starBtn = new Button("Star");
        diamondBtn = new Button("Diamond");
        paraBtn = new Button("Parallelogram");
        clearBtn = new Button("Clear");  // last

        // ---------- HORIZONTAL PLACEMENT ----------
        int x = 20;      // starting point
        int y = 80;      // same vertical line
        int w = 110;     // width per button
        int h = 35;
        int gap = 10;

        Button[] btns = {
            circleBtn, squareBtn, rectBtn, triBtn, ovalBtn,
            pentagonBtn, hexagonBtn, starBtn, diamondBtn, paraBtn,
            clearBtn
        };

        for (Button b : btns) {
            b.setBounds(x, y, w, h);
            x += w + gap;    // move next button to the right
            add(b);
            b.addActionListener(this);
        }

        // Colors
        circleBtn.setBackground(new Color(255, 180, 180));
        squareBtn.setBackground(new Color(180, 255, 180));
        rectBtn.setBackground(new Color(180, 180, 255));
        triBtn.setBackground(new Color(255, 220, 150));
        ovalBtn.setBackground(new Color(220, 150, 255));
        pentagonBtn.setBackground(new Color(255, 200, 200));
        hexagonBtn.setBackground(new Color(200, 255, 200));
        starBtn.setBackground(new Color(200, 200, 255));
        diamondBtn.setBackground(new Color(255, 210, 255));
        paraBtn.setBackground(new Color(210, 255, 255));
        clearBtn.setBackground(new Color(255, 240, 120));

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object src = e.getSource();

        if (src == circleBtn) shapeToDraw = "circle";
        else if (src == squareBtn) shapeToDraw = "square";
        else if (src == rectBtn) shapeToDraw = "rectangle";
        else if (src == triBtn) shapeToDraw = "triangle";
        else if (src == ovalBtn) shapeToDraw = "oval";

        else if (src == pentagonBtn) shapeToDraw = "pentagon";
        else if (src == hexagonBtn) shapeToDraw = "hexagon";
        else if (src == starBtn) shapeToDraw = "star";
        else if (src == diamondBtn) shapeToDraw = "diamond";
        else if (src == paraBtn) shapeToDraw = "parallelogram";

        else if (src == clearBtn) shapeToDraw = "clear";

        repaint();
    }

    @Override
    public void paint(Graphics g) {

        int x = 300;
        int y = 250;

        // Random color for shapes
        g.setColor(new Color(rand.nextInt(255), rand.nextInt(255), rand.nextInt(255)));

        switch (shapeToDraw) {

            case "circle":
                g.fillOval(x, y, 150, 150);
                break;

            case "square":
                g.fillRect(x, y, 150, 150);
                break;

            case "rectangle":
                g.fillRect(x, y, 220, 130);
                break;

            case "triangle":
                int[] TX = {x + 75, x + 150, x};
                int[] TY = {y, y + 150, y + 150};
                g.fillPolygon(TX, TY, 3);
                break;

            case "oval":
                g.fillOval(x, y, 230, 150);
                break;

            case "pentagon":
                int[] PX = {x + 100, x + 170, x + 140, x + 60, x + 30};
                int[] PY = {y, y + 60, y + 150, y + 150, y + 60};
                g.fillPolygon(PX, PY, 5);
                break;

            case "hexagon":
                int[] HX = {x + 60, x + 140, x + 200, x + 140, x + 60, x};
                int[] HY = {y, y, y + 80, y + 150, y + 150, y + 80};
                g.fillPolygon(HX, HY, 6);
                break;

            case "star":
                int[] SX = {
                    x + 75, x + 90, x + 150, x + 100, x + 120,
                    x + 75, x + 30, x + 50, x, x + 60
                };
                int[] SY = {
                    y, y + 60, y + 60, y + 90, y + 150,
                    y + 110, y + 150, y + 90, y + 60, y + 60
                };
                g.fillPolygon(SX, SY, 10);
                break;

            case "diamond":
                int[] DX = {x + 75, x + 150, x + 75, x};
                int[] DY = {y, y + 75, y + 150, y + 75};
                g.fillPolygon(DX, DY, 4);
                break;

            case "parallelogram":
                int[] PRX = {x + 50, x + 200, x + 150, x};
                int[] PRY = {y, y, y + 150, y + 150};
                g.fillPolygon(PRX, PRY, 4);
                break;

            case "clear":
                g.setColor(getBackground());
                g.fillRect(100, 200, 1000, 330);
                break;
        }
    }

    public static void main(String[] args) {
        new ShapeCreationApp();
    }
}
