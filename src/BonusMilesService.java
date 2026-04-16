public class BonusMilesService {
    public int Calculate(int ticketPrice) {
        int miles = ticketPrice / 20;

        return miles;
    }
}
