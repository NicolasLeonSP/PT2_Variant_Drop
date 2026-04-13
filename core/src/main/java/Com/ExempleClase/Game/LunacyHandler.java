package Com.ExempleClase.Game;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.utils.TimeUtils;

public class LunacyHandler extends Group {
    private long lastDropletTime;
    private final Texture texture;
    private final Sound dropSound;
    private float multiplicadorVelocidad = 1.0f;

    public LunacyHandler(AssetManager assetManager) {
        texture = assetManager.get(AssetDescriptors.dropletTexture);
        dropSound = assetManager.get(AssetDescriptors.dropSound);
        lastDropletTime = TimeUtils.nanoTime();
        spawnDroplet();

    }

    public void setmultiplicadorVelocidad(float multiplicador) {
        this.multiplicadorVelocidad = multiplicador;
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        spawnDroplet();
    }

    private void spawnDroplet() {
        long baseInterval = 1000000000L;
        long currentSpawnInterval = (long) (baseInterval / multiplicadorVelocidad);
        if ( TimeUtils.nanoTime() - lastDropletTime > currentSpawnInterval){
            lastDropletTime = TimeUtils.nanoTime();
            Lunacy lunacy = new Lunacy(texture);
            float fallDuration = 2.0f / multiplicadorVelocidad;
            lunacy.addAction(Actions.moveTo(lunacy.getX(), 0,fallDuration));
            addActor(lunacy);
        }
    }
    public boolean collectDroplet(Dante dante) {
        boolean result = false;

        for (Actor actor : getChildren()) {
            Lunacy lunacy = (Lunacy) actor;
            if (lunacy.inDante(dante)) {
                removeActor(lunacy);
                result = true;
                dropSound.play();
            }
        }
        return result;
    }

    public boolean checkGroundCollision() {
        boolean result = false;
        for (Actor actor : getChildren()) {
                Lunacy lunacy = (Lunacy) actor;
                if (lunacy.getY() <= 0) {
                    removeActor(lunacy);
                    result = true;
                }

        }
        return result;
    }

}
