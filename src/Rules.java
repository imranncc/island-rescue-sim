record Rules(int look, int close, int seats) {
    static final Rules CLASSIC = new Rules(0,0,1024);

    Rules {
        if (look < 0 || look > 100 || close < 0 || close > 100 || seats < 1 || seats > 1024)
            throw new IllegalArgumentException("rules");
    }

    boolean permits(int left, int outward, int home) {
        return left >= outward + look + home + close;
    }
}
