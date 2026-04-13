package Com.ExempleClase.Game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
public class PantallaCarga implements Screen{
    final MainGame mainGame;
    OrthographicCamera camera;

    public PantallaCarga(final MainGame game) {
        this.mainGame = game;
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        mainGame.font.getData().setScale(0.5f);
    }

    @Override
    public void show() {
        mainGame.assetManager.load(AssetDescriptors.bucketTexture);
        mainGame.assetManager.load(AssetDescriptors.dropletTexture);
        mainGame.assetManager.load(AssetDescriptors.background);
        mainGame.assetManager.load(AssetDescriptors.dropSound);
        mainGame.assetManager.load(AssetDescriptors.hurtSound);
        mainGame.assetManager.load(AssetDescriptors.invertSound);
        mainGame.assetManager.load(AssetDescriptors.music);
        mainGame.assetManager.load(AssetDescriptors.musicGameOver);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);

        camera.update();
        mainGame.batch.setProjectionMatrix(camera.combined);

        float progress = mainGame.assetManager.getProgress();

        mainGame.batch.begin();
        String loadingText = "Cargando: " + (int)(progress * 100) + "%";
        mainGame.font.draw(mainGame.batch, loadingText, 250, 250);
        mainGame.batch.end();

        if (mainGame.assetManager.update()) {
            mainGame.setScreen(new MainScreen(mainGame));
            dispose();
        }
    }

    @Override
    public void resize(int width, int height) {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
    }
}
