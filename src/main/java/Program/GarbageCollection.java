package Program;

public class GarbageCollection {

	public static void main(String[] args) {
		 Runtime rs =  Runtime.getRuntime();     //Gets current JVM instance
		 System.out.println("Free memory in JVM before Garbage Collection = "+rs.freeMemory()); //Returns available memory    
		 rs.gc();      //Requests garbage collection
		 System.out.println("Free memory in JVM after Garbage Collection = "+rs.freeMemory()); 
	}

}
