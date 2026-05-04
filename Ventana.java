package graphics;

import java.awt.image.BufferedImage;

public class Assets {
public static BufferedImage player;
public static BufferedImage pistol;
public static BufferedImage zombie;



    public static void init(){
        player = Loader.ImageLoader("../recursos/survivor_pistol.png");
        pistol=Loader.ImageLoader("../recursos/10.png");
        zombie=Loader.ImageLoader("../recursos/zombie.png");
    }
}
