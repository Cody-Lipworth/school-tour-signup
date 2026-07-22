package dvttask;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;

import com.toedter.calendar.JDateChooser;

public class SchoolTour extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtNameSurname;
	private JLabel lblNameError;
	private JDateChooser dateChooser;
	private JLabel lblDateError;
	private JSpinner spnGrade;
	private JCheckBox chkParent;
	private JButton btnSignUp;
	private JLabel lblSuccess;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SchoolTour frame = new SchoolTour();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public SchoolTour() {
		setTitle("School Tour Sign Up");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 691, 380);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(12, 12, 12, 12));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		Font labelFont = new Font("SansSerif", Font.BOLD, 14);
		Font smallFont = new Font("SansSerif", Font.PLAIN, 12);

		// Heading
		JLabel lblHeading = new JLabel("Sign up for a School Tour");
		lblHeading.setFont(new Font("SansSerif", Font.BOLD, 18));
		lblHeading.setBounds(16, 10, 300, 28);
		contentPane.add(lblHeading);

		// Name & Surname
		JLabel lblName = new JLabel("Name & Surname:");
		lblName.setFont(labelFont);
		lblName.setBounds(16, 56, 160, 22);
		contentPane.add(lblName);

		txtNameSurname = new JTextField();
		txtNameSurname.setBounds(180, 56, 340, 24);
		contentPane.add(txtNameSurname);

		lblNameError = new JLabel("");
		lblNameError.setForeground(new Color(180, 0, 0));
		lblNameError.setFont(smallFont);
		lblNameError.setBounds(180, 82, 340, 18);
		contentPane.add(lblNameError);

		// Tour Date
		JLabel lblDate = new JLabel("Tour Date (Weekend):");
		lblDate.setFont(labelFont);
		lblDate.setBounds(16, 112, 180, 22);
		contentPane.add(lblDate);

		dateChooser = new JDateChooser();
		dateChooser.setBounds(180, 112, 160, 24);
		dateChooser.setDateFormatString("yyyy-MM-dd");
		contentPane.add(dateChooser);

		lblDateError = new JLabel("");
		lblDateError.setForeground(new Color(180, 0, 0));
		lblDateError.setFont(smallFont);
		lblDateError.setBounds(180, 138, 340, 18);
		contentPane.add(lblDateError);

		// Grade (8..12)
		JLabel lblGrade = new JLabel("Grade:");
		lblGrade.setFont(labelFont);
		lblGrade.setBounds(16, 176, 160, 22);
		contentPane.add(lblGrade);

		spnGrade = new JSpinner(new SpinnerNumberModel(8, 8, 12, 1));
		spnGrade.setBounds(180, 176, 60, 24);
		contentPane.add(spnGrade);

		// Bringing a parent
		chkParent = new JCheckBox("Bringing a parent/guardian");
		chkParent.setBounds(16, 216, 240, 24);
		contentPane.add(chkParent);

		// Sign Up
		btnSignUp = new JButton("Sign Up");
		btnSignUp.setBounds(16, 260, 100, 28);
		btnSignUp.setBorder(BorderFactory.createRaisedBevelBorder());
		contentPane.add(btnSignUp);

		// Success label
		lblSuccess = new JLabel("");
		lblSuccess.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblSuccess.setForeground(new Color(0, 130, 0));
		lblSuccess.setBounds(16, 294, 669, 22);
		contentPane.add(lblSuccess);

		btnSignUp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblNameError.setText("");
				lblDateError.setText("");
				lblSuccess.setText("");

				String fullName = txtNameSurname.getText();
				Date selectedDate = dateChooser.getDate();
				int grade = ((Integer) spnGrade.getValue()).intValue();
				boolean bringingParent = chkParent.isSelected();

				TourValidator v = new TourValidator();

				
				lblNameError.setText(v.validateFullName(fullName));
				lblDateError.setText(v.validateFutureWeekend(selectedDate));
				
				if (v.isAllValid()) {
					String parentText = "without a parent/guardian";
					if (bringingParent) {
						parentText = "with a parent/guardian";
					}
					String dateText = "";
					if (selectedDate != null) {
						LocalDate d = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
						dateText = d.toString();
					}
					lblSuccess.setText("Signed up successfully: " + fullName.trim()
						+ " | Grade " + grade
						+ " | Date " + dateText
						+ " | " + parentText);
				}
			}
		});
	}
}