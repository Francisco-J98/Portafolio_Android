package Entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.mygdx.game.Constants;

public class FloorEntity extends Actor {

    public World world;
    public Body body;
    public Fixture fixture;
    TextureRegion textureRegion;

    public FloorEntity (World world, Vector2 position, float width, float height, Texture textura){

        textura.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        textureRegion=new TextureRegion(textura,0,0,width,height);

        BodyDef def = new BodyDef();
        def.position.set(position.x + (width/2), position.y - (height/2));
        def.type = BodyDef.BodyType.StaticBody;
        body = world.createBody(def);

        PolygonShape floorShape = new PolygonShape();
        floorShape.setAsBox(width/2, height/2);
        fixture = body.createFixture(floorShape,1);
        fixture.setUserData("floor");
        floorShape.dispose();

        setSize(width*Constants.PIXELS_IN_METER, height*Constants.PIXELS_IN_METER);
        setPosition(position.x*Constants.PIXELS_IN_METER, (position.y-height)*Constants.PIXELS_IN_METER);

    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        super.draw(batch, parentAlpha);
        batch.draw(textureRegion,getX(),getY(),getWidth(),getHeight());
    }

    @Override
    public void act(float delta) {
        super.act(delta);
    }

    public void detach(){
        body.destroyFixture(fixture);
        world.destroyBody(body);
    }
}
