package ds1;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class Principale extends JFrame {

	JSplitPane jsp = new JSplitPane();
	JButton btnrecherche = new JButton("Recherche article");
	JButton btnaffiche = new JButton("Liste articles");

	JDesktopPane desktop;

	public Principale() {

		this.setTitle("Inventaire");
		this.setSize(1100, 700);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);

		JPanel p1 = new JPanel();
		p1.setLayout(new GridLayout(2, 1));
		p1.add(btnaffiche);
		p1.add(btnrecherche);

		JPanel pg = new JPanel();
		pg.add(p1);
		jsp.setLeftComponent(pg);

		desktop = new JDesktopPane();
		jsp.setRightComponent(desktop);

		this.add(jsp);

		btnaffiche.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				JInternalFrame internalFrame = new JInternalFrame("Liste des livres", true, true, true, true);
				Affiche a = new Affiche();
				a.setSize(800, 500);
				internalFrame.add(a);
				internalFrame.setSize(800, 500);
				internalFrame.setVisible(true);
				desktop.add(internalFrame);
				try {
					internalFrame.setSelected(true);
				} catch (java.beans.PropertyVetoException e) {
					e.printStackTrace();
				}
			}
		});

		btnrecherche.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				// Créer un nouveau JInternalFrame pour la recherche d'articles
				JInternalFrame internalFrame = new JInternalFrame("Recherche article", true, true, true, true);
				Recherche recherche = new Recherche();
				recherche.setSize(800, 500);
				internalFrame.add(recherche);
				internalFrame.setSize(800, 500);
				internalFrame.setVisible(true);
				desktop.add(internalFrame);
				try {
					internalFrame.setSelected(true);
				} catch (java.beans.PropertyVetoException e) {
					e.printStackTrace();
				}
			}
		});
	}

	public static void main(String[] args) {
		new Principale().setVisible(true);
	}
}
