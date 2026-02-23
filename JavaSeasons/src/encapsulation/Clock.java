package encapsulation;

public class Clock {
	
	int hr,min,sec;
	
//	public void setTime(int hr, int min, int sec) {
//		hr=hr;
//		min=min;
//		sec=sec;
//	}
	
	public void setTime(int hr, int min, int sec) {
		this.hr=hr;
		this.min=min;
		this.sec=sec;
	}
	
	
	public void getTime() {
		System.out.println("time is " +hr +":" +min+ ":"+sec);
	}
	
	public void getTimeINFormat() {
		System.out.format("%02d:%02d:%02d" ,hr,min,sec);
		


}}
