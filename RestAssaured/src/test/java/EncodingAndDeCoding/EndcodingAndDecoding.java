package EncodingAndDeCoding;

import java.util.Base64;

import org.testng.annotations.Test;

public class EndcodingAndDecoding {

	@Test
	public void sampleTest() {
		String encodeData = new String(Base64.getEncoder().encode("ABC".getBytes()));
		System.out.println(encodeData);
		
		String encodeData1 = new String(Base64.getEncoder().encode("rmgyantra:rmgy@9999".getBytes()));
		System.out.println(encodeData1);
		
//		String decodeData = new String(Base64.getDecoder().decode("QUJD".getBytes()));
//		System.out.println(encodeData);
		
		String decodeData = new String(Base64.getDecoder().decode(encodeData.getBytes()));
		System.out.println(encodeData);
		
		String decodeData = new String(Base64.getDecoder().decode(encodeData1.getBytes()));
		System.out.println(encodeData1);
	}
}
