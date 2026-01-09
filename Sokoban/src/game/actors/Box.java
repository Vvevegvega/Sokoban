package game.actors;

import game.Collidable.Direction;
import game.CollidableTile;
import game.Game;

public class Box extends CollidableTile{

	@Override
	public void colide(Direction direction, Game game) {
		game.move(this, direction);
	}
}
