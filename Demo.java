public class Demo{
	public static void main(String[]args){
		Device d1=new Device("ASUS","ROG 7",true);
		d1.displayinfo();
		d1.poweron();
		System.out.println("");
		Laptop l1=new Laptop("LENOVO","F15",true,"i7",32,512,40,14.7);
		l1.poweron();
		l1.displayinfo();
		l1.showspecs();
		l1.calculatepowerusage();
		l1.chargebattery(34);
		
	}
}