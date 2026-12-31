package coreProtector.entity.defenses;

import coreProtector.entity.Entity;
import coreProtector.gameGestion.GamePanel;

import java.awt.*;

public class CoreBox extends Entity {



    GamePanel gp;
    public CoreBox(GamePanel gp) {
        super(gp);



        name= "Core Box";
        DefType="Core";

        level=1;
        maxLevel=1;

        speed =0;
        maxLife=100;
        life=maxLife;
        int defenseLevel=1;
        this.gp=gp;
        sizeMultiplier=1;
        direction="up";
        hitBox=new Rectangle(0 - gp.scale *32*sizeMultiplier,0 - gp.scale *32*sizeMultiplier ,gp.scale*32*3*sizeMultiplier,gp.scale*32*3*sizeMultiplier);
        hitBoxDefaultY=hitBox.y;
        hitBoxDefaultX=hitBox.x;



        getImage();
    }
    public void getImage(){

        up1=setup("/core/core_sprite_4");
        up2=setup("/core/core_sprite_4");
        up3=setup("/core/core_sprite_4");
        up4=setup("/core/core_sprite_4");
        down1=setup("/core/core_sprite_0");
        down2=setup("/core/core_sprite_0");
        down3=setup("/core/core_sprite_0");
        down4=setup("/core/core_sprite_0");
        left1=setup("/core/core_sprite_0");
        left2=setup("/core/core_sprite_0");
        left3=setup("/core/core_sprite_0");
        left4=setup("/core/core_sprite_0");
        right1=setup("/core/core_sprite_0");
        right2=setup("/core/core_sprite_0");
        right3=setup("/core/core_sprite_0");
        right4=setup("/core/core_sprite_0");





    }public void setActionCore(int corePos){



    }


}
