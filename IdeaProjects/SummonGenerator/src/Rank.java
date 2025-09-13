public enum Rank {
    S(5), A(10), B(20), C(25), D(20), E(20);

    final int weight;

    Rank(int weight) {
        this.weight = weight;
    }
}