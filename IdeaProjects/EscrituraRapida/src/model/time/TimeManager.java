package model.time;

/**
 * Class implementing ITimeManager for calculate and restart time.
 */
public class TimeManager implements ITimeManager{
	private int timeLevel=22;
	
	@Override
	public int calculateTime(int level){
		if(level % 5 == 0){
			timeLevel -= 2;
			if(timeLevel<2){
				timeLevel=2;
			}
		}
		return timeLevel;
	}
	
	@Override
	public void restart(){
		timeLevel=22;
	}
}
