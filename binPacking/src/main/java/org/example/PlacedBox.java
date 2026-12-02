public record PlacedBox(Box box, int x, int y, int z, int w, int h, int d) {
    // Sprawdza kolizję (czy dwa prostopadłościany na siebie nachodzą)
    public boolean overlaps(int ox, int oy, int oz, int ow, int oh, int od) {
        return (x < ox + ow && x + w > ox) &&
                (y < oy + oh && y + h > oy) &&
                (z < oz + od && z + d > oz);
    }
}