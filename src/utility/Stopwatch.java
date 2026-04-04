package utility;

public class Stopwatch {
    private long startTime;
    private long elapsedTime;
    private boolean running;

    public void startStopwatch() {
        startTime = System.nanoTime();
        running = true;
    }

    public void stopStopwatch() {
        if (running) {
            elapsedTime += System.nanoTime() - startTime;
            running = false;
        }
        startTime = 0;
    }

    public long getElapsedTimeMillis() {
        if (running) {
            return (elapsedTime + (System.nanoTime() - startTime)) / 1_000_000;
        }
        return elapsedTime / 1_000_000;
    }
}