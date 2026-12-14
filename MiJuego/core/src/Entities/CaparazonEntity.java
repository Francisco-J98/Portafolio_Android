package Entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.mygdx.game.Constants;

public class CaparazonEntity extends Actor
{
    private World world;
    private Body body;
    private Fixture fixture;
    private Texture texture;

    public CaparazonEntity(World world, Vector2 position, Texture texture)
    {
        this.world = world;
        this.texture = texture;

        BodyDef def = new BodyDef();
        def.position.set(position.x,position.y);
        def.type = BodyDef.BodyType.DynamicBody;
        body = world.createBody(def);

        PolygonShape caparazonShape = new PolygonShape();
        Vector2[] vertices = new Vector2[3];
        vertices[0] = new Vector2(-0.5f,-0.5f);
        vertices[1] = new Vector2(0, 0.5f);
        vertices[2] = new Vector2(0.5f, -0.5f);
        caparazonShape.set(vertices);
        fixture = body.createFixture(caparazonShape, 1);
        fixture.setUserData("caparazon");
        caparazonShape.dispose();

        setSize(1*Constants.PIXELS_IN_METER, 1*Constants.PIXELS_IN_METER);

    }

    @Override
    public void draw(Batch batch, float parentAlpha)
    {
        super.draw(batch, parentAlpha);
        setPosition((body.getPosition().x-0.5f)*Constants.PIXELS_IN_METER,(body.getPosition().y-0.5f)*Constants.PIXELS_IN_METER);
        batch.draw(texture,getX(),getY(),getWidth(),getHeight());
    }

    @Override
    public void act(float delta)
    {
        super.act(delta);

    }

    public void detach()
    {
        body.destroyFixture(fixture);
        world.destroyBody(body);
    }
}