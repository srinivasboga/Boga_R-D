// Online Java Compiler (Editor)
// Write and run Java online using this editor.

public class RomanToInt {
    public static void main(String[] args) {
        System.out.println("Try clicking the Run button.");
        String s = "MCMXCIV";
        
        int v = 0;
        
        for(int i = 0; i < s.length(); i++) {	
        	if( s.charAt(i) == 'I' ) {
        			v += 1;
        			if(i + 1 < s.length() && s.charAt(i+1)=='V') {v += 3; i++; }
        			else if(i + 1 < s.length() && s.charAt(i+1)=='X') {v += 8; i++; }
        			}
        	else if( s.charAt(i) == 'V' )
        			v += 5;
        	else if( s.charAt(i) == 'X' ) {
        			v += 10;
        			if(i + 1 < s.length() && s.charAt(i+1)=='L') { v += 30; i++; }
        			else if(i + 1 < s.length() && s.charAt(i+1)=='C') { v += 80; i++; }
        			 }
        	else if( s.charAt(i) == 'L' )
        			v += 50;
        	else if( s.charAt(i) == 'C' ) {
        			v += 100;
        			if(i + 1 < s.length() && s.charAt(i+1)=='D'){ v += 300; i++; }
        			else if(i + 1 < s.length() && s.charAt(i+1)=='M') { v += 800; i++; }
        			}
        	else if( s.charAt(i) == 'D' )
        			v += 500;
        	else if( s.charAt(i) == 'M' )
        			v += 1000;			
        
                }
        System.out.println(v);
    }
}