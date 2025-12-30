package a06.e2;

import javax.swing.*;
import java.util.*;
import java.awt.*;

public class GUI extends JFrame {
    
    private final Map<Position, JButton> cells = new HashMap<>();
    private final Logics logics;
    
    public GUI(int size) {
        this.logics = new LogicsImpl(size);

        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(100*size, 100*size);
        
        JPanel main = new JPanel(new BorderLayout());
        JPanel panel = new JPanel(new GridLayout(size,size));
        this.getContentPane().add(main);
        main.add(BorderLayout.CENTER, panel);
        JButton fire = new JButton("Fire");
        main.add(BorderLayout.SOUTH, fire);
        fire.addActionListener(e -> {
            if(!logics.fire()) {
                fire.setEnabled(false);
            };
            update(logics.getValues());
        });

        for (int i=0; i<size; i++){
            for (int j=0; j<size; j++){
                final JButton jb = new JButton(" ");
                this.cells.put(new Position(j, i), jb);
                panel.add(jb);
            }
        }
        update(logics.getValues());
        this.setVisible(true);
    }

    private void update(Map<Position, Integer> values) {
        for (final var entry: values.entrySet()) {
            cells.get(entry.getKey()).setText(entry.getValue() != 0 ? Integer.toString(entry.getValue()) : " ");
        }
    }
}
