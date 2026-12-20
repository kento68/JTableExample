import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EditableJTableExample {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Editable JTable Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 300);

            // テーブルデータとカラム名
            String[] columnNames = {"ID", "Name", "Occupation"};
            Object[][] data = {
                {"1", "Alice", "Engineer"},
                {"2", "Bob", "Designer"},
                {"3", "Charlie", "Manager"}
            };

            // DefaultTableModelでJTableを作成（編集可能）
            DefaultTableModel model = new DefaultTableModel(data, columnNames);
            JTable table = new JTable(model);

            // JScrollPaneに追加
            JScrollPane scrollPane = new JScrollPane(table);
            frame.add(scrollPane, BorderLayout.CENTER);

            frame.setVisible(true);
        });
    }
}
