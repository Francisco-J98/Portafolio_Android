package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class MenuScreen extends BaseScreen
{
    private Stage stage;
    private Skin skin;
    private Image title;
    private TextButton play;
    private Music musicatitulo;

    public MenuScreen(final MainGame game)
    {
        super(game);
        stage = new Stage(new FitViewport(640,320));
        skin = new Skin(Gdx.files.internal("skin/uiskin.json"));
        title = new Image(game.getManager().get(Constants.Titulo, Texture.class));
        play = new TextButton(Constants.Jugar,skin);

        musicatitulo = Gdx.audio.newMusic(Gdx.files.internal(Constants.MenuTema));
        musicatitulo.setVolume(0.2f);
        musicatitulo.setLooping(true);
        musicatitulo.play();

        play.addCaptureListener(new ChangeListener()
        {
            @Override
            public void changed(ChangeEvent event, Actor actor)
            {
                musicatitulo.stop();
                game.setScreen(game.gameScreen);
            }
        });

        title.setPosition(320-(title.getWidth()/2), 280-title.getHeight());
        play.setSize(200,60);
        play.setPosition(220,50);
        stage.addActor(play);
        stage.addActor(title);
    }

    @Override
    public void show()
    {
        super.show();
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float delta)
    {
        super.render(delta);
        Gdx.gl.glClearColor(0.4f,0.5f,0.8f,1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act();
        stage.draw();
    }

    @Override
    public void hide()
    {
        super.hide();
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void dispose()
    {
        super.dispose();
        stage.dispose();
        musicatitulo.dispose();
    }
}