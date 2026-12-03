package basics;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

class BookingDates{
	
	private String checkIn;
	private String checkOut;
	
	@JsonProperty("checkin")
	public String getCheckIn() {
		return checkIn;
	}
	public void setCheckIn(String checkIn) {
		this.checkIn = checkIn;
	}
	@JsonProperty("checkout")
	public String getCheckOut() {
		return checkOut;
	}
	public void setCheckOut(String checkOut) {
		this.checkOut = checkOut;
	}
	
	
}

class Booking{
	
	private String firstName;
	private String lastName;
	private int totalPrice;
	private boolean depositPaid;
	private BookingDates bookingDates;
	private String additionalneeds;
	
	@JsonProperty("firstname")
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	@JsonProperty("lastname")
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	@JsonProperty("totalprice")
	public int getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}
	
	@JsonProperty("depositpaid")
	public boolean isDepositPaid() {
		return depositPaid;
	}
	public void setDepositPaid(boolean depositPaid) {
		this.depositPaid = depositPaid;
	}
	
	@JsonProperty("bookingdates")
	public BookingDates getBookingDates() {
		return bookingDates;
	}
	public void setBookingDates(BookingDates bookingDates) {
		this.bookingDates = bookingDates;
	}
	
	@JsonProperty("additionalneeds")
	public String getAdditionalneeds() {
		return additionalneeds;
	}
	public void setAdditionalneeds(String additionalneeds) {
		this.additionalneeds = additionalneeds;
	}
	
	
	
}

public class SerialisePojoIntoRequestBody {

	
	public static void main(String[] args) {
		
		
		BookingDates dates = new BookingDates();
		dates.setCheckIn("2026-12-10");
		dates.setCheckOut("2026-12-15");
		
		
		Booking booking = new Booking();
		booking.setFirstName("Tushar");
		booking.setLastName("Doe");
		booking.setTotalPrice(1500);
		booking.setDepositPaid(true);
		booking.setAdditionalneeds("Champagne");
		booking.setBookingDates(dates);
		
		
		RestAssured.given()
			.contentType(ContentType.JSON)
			.body(booking)
		.when()
			.post("https://restful-booker.herokuapp.com/booking")
		.then()
			.statusCode(200)
			.log().body();
	}
}
