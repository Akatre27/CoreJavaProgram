package Program;
import java.util.*; 
import java.io.*; 
public class OpenNotepad {

	public static void main(String[] args) {
		  Runtime rs = Runtime.getRuntime();      
		  try {    
			  rs.exec("calculator");   
			  }   
		  catch (IOException e)
		  {       System.out.println(e); 

	}

}
}
