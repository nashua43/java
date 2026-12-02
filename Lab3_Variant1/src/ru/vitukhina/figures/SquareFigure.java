package ru.vitukhina.figures;
import ru.vitukhina.geometry.Square;
public class SquareFigure extends Figure {
    private final Square square;
    public SquareFigure(Square square) {
        super("Квадрат");
        if (square == null) throw new IllegalArgumentException("Квадрат обязателен.");
        this.square = new Square(square.getTopLeft(), square.getSideLength());
    }
    public Square getSquare() { return new Square(square.getTopLeft(), square.getSideLength()); }
    @Override public double area() { return square.getSideLength() * square.getSideLength(); }
}
