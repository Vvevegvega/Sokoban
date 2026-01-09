package game;

public interface Collidable{
	enum Direction{ North, South, East, West}
	
	abstract void colide(Direction direction, Game game);
}
