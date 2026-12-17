public class Arrow {
	private String arrowType; 
	private double time; 
	
	Arrow(String a, double t){
		arrowType = a; 
		time = t;
	}
	
	public String getArrow() {
		return arrowType;
	}
	
	public double time() {
		return time;
	}
}
