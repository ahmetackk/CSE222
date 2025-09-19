import java.util.Locale;

public class preprocessor {
	private String initial_string;
	private String preprocessed_string;
		
	public preprocessor(String str) {
		initial_string = str;
		preprocessed_string = "";
	}

	public void preprocess() {
		// do not edit this method
		capitalize();
		clean();
	}
	
	private void capitalize() {
		// capitalize the string
		preprocessed_string = initial_string.toUpperCase(Locale.ENGLISH);
	}

	private void clean() {
		// remove all non-alphabetic characters
		preprocessed_string = preprocessed_string.replaceAll("[^A-Z]", "");
	}
	
	public String get_preprocessed_string() {
		// return the preprocessed string
		return preprocessed_string;
	}
}