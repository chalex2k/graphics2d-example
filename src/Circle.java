import java.awt.*;

// Класс для хранения информации о круге
class Circle {
    int x, y;
    int radius;
    int dx, dy;
    Color color;

    public Circle(int x, int y, int radius, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
        // Случайный цвет
        this.color = new Color(
                (int)(Math.random() * 256),
                (int)(Math.random() * 256),
                (int)(Math.random() * 256)
        );
    }

    public void update(int panelWidth, int panelHeight) {
        x += dx;
        y += dy;

        // Отскок от границ
        if (x - radius < 0 || x + radius > panelWidth) {
            dx = -dx;
        }
        if (y - radius < 0 || y + radius > panelHeight) {
            dy = -dy;
        }
    }
}