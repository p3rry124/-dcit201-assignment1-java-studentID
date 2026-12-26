public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName,
            String phoneNumber, String pin) {
        if (phoneNumber == null
                || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException(
                "Phone number must be 10 digits starting with 0");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException(
                "PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("[0-9]{4}");
    }
