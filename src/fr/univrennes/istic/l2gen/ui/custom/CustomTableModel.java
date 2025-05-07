package src.fr.univrennes.istic.l2gen.ui.custom;

import java.util.List;

import javax.swing.table.AbstractTableModel;

public class CustomTableModel extends AbstractTableModel {

    private String[] columnNames = { "Critères de sélection" };
    private String[][] data;

    public CustomTableModel(List<String> list) {
        data = new String[list.size()][1];
        for (int i = 0; i < list.size(); i++) {
            String[] item = new String[1];
            item[0] = list.get(i);
            data[i] = item;
        }
    }

    @SuppressWarnings("rawtypes")
    private final Class[] columnClass = new Class[] {
            String.class
    };

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return columnClass[columnIndex];
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public int getRowCount() {
        return data.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return data[rowIndex][columnIndex];
    }

}
