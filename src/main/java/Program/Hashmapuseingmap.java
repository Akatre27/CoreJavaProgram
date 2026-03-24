package Program;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Hashmapuseingmap {

	public static void main(String[] args) {
	  Map<Integer, String> m= new HashMap<Integer, String>();
	  m.put(100,"Rajendra");   
	  m.put(101,"Lamror");   
	  m.put(102,"Technolamror"); 
	  for(Entry<Integer, String> mp:m.entrySet()){   
		  System.out.println(mp.getKey()+" "+mp.getValue());   
		  }    

	}

}
