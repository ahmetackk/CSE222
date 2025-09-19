import java.util.Map;

public class encryptor {
	private Map<Character, Map<Character, Character>> map;
	private String key;
	private String keystream = "";
	private String plain_text;
	private String cipher_text = "";
	
	public encryptor(Map<Character, Map<Character, Character>> _map, String _key, String text) {
		map = _map;
		key = _key;
		plain_text = text;
	}
	
	public void encrypt() {
		// do not edit this method
		generate_keystream();
		generate_cipher_text();
	}
	
	private void generate_keystream() {
		int i = 0;
		// while the keystream is shorter than the plain text, add the key to the keystream
		while (keystream.length() < plain_text.length()) {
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
	
	private void generate_cipher_text() {
		// for each letter in the plain text, find the corresponding letter in the map and add it to the cipher text
		for (int i = 0; i < plain_text.length(); i++) {
			char c = plain_text.charAt(i);
			char k = keystream.charAt(i);
			cipher_text += map.get(c).get(k);
		}
	}

	public String get_keystream() {
		// return the keystream
		return keystream;
	}
	
	public String get_cipher_text() {
		// return the cipher text
		return cipher_text;
	}
}
