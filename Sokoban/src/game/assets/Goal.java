package game.assets;

import game.CollidableTile;
import game.Game;

public class Goal extends CollidableTile{

	@Override
	public void colide(Direction direction, Game game) {
		game.winLevel();
	}

}
