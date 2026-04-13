package Com.ExempleClase.Game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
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
        final int vidasMaximas = 3;
        final int lunacyPorNivel = 10;
        public boolean isMovementInverted = false;
        public boolean isLunacyInverted = false;

        BitmapFont font;
        Music limbusMusic;
        Dante dante;
        Texture fons;
        LunacyHandler lunacyDrops;

        int lunacyGathered;
        int lives = vidasMaximas;
        int currentLevel = 1;


        public MainScreen(final MainGame game) {
            this.mainGame = game;
            font = new BitmapFont();


            OrthographicCamera camera = new OrthographicCamera();
            camera.setToOrtho(false, 800, 480);
            stage = new Stage(new FitViewport(800, 480, camera)) ;
        }

        @Override
        public void show() {
            font = mainGame.assetManager.get(AssetDescriptors.mainFont);
            limbusMusic = mainGame.assetManager.get(AssetDescriptors.music);
            limbusMusic.setLooping(true);
            lunacyDrops = new LunacyHandler(this);
            dante = new Dante(mainGame.assetManager.get(AssetDescriptors.danteTexture));
            stage.addActor(lunacyDrops);
            stage.addActor(dante);
            Gdx.input.setInputProcessor(new InputHandler(this));
            limbusMusic.play();
        }

        @Override
        public void render(float delta) {
            limbusMusic = mainGame.assetManager.get(AssetDescriptors.music);
            fons = mainGame.assetManager.get(AssetDescriptors.background);

            ScreenUtils.clear(0, 0, 0.2f, 1);
            if ( lunacyDrops.collectDroplet(dante) ) {
                if (isLunacyInverted) {
                    lives--;
                } else {
                    lunacyGathered++;
                    checkLevelUp();
                }
            }
            if ( lunacyDrops.checkGroundCollision() ) {
                if (isLunacyInverted) {
                    lunacyGathered++;
                    checkLevelUp();
                } else {
                    lives--;
                }
                if (lives > 0) {
                    mainGame.assetManager.get(AssetDescriptors.hurtSound).play();
                }
            }

            if (lives <= 0) {
                limbusMusic.stop();
                mainGame.setScreen(new GameOverScreen(mainGame, lunacyGathered));
                return;
            }

            stage.getBatch().begin();

            stage.getBatch().draw(fons ,0,0);
            font.draw(stage.getBatch(), "Lunacy: " + lunacyGathered + " | Nivel: " + currentLevel, 10, 460);
            font.getData().setScale(0.35f);
            font.draw(stage.getBatch(), "Vidas: " + lives, 630, 460);stage.getBatch().end();

            stage.act(delta);
            stage.draw();
        }

        private void checkLevelUp() {
            int newLevel = (lunacyGathered / lunacyPorNivel) + 1;

            if (newLevel > currentLevel) {
                currentLevel = newLevel;
                float speedMultiplier = 1.0f + (currentLevel * 0.2f);
                lunacyDrops.setmultiplicadorVelocidad(speedMultiplier);
                isMovementInverted = currentLevel % 3 == 0;
                isLunacyInverted = currentLevel % 5 == 0;
                if (isMovementInverted) {
                    mainGame.assetManager.get(AssetDescriptors.invertSound).play();
                    dante.changeTexture(mainGame.assetManager.get(AssetDescriptors.danteInvTexture));
                } else {
                    dante.changeTexture(mainGame.assetManager.get(AssetDescriptors.danteTexture));
                }
                if (isLunacyInverted) {
                    mainGame.assetManager.get(AssetDescriptors.invertSound).play();
                    lunacyDrops.resetTexture(mainGame.assetManager.get(AssetDescriptors.lunacyInvTexture));
                } else {
                    lunacyDrops.resetTexture(mainGame.assetManager.get(AssetDescriptors.lunacyTexture));
                }
            }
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
        }
    }

