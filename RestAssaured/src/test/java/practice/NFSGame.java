package practice;

import java.io.Serializable;

public class NFSGame implements Serializable{
	//implements to serializable means this class can be serialized 
	//serializeable is a mark__ interface

	String name;
	int level;
	long score;
	int life;
	public NFSGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
	
}
