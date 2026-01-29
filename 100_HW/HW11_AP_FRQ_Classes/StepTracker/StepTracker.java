public class StepTracker {
    
    int minSteps = 0;
    int daysTracked = 0;
    int activeDays = 0;
    int stepsTracked = 0; //total
    
    public StepTracker(int minSteps) {
        this.minSteps = minSteps;
    }
    
    public void addDailySteps(int stepsTracked) {
        if (stepsTracked >= minSteps) {
            activeDays ++;
        }
        daysTracked ++;
        this.stepsTracked += stepsTracked;
    }
    
    public int activeDays() {
        return activeDays;
    }
    
    public double averageSteps() {
        return stepsTracked / (double*daysTracked);
    }
}