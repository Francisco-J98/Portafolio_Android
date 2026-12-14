package Entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.mygdx.game.Constants;

public class PlayerEntity extends Actor
{

    private World world;
    private Body body;
    private Fixture fixture;
    private Texture texture[][];
    private boolean alive;
    private boolean jumping;

    public PlayerEntity(World world, Vector2 position, Texture[][] texture)
    {
        this.world = world;
        this.texture = texture;

        alive=true;
        jumping=false;

        BodyDef def = new BodyDef();
        def.position.set(position.x,position.y);
        def.type = BodyDef.BodyType.DynamicBody;
        body = world.createBody(def);

        PolygonShape marioShape = new PolygonShape();
        marioShape.setAsBox(0.5f,0.5f);
        fixture = body.createFixture(marioShape, 1);
        fixture.setUserData("player");
        marioShape.dispose();

        setSize(1*Constants.PIXELS_IN_METER, 1*Constants.PIXELS_IN_METER);

    }

    @Override
    public void draw(Batch batch, float parentAlpha)
    {
        super.draw(batch, parentAlpha);

        setPosition((body.getPosition().x-0.5f)*Constants.PIXELS_IN_METER,(body.getPosition().y-0.5f)*Constants.PIXELS_IN_METER);

        if(isAlive())
        {
            if(isJumping())
            {
                batch.draw(texture[2][0], getX(), getY(), getWidth(), getHeight());
            }
            else
            {
                batch.draw(texture[0][0], getX(), getY(), getWidth(), getHeight());
            }

        }
        else
        {
            batch.draw(texture[1][0], getX(), getY(), getWidth(), getHeight());
        }

    }

    @Override
    public void act(float delta)
    {
        super.act(delta);

    }

    public void moverDerecha()
    {
        if(isAlive())
        {
            float velocidadY = body.getLinearVelocity().y;
            body.setLinearVelocity(new Vector2(Constants.PLAYER_SPEED, velocidadY));
        }
    }

    public void moverIzquierda()
    {
        if(isAlive())
        {
            float velocidadY = body.getLinearVelocity().y;
            body.setLinearVelocity(new Vector2(-Constants.PLAYER_SPEED, velocidadY));
        }
    }

    public void jump()
    {
        body.applyLinearImpulse(0,4, body.getPosition().x, body.getPosition().y, true);

    }

    public void detach()
    {
        body.destroyFixture(fixture);
        world.destroyBody(body);
    }

    public boolean isAlive()
    {
        return alive;

    }

    public void setAlive(boolean alive)
    {
        this.alive = alive;

    }

    public boolean isJumping()
    {
        return jumping;

    }

    public void setJumping(boolean jumping)
    {
        this.jumping = jumping;

    }
}