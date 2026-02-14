import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private DrawingPanel drawingPanel;

    public MainWindow() {
        setTitle("Анимация кругов");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Создаем панель для рисования
        drawingPanel = new DrawingPanel();
        add(drawingPanel);

        // Создаем таймер для анимации
        Timer timer = new Timer(30, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                drawingPanel.updateAnimation();
                drawingPanel.repaint(); // Перерисовываем панель
            }
        });
        timer.start();
    }

    // Внутренний класс для рисования
    private class DrawingPanel extends JPanel {
        private java.util.List<Circle> circles = new ArrayList<>();

        public DrawingPanel() {
            setBackground(Color.WHITE);

            // Создаем начальные круги
            circles.add(new Circle(100, 100, 30, 2, 1));
            circles.add(new Circle(200, 150, 20, -1, 2));
            circles.add(new Circle(300, 200, 40, 3, -1));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            // Включаем сглаживание для красивых кругов
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Рисуем все круги
            for (Circle circle : circles) {
                g2d.setColor(circle.color);
                g2d.fillOval(circle.x - circle.radius,
                        circle.y - circle.radius,
                        circle.radius * 2,
                        circle.radius * 2);
            }
        }

        public void updateAnimation() {
            // Обновляем позиции кругов
            for (Circle circle : circles) {
                circle.update(getWidth(), getHeight());
            }
        }

        // Метод для добавления нового круга
        public void addCircle(int x, int y) {
            circles.add(new Circle(x, y, 20 + (int)(Math.random() * 30),
                    (int)(Math.random() * 5) - 2,
                    (int)(Math.random() * 5) - 2));
            repaint();
        }

        // Метод для удаления последнего круга
        public void removeLastCircle() {
            if (!circles.isEmpty()) {
                circles.remove(circles.size() - 1);
                repaint();
            }
        }

        // Метод для очистки всех кругов
        public void clearCircles() {
            circles.clear();
            repaint();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }
}