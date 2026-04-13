package Com.ExempleClase.Game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class MainScreen implements Screen {
        final MainGame mainGame;
        final Stage stage;
        final AssetManager assetManager = new AssetManager();
        final int MAX_LIVES = 3;

        BitmapFont font;
        Music limbusMusic;
        Dante dante;
        Texture fons;
        LunacyHandler lunacyDrops;

        int lunacyGathered;
        int lives = MAX_LIVES;


        public MainScreen(final MainGame game) {
            this.mainGame = game;
            font = new BitmapFont();


            OrthographicCamera camera = new OrthographicCamera();
            camera.setToOrtho(false, 800, 480);
            stage = new Stage(new FitViewport(800, 480, camera)) ;
        }

        @Override
        public void show() {
            loadAssets();
            font = assetManager.get(AssetDescriptors.mainFont);
            limbusMusic = assetManager.get(AssetDescriptors.music);
            limbusMusic.setLooping(true);
            lunacyDrops = new LunacyHandler(assetManager);
            dante = new Dante(assetManager.get(AssetDescriptors.bucketTexture));
            stage.addActor(lunacyDrops);
            stage.addActor(dante);
            Gdx.input.setInputProcessor(new InputHandler(this));
            limbusMusic.play();
        }

        @Override
        public void render(float delta) {
            // Esperem a que estiguin carregats els assets
            while ( !assetManager.update() ) {
                assetManager.getProgress();
            }

            limbusMusic = assetManager.get(AssetDescriptors.music);
            fons = assetManager.get(AssetDescriptors.background);

            ScreenUtils.clear(0, 0, 0.2f, 1);
            if ( lunacyDrops.collectDroplet(dante) ) {
                lunacyGathered++;
            }
            if ( lunacyDrops.checkGroundCollision() ) {
                lives--;
            }

            if (lives <= 0) {
                limbusMusic.stop();
                mainGame.setScreen(new GameOverScreen(mainGame, lunacyGathered));
                return;
            }

            stage.getBatch().begin();

            stage.getBatch().draw(fons ,0,0);
            font.draw(stage.getBatch(), "Lunacy recogida: " + lunacyGathered, 10,460);
            font.getData().setScale(0.35f);
            font.draw(stage.getBatch(), "Vidas restantes: " + lives, 510,460);
            stage.getBatch().end();

            stage.act(delta);
            stage.draw();
        }

        private void loadAssets() {
            assetManager.load(AssetDescriptors.bucketTexture);
            assetManager.load(AssetDescriptors.dropletTexture);
            assetManager.load(AssetDescriptors.background);
            assetManager.load(AssetDescriptors.dropSound);
            assetManager.load(AssetDescriptors.music);
            assetManager.load(AssetDescriptors.mainFont);
            assetManager.finishLoading();
        }

        @Override
        public void resize(int width, int height) {
            mainGame.viewport.update(width, height, true);
        }

        @Override
        public void hide() {
        }

        @Override
        public void pause() {
        }

        @Override
        public void resume() {
        }

        @Override
        public void dispose() {
            assetManager.dispose(); ;
        }
    }

