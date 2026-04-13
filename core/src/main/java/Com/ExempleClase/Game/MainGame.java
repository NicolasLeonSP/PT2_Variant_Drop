package Com.ExempleClase.Game;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;


public class MainGame extends com.badlogic.gdx.Game {

    public SpriteBatch batch;
    public BitmapFont font;
    public FitViewport viewport;
    final AssetManager assetManager = new AssetManager();


    public void create() {
        loadAssets();
        batch = new SpriteBatch();
        // use libGDX's default font
        font = new BitmapFont();
        font = assetManager.get(AssetDescriptors.mainFont);
        font.setColor(com.badlogic.gdx.graphics.Color.WHITE);
        viewport = new FitViewport(8, 5);

        font.setUseIntegerPositions(false);
        font.getData().setScale(viewport.getWorldHeight() / Gdx.graphics.getHeight());

        this.setScreen(new MainMenu(this));
    }

    public void render() {
        super.render();
    }

    public void dispose() {
        batch.dispose();
        font.dispose();
    }

    private void loadAssets() {
        assetManager.load(AssetDescriptors.mainFont);
        assetManager.finishLoading();
    }
}
