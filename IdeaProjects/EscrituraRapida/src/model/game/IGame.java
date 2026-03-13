package model.game;

public interface IGame {
	int getLevel();
	int getFails();
	void nextLevel();
	void addFail();
	void restart();
}
