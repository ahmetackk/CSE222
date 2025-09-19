import java.util.Map;
import java.util.Iterator;

public class decryptor {
	private Map<Character, Map<Character, Character>> map;
	private String key;
	private String keystream = "";
	private String plain_text = "";
	private String cipher_text;
	
	public decryptor(Map<Character, Map<Character, Character>> _map, String _key, String text) {
		map = _map;
		key = _key;
		cipher_text = text;
	}

	public void decrypt() {
		// do not edit this method
		generate_keystream();
		generate_plain_text();
	}
	
	private void generate_keystream() {
		int i = 0;
		// while the keystream is shorter than the cipher text, add the key to the keystream
		while (keystream.length() < cipher_text.length()) {
			// add letter by letter from the key to the keystream
			keystream += key.charAt(i);
			// if the keys letters are finished, start from the beginning
			if (i == key.length() - 1) {
				i = 0;
			} else {
				i++;
			}
		}
	}
	
	private void generate_plain_text() {
		// You must use map.get(x).keySet() with an iterator in this method

		// for each letter in the cipher text, find the corresponding letter in the map and add it to the plain text
		for (int i = 0; i < cipher_text.length(); i++) {
			char c = cipher_text.charAt(i);
			char k = keystream.charAt(i);
			// iterate through the map to find the corresponding letter
			Iterator<Character> it = map.get(k).keySet().iterator();
			// add the corresponding letter to the plain text
			while (it.hasNext()) {
				char key = it.next();
				if (map.get(k).get(key) == c) {
					plain_text += key;
					break;
				}
			}
		}
	}

	public String get_keystream() {
		// return the keystream
		return keystream;
	}
	
	public String get_plain_text() {
		// return the plain text
		return plain_text;
	}
}
