package kalai;
class VIPSeat extends Seat {
public VIPSeat(String seatNo, String section, double basePrice) { super(seatNo, section, "VIP", basePrice);
}


@Override
public double price() { return basePrice + 500; }


@Override
public String display() {
return seatNo + " [VIP, " + section + "] Rs." + price() + " (" + getStatus() + ")";
}
}
