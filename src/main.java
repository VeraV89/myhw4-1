public class main {
    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();
        int ticketPrice = 10_000;
        int miles = service.Calculate(ticketPrice); // должно получиться 500
        System.out.println(miles);
    }
}
