package Com.ExempleClase.Game;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class Lunacy extends Image {

    private boolean invertido;

    public Lunacy(Texture texture, boolean inv) {
        super(texture);
        this.invertido = inv;
        setPosition(MathUtils.random(0, 800-64), 480-64);
        setSize(64, 64);
    }
    @Override
    public void act(float delta) {
        super.act(delta);
    }
    public boolean getInvertido() {
        return invertido;
    }
    public boolean inDante(Dante dante) {
        Rectangle rectangleDroplet = new Rectangle(getX(), getY(), getWidth(), getHeight());
        Rectangle rectangleBucket = new Rectangle(dante.getX(), dante.getY(), dante.getWidth(), dante.getHeight());
        return rectangleDroplet.overlaps(rectangleBucket);
    }

    public void changeTexture(Texture textureNew){
        setDrawable(new TextureRegionDrawable(textureNew));
    }
}
