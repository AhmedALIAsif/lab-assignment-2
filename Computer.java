class Computer extends Device{
	private String processor;
	private int ram;
	private int storage;
	Computer(String brand,String model,boolean powerstatus,String processor,int ram,int storage){
		super(brand,model,powerstatus);
		this.processor=processor;
		this.ram=ram;
		this.storage=storage;
	}
	public String getprocessor(){
	return processor;}
	public int getram(){
	return ram;}
	public int getstorage(){
	return storage;}
	
	void displayinfo(){
		super.displayinfo();
		System.out.println("----- COMPUTER SPECS -----");
		System.out.println("Processor : " + processor);
		System.out.println("RAM : " +  ram +"GB");
		System.out.println("Storage : " + storage+ "GB");
	}
	void showspecs(){
		System.out.println("Specs  " + processor +"|"+ ram +"GB RAM"+"|"+ storage+"GB RAM");
	}
	double calculatepowerusage(){
		double watts=50+(getram()*5);
		System.out.println("estimated power usade : " + watts +"W");
		return watts;
	}
	
}

	