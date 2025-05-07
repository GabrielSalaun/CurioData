package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import javax.swing.table.JTableHeader;

import src.fr.univrennes.istic.l2gen.ui.components.Scrollpane;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomTableCellRenderer;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomTableModel;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

@SuppressWarnings({ "unchecked", "rawtypes" })
public class PanelRechercheCriteres extends JPanel {

    private JTable jTable = new JTable(new CustomTableModel(new ArrayList<>()));
    private TableRowSorter rowSorter = new TableRowSorter<>(jTable.getModel());
    private JTextField jtfFilter = new JTextField();

    public PanelRechercheCriteres() {

        setOpaque(true);
        setPreferredSize(new Dimension(360, 100));

        jTable.setRowSorter(rowSorter);
        jTable.setDefaultRenderer(jTable.getColumnClass(0), new CustomTableCellRenderer());

        jTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = jTable.rowAtPoint(e.getPoint());
                int col = jTable.columnAtPoint(e.getPoint());
                if (row >= 0 && col >= 0) {
                    Object value = jTable.getValueAt(row, col);

                    System.out.println(value);
                }
            }
        });

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Enter un critère: "), BorderLayout.WEST);
        panel.add(jtfFilter, BorderLayout.CENTER);
        panel.setBackground(UIManagerConfigurateur.getCouleurBackground3());

        jtfFilter.setBackground(UIManagerConfigurateur.getCouleurBackground1());
        jtfFilter.setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurBackground3()));

        Scrollpane scrollpane = new Scrollpane(jTable);

        setLayout(new BorderLayout());
        add(panel, BorderLayout.NORTH);
        add(scrollpane, BorderLayout.CENTER);

        jTable.setTableHeader(new JTableHeader());

        jtfFilter.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                String text = jtfFilter.getText();
                if (text.trim().length() == 0) {
                    rowSorter.setRowFilter(null);
                } else {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                String text = jtfFilter.getText();
                if (text.trim().length() == 0) {
                    rowSorter.setRowFilter(null);
                } else {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
        });
    }

    public JTable getTable() {
        return jTable;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.add(new PanelRechercheCriteres());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setResizable(false);
        frame.setVisible(true);
    }
}