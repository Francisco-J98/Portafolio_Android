package com.mygdx.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class MainGame extends Game
{
	private AssetManager manager;

	public AssetManager getManager()
	{
		return manager;

	}

	public GameScreen gameScreen;
	public MenuScreen menuScreen;
	public EndScreen endScreen;
	public WinScreen winScreen;

	@Override
	public void create()
	{
		manager = new AssetManager();
		manager.load(Constants.Mario, Texture.class);
		manager.load(Constants.MarioMove1,Texture.class);
		manager.load(Constants.MarioMove2,Texture.class);
		manager.load(Constants.MarioMove3,Texture.class);

		manager.load(Constants.Suelo, Texture.class);
		manager.load(Constants.Caparazon, Texture.class);
		manager.load(Constants.Goomba, Texture.class);
		manager.load(Constants.MarioDie, Texture.class);
		manager.load(Constants.MarioJump, Texture.class);
		manager.load(Constants.Titulo, Texture.class);
		manager.load(Constants.FinJuego, Texture.class);
		manager.load(Constants.VictoriaJuego, Texture.class);
		manager.finishLoading();

		gameScreen = new GameScreen(this);
		menuScreen = new MenuScreen(this);
		endScreen = new EndScreen(this);
		winScreen = new WinScreen(this);

		setScreen(menuScreen);
	}
}