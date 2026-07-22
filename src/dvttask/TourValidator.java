package dvttask;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class TourValidator {

	private boolean allValid = true;

	
	public boolean isAllValid() {
		return allValid;
	}

	
	 
	public String validateFullName(String fullName) {
		//presence check
		if (fullName == null) {
			allValid = false;
			return "Please enter your name and surname.";
		}
		//format check
		String trimmed = fullName.trim();
		if (trimmed.isEmpty()) {
			allValid = false;
			return "Please enter your name and surname.";
		}

		String[] parts = trimmed.split("\\s+");
		if (parts.length < 2) {
			allValid = false;
			return "Enter at least a first name and a surname.";
		}

		//type check
		for (int i = 0; i < parts.length; i++) {
			if (!parts[i].matches("[A-Za-z]+(-[A-Za-z]+)?")) {
				allValid = false;
				return "Names may contain letters, spaces, and one hyphen (e.g., Anne-Marie).";
			}
		}

		return "";
	}

	
	public String validateFutureWeekend(Date chosen) {
		//presence check
		if (chosen == null) {
			allValid = false;
			return "Please choose a tour date.";
		}

		LocalDate selected = chosen.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate today = LocalDate.now();

		//range check
		if (!selected.isAfter(today)) {
			allValid = false;
			return "Please choose a future date.";
		}

		//logic check
		DayOfWeek dow = selected.getDayOfWeek();
		if (dow != DayOfWeek.SATURDAY && dow != DayOfWeek.SUNDAY) {
			allValid = false;
			return "Tours run only on weekends (Saturday or Sunday).";
		}

		return "";
	}
}