package Com.ExempleClase.Game;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class Dante extends Image {

    public Dante(Texture texture) {
        super(texture);
        setPosition((float) 800 / 2 - (float) 100 / 2, 0);
        setSize(100, 100);
    }

    public void changeTexture(Texture textureNew){
        setDrawable(new TextureRegionDrawable(textureNew));
    }


}
