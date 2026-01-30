package panCardMock;

import org.junit.Assert;
import org.mockito.Mockito;

class PANCard{
	//BUSINESS LIB,IT IS NON STATIC BECOZ I WANT TO GET ITS OBJ
	public String isvalid(String panCard) {
		if(panCard.matches("[A-Z]{5}[0-9]{4}[A-Z]")==true) {
			return "is valid pan";
		}
		else {
			return "is invalid pan";
		}
	}
	public static PANCard getMockObject() {
		PANCard mocobj=Mockito.mock(PANCard.class);
		Mockito.when(mocobj.isvalid("ABCDE123A")).thenReturn("valid PAN card");
		Mockito.when(mocobj.isvalid("ABCDE123B")).thenReturn("valid PAN card");
		Mockito.when(mocobj.isvalid("ABCDE123C")).thenReturn("Invalid PAN card");

		     
		     return mocobj;
	}
}



public class MockingTest {
	public static void main(String[] args) {
		
	PANCard obj=PANCard.getMockObject();
	//System.out.println(obj.isvalid("ABCDE123A"));
	Assert.assertEquals(obj.isvalid("ABCDE123D"), "valid pan card");
	}

}
