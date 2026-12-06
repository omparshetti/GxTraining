package Sep_20;

import java.math.BigDecimal;
import java.time.LocalDate;

abstract class Person{
	String name;
	int age;
}

interface Billable{
	BigDecimal calculateTotalBill();
	BigDecimal applyLateFee(LocalDate paymentDate);
}

class Doctor extends Person implements Billable{
	String specialization;
	BigDecimal consultationFee;
	int consultationInMonth;
	
	@Override
	public BigDecimal calculateTotalBill() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public BigDecimal applyLateFee(LocalDate paymentDate) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public String toString() {
		return null;
	}
}

class Patient extends Person{
	LocalDate admissionDate;
	LocalDate dischargeDate;
	BigDecimal roomCharges;
	BigDecimal mediacationCosts;
	BigDecimal doctorFees;
}

class MedicalBill implements Billable{
	Patient paitent = new Patient();
	BigDecimal totalBill;
	LocalDate paymentDate;
	@Override
	public BigDecimal calculateTotalBill() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public BigDecimal applyLateFee(LocalDate paymentDate) {
		// TODO Auto-generated method stub
		return null;
	}
}



public class Main5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
