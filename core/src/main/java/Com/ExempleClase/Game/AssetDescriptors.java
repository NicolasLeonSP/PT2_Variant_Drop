package Com.ExempleClase.Game;


import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class AssetDescriptors {

    public static final AssetDescriptor<Texture> danteTexture = new AssetDescriptor<>("dante.png",Texture.class);
    public static final AssetDescriptor<Texture> danteInvTexture = new AssetDescriptor<>("danteInv.png",Texture.class);
    public static final AssetDescriptor<Texture> lunacyTexture = new AssetDescriptor<>("lunacy.png", Texture.class);
    public static final AssetDescriptor<Texture> lunacyInvTexture = new AssetDescriptor<>("lunacyInverted.png", Texture.class);
    public static final AssetDescriptor<Texture> background = new AssetDescriptor<>("background.png", Texture.class);
    public static final AssetDescriptor<Music> music = new AssetDescriptor<>("music.mp3", Music.class);
    public static final AssetDescriptor<Music> musicGameOver = new AssetDescriptor<>("music_game_over.mp3", Music.class);
    public static final AssetDescriptor<Sound> dropSound = new AssetDescriptor<>("lunacy.mp3", Sound.class);
    public static final AssetDescriptor<Sound> hurtSound = new AssetDescriptor<>("hurt.mp3", Sound.class);
    public static final AssetDescriptor<Sound> invertSound = new AssetDescriptor<>("invertControls.mp3", Sound.class);
    public static final AssetDescriptor<BitmapFont> mainFont = new AssetDescriptor<>("font/Bitcount_Grid_Double.fnt", BitmapFont.class);

}
