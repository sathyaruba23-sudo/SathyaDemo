package builtinclasses;

public class S2stringbuffer {
public static void main(String[] args) {
	StringBuffer n = new StringBuffer("GoodMorning");
	System.out.println(n);
	System.out.println(n.replace(4,10, "night"));
	System.out.println(n.append("end"));
	
	System.out.println(n.substring(0, 4));
}
}
