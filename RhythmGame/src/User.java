public class User {
	private int score; 
	private String name; 
	
	User(String n){
		score = 0; 
		name = n; 
	}
	
	public String getName() {
		return name; 
	}
	
	public void increaseScore() {
		score += 1;
	}
	
	public void decreaseScore() {
		score -= 1; 
	}
		
	public int getScore() {
		return score; 
	}
	
}
