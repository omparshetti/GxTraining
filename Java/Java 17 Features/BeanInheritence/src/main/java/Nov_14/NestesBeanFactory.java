//package Nov_14;
//
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;
//
//class Vehicle{
//	private int vehicleId;
//	private String vehicleType;
//	
//	private String vehicleModel;
//	private String vehicleColour;
//	public int getVehicleId() {
//		return vehicleId;
//	}
//	public void setVehicleId(int vehicleId) {
//		this.vehicleId = vehicleId;
//	}
//	public String getVehicleType() {
//		return vehicleType;
//	}
//	public void setVehicleType(String vehicleType) {
//		this.vehicleType = vehicleType;
//	}
//	public String getVehicleModel() {
//		return vehicleModel;
//	}
//	public void setVehicleModel(String vehicleModel) {
//		this.vehicleModel = vehicleModel;
//	}
//	public String getVehicleColour() {
//		return vehicleColour;
//	}
//	public void setVehicleColour(String vehicleColour) {
//		this.vehicleColour = vehicleColour;
//	}
//	@Override
//	public String toString() {
//		return "Vehicle [vehicleId=" + vehicleId + ", vehicleType=" + vehicleType + ", vehicleModel=" + vehicleModel
//				+ ", vehicleColour=" + vehicleColour + "]";
//	}
//	
//	
//}
//
//public class NestesBeanFactory {
//	
//	public static void main(String[] args) {
//		
//		ApplicationContext context = new ClassPathXmlApplicationContext("NestedBeanFactory.xml");
//		Vehicle vehicle = (Vehicle) context.getBean("parentBean");
//		Vehicle vehicle2 = (Vehicle) context.getBean(new String[] "NestedBeanFactory.xml", );
//		
//		System.out.println(vehicle.toString());
//
//	}
//
//}
