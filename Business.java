
public class Business extends Building {

	protected int numRentableUnits;
	
	public Business() {
		super();
		numRentableUnits = 0;
	}
	
	public Business(String projectName, String completeAddress, double totalSquareFeet, 
					String occupancyGroup, String subgroup, int numRentableUnits) {
		super(projectName, completeAddress, totalSquareFeet, occupancyGroup, subgroup);
		this.numRentableUnits = numRentableUnits;
	}
	
	public int getNumRentableUnits() {
		return numRentableUnits;
	}

	public void setNumRentableUnits(int numRentableUnits) {
		this.numRentableUnits = numRentableUnits;
	}

	@Override
    public void draw() {
        System.out.println("Drawing code for Business");
    }

    @Override
    public String displayData() {
        return "----------------------------\n"
             + "Business\n"
             + "----------------------------\n"
             + "Project Name: " + projectName + "\n"
             + "Address: " + completeAddress + "\n"
             + "Square Feet: " + totalSquareFeet + "\n"
             + "Occupancy Group: " + occupancyGroup + "\n"
             + "Occupancy Subgroup: " + subgroup + "\n"
             + "Number of Rentable Units: " + numRentableUnits;
    }

    @Override
    public String toString() {
        return "Business [numRentableUnits=" + numRentableUnits
                + ", projectName=" + projectName
                + ", completeAddress=" + completeAddress
                + ", totalSquareFeet=" + totalSquareFeet
                + ", occupancyGroup=" + occupancyGroup
                + ", subgroup=" + subgroup + "]";
    }
}