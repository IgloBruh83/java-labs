package Lab03;

class Statistics {
    private int allowed;
    private int denied;

    void record(boolean passed) {
        if (passed) {
            allowed++;
        } else {
            denied++;
        }
    }

    public String toString() {
        return "дозволено " + allowed + ", відмовлено " + denied;
    }
}
