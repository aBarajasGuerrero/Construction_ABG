
public class Mall extends Business {
	
	private int numRentedUnits;
	private double medianUnitSize;
	private int numParkingSpaces;
	
	public Mall() {
		super();
		numRentedUnits = 0;
		medianUnitSize = 0.0;
		numParkingSpaces = 0;
	}
	
	public Mall(String projectName, String completeAddress, double totalSquareFeet, String occupancyGroup, String subgroup, int numRentableUnits, 
			int numRentedUnits, double medianUnitSize, int numParkingSpaces) {
		super(projectName, completeAddress, totalSquareFeet, occupancyGroup, subgroup, numRentableUnits);
		this.numRentedUnits = numRentedUnits;
		this.medianUnitSize = medianUnitSize;
		this.numParkingSpaces = numParkingSpaces;
		
	}
	
	public int getNumRentedUnits() {
		return numRentedUnits;
	}
	public void setNumRentedUnits(int numRentedUnits) {
		this.numRentedUnits = numRentedUnits;
	}
	
	public double getMedianUnitSize() {
		return medianUnitSize;
	}
	public void setMedianUnitSize(double medianUnitSize) {
		this.medianUnitSize = medianUnitSize;
	}
	
	public int getNumParkingSpaces() {
		return numParkingSpaces;
	}
	public void setNumParkingSpaces(int numParkingSpaces) {
		this.numParkingSpaces = numParkingSpaces;
	}
	
	@Override
    public void draw() {
        System.out.println("Drawing code for Mall");
    }

    @Override
    public String displayData() {
        return "----------------------------\n"
             + "Mall\n"
             + "----------------------------\n"
             + "Project Name: " + projectName + "\n"
             + "Address: " + completeAddress + "\n"
             + "Square Feet: " + totalSquareFeet + "\n"
             + "Occupancy Group: " + occupancyGroup + "\n"
             + "Occupancy Subgroup: " + subgroup + "\n"
             + "Number of Rentable Units: " + numRentableUnits + "\n"
             + "Number of Rented Units: " + numRentedUnits + "\n"
             + "Median Unit Size: " + medianUnitSize + "\n"
             + "Number of Parking Spaces: " + numParkingSpaces;
    }

    @Override
    public String toString() {
        return "Mall [numRentedUnits=" + numRentedUnits
                + ", medianUnitSize=" + medianUnitSize
                + ", numParkingSpaces=" + numParkingSpaces
                + ", numRentableUnits=" + numRentableUnits
                + ", projectName=" + projectName
                + ", completeAddress=" + completeAddress
                + ", totalSquareFeet=" + totalSquareFeet
                + ", occupancyGroup=" + occupancyGroup
                + ", subgroup=" + subgroup + "]";
    }
}