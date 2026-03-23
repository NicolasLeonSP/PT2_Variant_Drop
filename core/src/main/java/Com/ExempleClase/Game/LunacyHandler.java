package Com.ExempleClase.Game;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.utils.TimeUtils;

import java.util.Iterator;

public class LunacyHandler extends Group {
    private long lastDropletTime;
    private final long DROPLET_TIME_INTERVAL = 1000000000;
    private final Texture texture;
    private final Sound dropSound;

    public LunacyHandler(AssetManager assetManager) {
        texture = assetManager.get(AssetDescriptors.dropletTexture);
        dropSound = assetManager.get(AssetDescriptors.dropSound);
        lastDropletTime = TimeUtils.nanoTime();
        spawnDroplet();

    }

    @Override
    public void act(float delta) {
        super.act(delta);
        spawnDroplet();
    }

    private void spawnDroplet() {
        if ( TimeUtils.nanoTime() - lastDropletTime > DROPLET_TIME_INTERVAL ){
            lastDropletTime = TimeUtils.nanoTime();
            Lunacy lunacy = new Lunacy(texture);
            lunacy.addAction(Actions.moveTo(lunacy.getX(), 0,2));
            addActor(lunacy);
        }
    }
    public boolean collectDroplet(Dante dante) {
        boolean result = false;

        Iterator<Actor> it = getChildren().iterator();

        while ( it.hasNext()) {
            Lunacy lunacy = (Lunacy) it.next();
            if ( lunacy.inDante(dante) ) {
                removeActor(lunacy);
                result = true;
                dropSound.play();
            }
        }
        return result;
    }

}
