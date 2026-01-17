package ds1;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class Affiche extends JFrame {
	private JTable jt;
	private DefaultTableModel tableModel;
	private Connection connection;

	public Affiche() {
		this.setSize(900, 500);
		this.setTitle("Liste des livres");
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);


		connectToDatabase();
		tableModel = new DefaultTableModel(new Object[]{"ID", "Nom", "Quantité", "Locale"}, 0);
		jt = new JTable(tableModel);

		jt.getModel().addTableModelListener(e -> {
			int row = e.getFirstRow();
			int column = e.getColumn();
			if (column == 2 || column == 3) {
				updateDatabase(row);
			}
		});

		loadTableData();


		this.add(new JScrollPane(jt));
	}

	private void connectToDatabase() {
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ds1", "root", "");
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Connexion  échouée", "Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void loadTableData() {
		try (Statement stmt = connection.createStatement()) {
			ResultSet rs = stmt.executeQuery("SELECT * FROM Livres");
			while (rs.next()) {
				tableModel.addRow(new Object[]{
						rs.getInt("id"),
						rs.getString("nom"),
						rs.getDouble("quantite"),
						rs.getString("locale")
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void updateDatabase(int row) {
		int id = (int) tableModel.getValueAt(row, 0);
		double quantite = (double) tableModel.getValueAt(row, 2);
		String locale = (String) tableModel.getValueAt(row, 3);

		try (PreparedStatement stmt = connection.prepareStatement("UPDATE Livres SET quantite = ?, locale = ? WHERE id = ?")) {
			stmt.setDouble(1, quantite);
			stmt.setString(2, locale);
			stmt.setInt(3, id);
			stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new Affiche().setVisible(true));
	}
}
