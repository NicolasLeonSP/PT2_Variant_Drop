package Com.ExempleClase.Game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.utils.ScreenUtils;

public class GameOverScreen implements Screen {
    final MainGame game;
    OrthographicCamera camera;
    int score;
    final AssetManager assetManager = new AssetManager();
    Music limbusMusic;

    public GameOverScreen(final MainGame game, int score) {
        this.game = game;
        this.score = score;
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
    }

    @Override
    public void show() {
        loadAssets();
        limbusMusic = assetManager.get(AssetDescriptors.musicGameOver);
        limbusMusic.setLooping(true);

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);

        camera.update();
        game.batch.setProjectionMatrix(camera.combined);

        game.batch.begin();
        game.font.getData().setScale(0.7f);
        game.font.draw(game.batch, "GAME OVER", 200, 300);
        game.font.draw(game.batch, "Lunacy recogida: " + score, 90, 240);
        game.font.draw(game.batch, "Haz clic para reintentar", 0, 150);
        game.batch.end();

        if (Gdx.input.justTouched()) {
            limbusMusic.stop();
            game.setScreen(new MainScreen(game));
            dispose();
        }
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override public void dispose() { }

    private void loadAssets() {
        assetManager.load(AssetDescriptors.musicGameOver);
        assetManager.finishLoading();
    }
}
