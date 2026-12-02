public record Truck(int width, int height, int depth, double maxWeight) {
    public int volume() {
        return width * height * depth;
    }
}