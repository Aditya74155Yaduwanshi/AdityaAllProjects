package TreeeeComparable;

public class car implements Comparable<car> {

	//public static void main(String [] args) {
		
		int cost;
		car(int cost)
		{
			this.cost=cost;
		}
		

		
		
		
		
		

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Cost is" +cost;
	}

	@Override
	public int compareTo(car c) {
		// TODO Auto-generated method stub
		return this.cost-c.cost;
	}

	}

