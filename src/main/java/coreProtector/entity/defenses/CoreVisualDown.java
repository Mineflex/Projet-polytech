package coreProtector.entity.defenses;

import coreProtector.entity.Entity;
import coreProtector.gameGestion.GamePanel;

import java.awt.*;

public class CoreVisualDown extends Entity {



    GamePanel gp;
    public CoreVisualDown(GamePanel gp) {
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

        up1=setup("/core/core_sprite_5");
        up2=setup("/core/core_sprite_5");
        up3=setup("/core/core_sprite_5");
        up4=setup("/core/core_sprite_5");
        down1=setup("/core/core_sprite_6");
        down2=setup("/core/core_sprite_6");
        down3=setup("/core/core_sprite_6");
        down4=setup("/core/core_sprite_6");
        left1=setup("/core/core_sprite_7");
        left2=setup("/core/core_sprite_7");
        left3=setup("/core/core_sprite_7");
        left4=setup("/core/core_sprite_7");
        right1=setup("/core/core_sprite_8");
        right2=setup("/core/core_sprite_8");
        right3=setup("/core/core_sprite_8");
        right4=setup("/core/core_sprite_8");





    }public void setActionCore(int corePos){



    }


}
