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
    final MainScreen mainScreen;
    private Texture texture;
    private final Sound dropSound;
    private float multiplicadorVelocidad = 1.0f;

    public LunacyHandler(MainScreen mainScreen) {
        this.mainScreen = mainScreen;
        texture = mainScreen.mainGame.assetManager.get(AssetDescriptors.lunacyTexture);
        dropSound = mainScreen.mainGame.assetManager.get(AssetDescriptors.dropSound);
        lastDropletTime = TimeUtils.nanoTime();
        spawnDroplet();

    }

    public void setmultiplicadorVelocidad(float multiplicador) {
        this.multiplicadorVelocidad = multiplicador;
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        if (mainScreen.isLunacyInverted) {
            texture = mainScreen.mainGame.assetManager.get(AssetDescriptors.lunacyInvTexture);
        }
        else {
            texture = mainScreen.mainGame.assetManager.get(AssetDescriptors.lunacyTexture);
        }
        spawnDroplet();
    }

    private void spawnDroplet() {
        long baseInterval = 1000000000L;
        long currentSpawnInterval = (long) (baseInterval / multiplicadorVelocidad);
        if ( TimeUtils.nanoTime() - lastDropletTime > currentSpawnInterval){
            lastDropletTime = TimeUtils.nanoTime();
            Lunacy lunacy = new Lunacy(texture, mainScreen.isLunacyInverted);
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

    public void resetTexture(Texture texture){
        for (Actor actor : getChildren()) {
            Lunacy lunacy = (Lunacy) actor;
            lunacy.changeTexture(texture);
        }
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
