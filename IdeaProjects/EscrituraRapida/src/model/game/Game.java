package model.game;

/**
 * Core game main.model class implementing IGame, managing game states like level, score and fails.
 */
public class Game implements IGame{
	private int level;
	private int fails;
	
	public Game(){
		level=0;
		fails=0;
	}
	
	@Override
	public int getLevel(){
		return level;
	}

	/**
	 * Advances the game to the next level, updating difficulty or word complexity.
	 */
	@Override
	public void nextLevel(){
		level++;
	}

	@Override
	public void addFail(){
		fails++;
	}

	@Override
	public int getFails(){
		return fails;
	}
	
	@Override
	public void restart(){
		level=0;
		fails=0;
	}
}
