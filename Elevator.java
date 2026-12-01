public class Elevator {
    private int floor, ft, topFloor;

    public Elevator(int topFloor) {
        this.floor = 1;
        this.ft = 0;
        this.topFloor = topFloor;
    }
    public int getCurrentFloor() {
        return floor;
    }
    public int getFloorsTravelled() {
        return Math.abs(ft);
    }
    public boolean goTo(int floor) {
        if (floor > 1 && floor < topFloor) {
            return true;
        }
        return false;
    }
    public String toString() {
        return "Floor " + ft + " of " + topFloor;
    }
    public static void main (Strings[] args) {
	
	}
}
