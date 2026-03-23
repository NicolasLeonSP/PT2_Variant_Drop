package Com.ExempleClase.Game;


import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;

public class AssetDescriptors {

    public static final AssetDescriptor<Texture> bucketTexture = new AssetDescriptor<>("dante2.png",Texture.class);
    public static final AssetDescriptor<Texture> dropletTexture = new AssetDescriptor<>("lunacy.png", Texture.class);
    public static final AssetDescriptor<Texture> background = new AssetDescriptor<>("background.png", Texture.class);
    public static final AssetDescriptor<Music> rainMusic = new AssetDescriptor<>("music.mp3", Music.class);
    public static final AssetDescriptor<Sound> dropSound = new AssetDescriptor<>("lunacy.mp3", Sound.class);
}
