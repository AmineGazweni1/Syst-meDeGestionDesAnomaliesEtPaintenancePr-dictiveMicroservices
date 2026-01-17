package ds1;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Recherche extends JFrame {

	JLabel lb_recherche = new JLabel("Saisir l'id de l'article");
	JTextField tf_rech = new JTextField(15);
	JButton btnrech = new JButton("Recherche");
	JLabel lb_id = new JLabel("Id");
	JLabel lb_nom = new JLabel("Nom");
	JLabel lb_quantite = new JLabel("Quantite");
	JLabel lb_locale = new JLabel("Locale");
	JTextField tf_id = new JTextField(15);
	JTextField tf_nom = new JTextField(15);
	JTextField tf_quantite= new JTextField(15);
	JTextField tf_locale = new JTextField(15);

	Recherche() {
		this.setSize(700, 400);
		this.setTitle("Liste des articles");
		this.setResizable(false);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.setLayout(new BorderLayout());

		JPanel p1 = new JPanel();
		p1.add(lb_recherche);
		p1.add(tf_rech);
		p1.add(btnrech);

		this.add(p1, BorderLayout.NORTH);

		JPanel p2 = new JPanel();
		p2.setLayout(null);
		lb_id.setBounds(100, 10, 250, 25);
		p2.add(lb_id);
		tf_id.setBounds(100, 40, 250, 25);
		p2.add(tf_id);
		tf_id.setEditable(false);
		lb_nom.setBounds(100, 70, 250, 25);
		p2.add(lb_nom);
		tf_nom.setBounds(100, 100, 250, 25);
		p2.add(tf_nom);
		lb_quantite.setBounds(100, 130, 250, 25);
		p2.add(lb_quantite);
		tf_quantite.setBounds(100, 160, 250, 25);
		p2.add(tf_quantite);
		lb_locale.setBounds(100, 190, 250, 25);
		p2.add(lb_locale);
		tf_locale.setBounds(100, 210, 250, 25);
		p2.add(tf_locale);


		this.add(p2, BorderLayout.CENTER);

		/**
		  rechercher l'id saisie dans la zone de recherche tfrech,
		  lors de l'appuie sur le bouton rechercher
		  et afficher les données de l'element trouvé dans les zones de saisies
		  (5 points)

		 */

	}
}
