package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import javax.swing.table.JTableHeader;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.components.Scrollpane;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomTableCellRenderer;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomTableModel;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

@SuppressWarnings({ "unchecked", "rawtypes" })
public class PanelRechercheCriteres extends JPanel {

    private JTable jTable;
    private TableRowSorter rowSorter;
    private JTextField jtfFilter = new JTextField();
    private Traitements donnees;

    /**
     * Panneau de description associé.
     * <p>
     * Ce panneau est utilisé pour afficher des informations supplémentaires sur le
     * type de graphique sélectionné.
     * </p>
     */
    private PanelDescription panelDescription;

    public PanelRechercheCriteres(List<String> list) {
        jTable = new JTable(new CustomTableModel(list));
        rowSorter = new TableRowSorter<>(jTable.getModel());

        setOpaque(true);
        setPreferredSize(new Dimension(360, 60));
        setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurElements()));

        jTable.setRowSorter(rowSorter);
        jTable.setDefaultRenderer(jTable.getColumnClass(0), new CustomTableCellRenderer());

        jTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = jTable.rowAtPoint(e.getPoint());
                int col = jTable.columnAtPoint(e.getPoint());
                if (row >= 0 && col >= 0) {
                    String value = (String) jTable.getValueAt(row, col);

                    if (donnees.getDomaineThematique().contains(value)) {
                        panelDescription.ajoutDomaineThematique(value);
                    } else if (donnees.getRegions().contains(value)) {
                        panelDescription.ajoutRegion((String) value);
                    } else if (donnees.getDepartements().contains(value)) {
                        panelDescription.ajoutDepartement((String) value);
                    }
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

    /**
     * Récupère le panneau de description.
     * <p>
     * Met à jour le panneau de description avec une nouvelle instance fournie.
     * </p>
     *
     * @param newPanelDescription {@code PanelDescription} correspondant au nouveau
     *                            panneau de description
     */
    public void setPanelDesc(PanelDescription newPanelDescription) {
        panelDescription = newPanelDescription;
    }

    public void setDonnees(Traitements donnees) {
        this.donnees = donnees;
    }
}