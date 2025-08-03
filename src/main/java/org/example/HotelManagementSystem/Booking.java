package org.example.HotelManagementSystem;

import org.example.HotelManagementSystem.Payment.PaymentMode;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class Booking {
    private String bookingId;
    private String hotelId;
    private int roomId;
    private String guestId;
    private Date checkInDate;
    private Date checkOutDate;
    private double totalPrice;
    private PaymentMode paymentMode;

    public Date getCheckoutDate(Date checkInDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(checkInDate);
        cal.add(Calendar.DATE, 1);
        cal.set(Calendar.HOUR_OF_DAY, 11);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);

        return cal.getTime();
    }

    public Booking( String hotelId, int roomId, String guestId, Date checkInDate,double totalPrice, PaymentMode paymentMode) {
        this.bookingId = UUID.randomUUID().toString();
        this.hotelId = hotelId;
        this.roomId = roomId;
        this.guestId = guestId;
        this.checkInDate = checkInDate;
        this.checkOutDate = getCheckoutDate(checkInDate);
        this.totalPrice = totalPrice;
        this.paymentMode = paymentMode;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getHotelId() {
        return hotelId;
    }

    public void setHotelId(String hotelId) {
        this.hotelId = hotelId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getGuestId() {
        return guestId;
    }

    public void setGuestId(String guestId) {
        this.guestId = guestId;
    }

    public Date getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(Date checkInDate) {
        this.checkInDate = checkInDate;
    }

    public Date getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }
}
