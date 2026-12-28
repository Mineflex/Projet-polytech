package coreProtector.entity.defenses;

import coreProtector.entity.Entity;
import coreProtector.gameGestion.GamePanel;

import java.awt.*;

public class CoreVisualUp extends Entity {



    GamePanel gp;
    public CoreVisualUp(GamePanel gp) {
        super(gp);



        name= "Core Visual Up";
        level=1;
        maxLevel=1;

        speed =0;
        maxLife=1;
        life=maxLife;
        int defenseLevel=1;
        this.gp=gp;
        sizeMultiplier=1;
        direction="up";

        hitBox=new Rectangle(0 ,0,0,0);
        hitBoxDefaultY=hitBox.y;
        hitBoxDefaultX=hitBox.x;



        getImage();
    }
    public void getImage(){

        up1=setup("/core/core_sprite_0");
        up2=setup("/core/core_sprite_0");
        up3=setup("/core/core_sprite_0");
        up4=setup("/core/core_sprite_0");
        down1=setup("/core/core_sprite_1");
        down2=setup("/core/core_sprite_1");
        down3=setup("/core/core_sprite_1");
        down4=setup("/core/core_sprite_1");
        left1=setup("/core/core_sprite_2");
        left2=setup("/core/core_sprite_2");
        left3=setup("/core/core_sprite_2");
        left4=setup("/core/core_sprite_2");
        right1=setup("/core/core_sprite_3");
        right2=setup("/core/core_sprite_3");
        right3=setup("/core/core_sprite_3");
        right4=setup("/core/core_sprite_3");





    }public void setActionCore(int corePos){



    }


}
