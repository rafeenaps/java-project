package newpackage;

public class StringPg {

	public static void main(String[] args) {
	  String s="Hello";
	  String s1="Aug batch";
	  String s2="hello";
	  System.out.println(s+s1);
	  
	  
	  //concat()
	  System.out.println(s.concat(s1));
	   //equals
	  
	  System.out.println(s.equals(s2));
      System.out.println(s.equalsIgnoreCase(s2));
      
      //toUpperCASE & tOlOWERCASE
      System.out.println(s2.toUpperCase());
      System.out.println(s.toLowerCase());
      
      //length()
      
      System.out.println(s.length());
      
      //contains()
      
      System.out.println(s1.contains(s));
      System.out.println(s.contains("Hello"));
      
      //trim
      String s3="       hi";
      System.out.println(s3);
      System.out.println(s3.trim());	
      
      //replace
      String s4="Hello World";
      System.out.println(s4.replace("Hello","Hi"));
      
      //startsWith() & endsWith()
      System.out.println(s4.startsWith("Hello"));
      System.out.println(s4.endsWith("World"));
      
      //toCharArray
       char[] cArray= s4.toCharArray();// h e l l o
       
       //for each loop
       
       for(char temp:cArray) //temp=cArray
       {
    	   System.out.println(temp);
       }
        //split()
       
       String greet="Welcome to Luminar";
       String[] grt=greet.split(" ");
        for (String temp:grt)
        {
        	System.out.println(temp);
        }
        
      
       
       
       
       
       
       
       
       
       
       
       
       
       
    
      
	}

}
