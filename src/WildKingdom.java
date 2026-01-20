public class WildKingdom {
    private int wolfCount;
    private int rabbitCount;
    private int monthCount;

    @Override
    public String toString() {
        return "WildKingdom{" +
                "wolfCount=" + wolfCount +
                ", rabbitCount=" + rabbitCount +
                ", monthCount=" + monthCount +
                '}';
    }

    public WildKingdom(int wolfCount, int rabbitCount, int monthCount) {
        this.wolfCount = wolfCount;
        this.rabbitCount = rabbitCount;
        this.monthCount = monthCount;
    }

    public void timePasses() {
        while (this.monthCount > 0) {
            int rabbitsEaten = wolfCount*2;
            if (rabbitsEaten > rabbitCount) {
                wolfCount = rabbitCount/2;
                rabbitCount = 0;
            } else {
                rabbitCount = rabbitCount-rabbitsEaten;
            }
            // wolf pups
            wolfCount = wolfCount + (wolfCount/2);
            rabbitCount = rabbitCount + ((rabbitCount/2)*5);
            this.monthCount--;
        }

    }

    public int getWolfCount() {
        return wolfCount;
    }

    public void setWolfCount(int wolfCount) {
        this.wolfCount = wolfCount;
    }

    public int getMonthCount() {
        return monthCount;
    }

    public void setMonthCount(int monthCount) {
        this.monthCount = monthCount;
    }

    public int getRabbitCount() {
        return rabbitCount;
    }

    public void setRabbitCount(int rabbitCount) {
        this.rabbitCount = rabbitCount;
    }
}
