class Device{
	private String brand;
	private String model;
	private boolean powerstatus;
	Device(String brand,String model,boolean powerstatus){
		this.brand=brand;
		this.model=model;
		this.powerstatus=powerstatus;
	}
	public String getbrand(){
	return brand;}
	public String getmodel(){
	return model;}
	public boolean getpowerstatus(){
	return powerstatus;}
	
	void displayinfo(){
		System.out.println("------- DEVICE INFO -------");
		System.out.println("Brand : " + brand);
		System.out.println("Model : " + model);
		System.out.println("Power Status : " + (powerstatus?"ON":"OFF"));
	}
	void poweron(){
		powerstatus=true;
		System.out.println("the computer is now on");
	}

}