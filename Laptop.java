class Laptop extends Computer{
	private int batterylevel;
	private double screensize;
	Laptop(String brand,String model,boolean powerstatus,String processor,int ram,int storage,int batterylevel,double screensize){
		super(brand,model,powerstatus,processor,ram,storage);
		this.batterylevel=batterylevel;
		this.screensize=screensize;
	}
	public int getbatterylevel(){
		return batterylevel;
	}
	public double getscreensize(){
	return screensize;}
	void displayinfo(){
		super.displayinfo();
		System.out.println("----- LAPTOP DETAILS -----");
		System.out.println("Battery Level : " + batterylevel);
		System.out.println("Screen Size : " + screensize);
	}
	void showspecs(){
		super.showspecs();
		System.out.println("Laptop Battery :" + batterylevel + " Screen Size : " + screensize);
	}
	double calculatepowerusage(){
		double watts=50+(getram()*5);
		System.out.println("estimated power usade : " + watts +"W");
		return watts;
	}
	void chargebattery(int amount){
		batterylevel=batterylevel+amount;
		if(batterylevel>100) batterylevel=100;
		System.out.println("battery is now at " + batterylevel + "%");
	}
}
		
