public record Box(int id, int width, int height, int depth, double weight) {
    public int volume() {
        return width * height * depth;
    }

    // Zwraca 6 możliwych rotacji (szerokość, wysokość, głębokość)
    public int[][] getRotations() {
        return new int[][]{
                {width, height, depth},
                {width, depth, height},
                {height, width, depth},
                {height, depth, width},
                {depth, width, height},
                {depth, height, width}
        };
    }
}