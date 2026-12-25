package coreProtector.items;

import coreProtector.gameGestion.GamePanel;
import coreProtector.items.SuperItem;

import javax.imageio.ImageIO;
import java.io.IOException;

public class RubyItem extends SuperItem {

    GamePanel gp;

    public RubyItem(GamePanel gp){

        this.gp=gp;
        name="RubyItem";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/items/ruby_item.png"));
            uTool.scaledImage(image,gp.tileSize ,gp.tileSize );
        }catch (IOException e){
            e.printStackTrace();
        }


    }
}
