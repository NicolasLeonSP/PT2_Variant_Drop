package Com.ExempleClase.Game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.utils.ScreenUtils;

public class MainMenu implements Screen {

    final MainGame mainGame;

    OrthographicCamera camera;


    public MainMenu(final MainGame mainGame) {
        this.mainGame = mainGame;

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLACK);

        mainGame.viewport.apply();
        mainGame.batch.setProjectionMatrix(mainGame.viewport.getCamera().combined);

        mainGame.batch.begin();
        //draw text. Remember that x and y are in meters
        mainGame.font.draw(mainGame.batch, "Bienvenido a Lunacy Collector!! ", 0, 3f);
        mainGame.font.getData().setScale(0.005f);
        mainGame.font.draw(mainGame.batch, "Presiona donde puedas para iniciar!", 0, 1);

        mainGame.batch.end();

        if (Gdx.input.isTouched()) {
            mainGame.setScreen(new PantallaCarga(mainGame));
            dispose();
        }
    }

    @Override
    public void resize(int width, int height) {
        mainGame.viewport.update(width, height, true);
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

    @Override
    public void dispose() {

    }
}

