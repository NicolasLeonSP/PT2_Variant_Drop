package Com.ExempleClase.Game;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.ui.Image;

public class Lunacy extends Image {

    public Lunacy(Texture texture) {
        super(texture);
        setPosition(MathUtils.random(0, 800-64), 480-64);
        setSize(64, 64);
    }
    @Override
    public void act(float delta) {
        super.act(delta);
        if ( getY() == 0 )
            getParent().removeActor(this);
    }
    public boolean inDante(Dante dante) {
        Rectangle rectangleDroplet = new Rectangle(getX(), getY(), getWidth(), getHeight());
        Rectangle rectangleBucket = new Rectangle(dante.getX(), dante.getY(), dante.getWidth(), dante.getHeight());
        return rectangleDroplet.overlaps(rectangleBucket);
    }
}
