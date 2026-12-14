package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.utils.viewport.FitViewport;

import Entities.CaparazonEntity;
import Entities.FloorEntity;
import Entities.GoombaEntity;
import Entities.PlayerEntity;

public class GameScreen extends BaseScreen
{
    private Stage stage;
    private World world;
    private PlayerEntity mario;
    private FloorEntity floor;
    private FloorEntity[] floor2;
    private GoombaEntity goomba[];
    private CaparazonEntity caparazon;
    private Controller controller;
    private Music musicatitulo;

    public GameScreen(MainGame game)
    {
        super(game);

        stage = new Stage(new FitViewport(640,320));
        world = new World(new Vector2(0,-10),true);

        world.setContactListener(new ContactListener()
        {
            private boolean areCollided(Contact contact, Object userA, Object userB)
            {
                return (contact.getFixtureA().getUserData().equals(userA) && contact.getFixtureB().getUserData().equals(userB)) || contact.getFixtureA().getUserData().equals(userB) && contact.getFixtureB().getUserData().equals(userA);
            }

            @Override
            public void beginContact(Contact contact)
            {
                if(areCollided(contact,"player", "goomba"))
                {
                    playerDie();
                }
                if(areCollided(contact,"player", "floor"))
                {
                    mario.setJumping(false);
                }
                if(areCollided(contact,"player","caparazon"))
                {
                    playerWin();
                }
            }

            @Override
            public void endContact(Contact contact)
            {
                if(areCollided(contact,"player","floor"))
                {
                    mario.setJumping(true);
                }
            }

            @Override
            public void preSolve(Contact contact, Manifold oldManifold)
            {

            }

            @Override
            public void postSolve(Contact contact, ContactImpulse impulse)
            {

            }
        });
    }

    @Override
    public void show()
    {
        super.show();
        stage.setDebugAll(true);

        //Mario
        Texture texturasMario[][] = new Texture[4][];
        texturasMario[0] = new Texture[1];
        texturasMario[0][0] = game.getManager().get(Constants.Mario);
        texturasMario[1] = new Texture[1];
        texturasMario[1][0] = game.getManager().get(Constants.MarioDie);
        texturasMario[2] = new Texture[1];
        texturasMario[2][0] = game.getManager().get(Constants.MarioJump);
        texturasMario[3] = new Texture[4];
        texturasMario[3][0] = game.getManager().get(Constants.MarioMove1);
        texturasMario[3][1] = game.getManager().get(Constants.MarioMove2);
        texturasMario[3][2] = game.getManager().get(Constants.MarioMove3);
        texturasMario[3][3] = game.getManager().get(Constants.MarioMove1);

        Texture texturaCaparazon = game.getManager().get(Constants.Caparazon);
        Texture texturaSuelo = game.getManager().get(Constants.Suelo);
        Texture texturaGoomba = game.getManager().get(Constants.Goomba);

        mario = new PlayerEntity(world, new Vector2(0.5f,1.5f), texturasMario);
        floor = new FloorEntity(world, new Vector2(0,1),160, 2, texturaSuelo);

        floor2 = new FloorEntity[randomWithRange(15,25)];
        for(int i=0;i<floor2.length;i++)
        {
            int ale1 = randomWithRange(10,140);
            int ale2 = randomWithRange(2,6);
            floor2[i] = new FloorEntity(world, new Vector2(ale1,ale2),1, 2, texturaSuelo);
        }

        caparazon = new CaparazonEntity(world,  new Vector2(155,1.5f), texturaCaparazon);

        goomba = new GoombaEntity[25];
        for(int i=0;i<goomba.length;i++)
        {
            int posicionAleatoria=randomWithRange(10,145);
            goomba[i] = new GoombaEntity(world,  new Vector2(posicionAleatoria,1.5f), texturaGoomba);
        }

        musicatitulo = Gdx.audio.newMusic(Gdx.files.internal(Constants.Carrera));
        musicatitulo.setVolume(0.2f);
        musicatitulo.setLooping(true);
        musicatitulo.play();

        stage.addActor(mario);
        stage.addActor(caparazon);
        stage.addActor(floor);

        for(int i=0;i<goomba.length;i++)
        {
            stage.addActor(goomba[i]);
        }

        for(int i=0;i<floor2.length;i++)
        {
            stage.addActor(floor2[i]);
        }

        controller = new Controller(stage);
    }

    public void handleInput()
    {
        if(controller.isRightPressed())
        {
            mario.moverDerecha();
        }
        else if(controller.isLeftPressed())
        {
            mario.moverIzquierda();
        }
        else if(controller.isUpPressed() && !mario.isJumping() )
        {
            mario.jump();
        }
    }

    public int randomWithRange(int min, int max)
    {
        int range = (max - min) - 1;
        return (int) (Math.random()*range) + min;
    }

    @Override
    public void render(float delta)
    {
        super.render(delta);
        handleInput();

        Gdx.gl.glClearColor(0.4f,0.5f,0.8f,1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act();
        world.step(delta,6,2);

        if(mario.getX()>150)
        {
            stage.getCamera().position.x = mario.getX()+170;
        }

        else
        {
            stage.getCamera().position.x = stage.getWidth()/2;
        }
        stage.getCamera().update();
        controller.draw();
        stage.draw();
    }

    @Override
    public void hide()
    {
        super.hide();
        for(int i=0;i<goomba.length;i++)
        {
            goomba[i].detach();
            goomba[i].remove();
        }
        caparazon.detach();
        caparazon.remove();
        mario.detach();
        mario.remove();
        //floor.detach();
        floor.remove();
    }

    @Override
    public void dispose()
    {
        super.dispose();
        stage.dispose();
        world.dispose();
        musicatitulo.dispose();
    }

    public void playerWin()
    {
        stage.addAction(Actions.sequence(
                Actions.delay(1.5f),
                Actions.run(new Runnable()
                {
                    @Override
                    public void run()
                    {
                        musicatitulo.stop();
                        game.setScreen(game.winScreen);
                    }
                })
        ));
    }

    public void playerDie()
    {
        mario.setAlive(false);
        stage.addAction(Actions.sequence(
                Actions.delay(1.5f),
                Actions.run(new Runnable()
                {
                    @Override
                    public void run()
                    {
                        musicatitulo.stop();
                        game.setScreen(game.endScreen);
                    }
                })
        ));
    }
}