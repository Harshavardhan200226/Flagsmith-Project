package BusResv;
import java.util.*;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat; 

public class Booking {
	String passengername;
	int busNo;
	Date date;
	Booking(){
		Scanner sin=new Scanner(System.in);
		System.out.println("Enter passenger name:");
		String name=sin.next();
		System.out.println("Enter Bus no:");
		int no=sin.nextInt();
		System.out.println("Enter Date dd-mm-yyyy");
		String dateInput=sin.next();
		SimpleDateFormat dateFormat =new SimpleDateFormat("dd-mm-yyyy");
		try {
			
			date=dateFormat.parse(dateInput);
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	public boolean isAvailable() throws Exception {
		BusDAO busdao=new BusDAO();
		BookingDAO bookingdao=new BookingDAO();
		int capacity=busdao.getCapacity(busNo);
		int booked=busdao.getCapacity(busNo);
		return booked <capacity;
	}
}