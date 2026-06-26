package StringBuildrandBuffer;

public class CountOccurencesOfGivenCharacterInaString {
	public static void main(String[] args) {
		String str="Helllol";
		int ch='l';
		int count=0;
		for(char x:str.toCharArray()) {
			if(x==ch) {
				count++;
			}
		}
		System.out.println(count);
	}

}
