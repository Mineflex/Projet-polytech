package coreProtector.entity.projectiles;

import coreProtector.gameGestion.GamePanel;

public class InvisibleSpikeUp extends Projectile {
    //pour les sols piquant de lvl2 refractor si le nom ne convient pas
    GamePanel gp;
    public InvisibleSpikeUp(GamePanel gp) {
        super(gp);
        this.gp=gp;

        hitBoxDefaultX = 30;
        hitBoxDefaultY =30;
        name="Invisible2";
        speed=0;
        maxLife=10;
        life=maxLife;
        strength=2;
        getImage();

    }

    public void getImage(){
        up1=setup("/defense/projectile/Invisible");
        up2=setup("/defense/projectile/Invisible");
        up3=setup("/defense/projectile/Invisible");
        up4=setup("/defense/projectile/Invisible");
        down1=setup("/defense/projectile/Invisible");
        down2=setup("/defense/projectile/Invisible");
        down3=setup("/defense/projectile/Invisible");
        down4=setup("/defense/projectile/Invisible");
        left1=setup("/defense/projectile/Invisible");
        left2=setup("/defense/projectile/Invisible");
        left3=setup("/defense/projectile/Invisible");
        left4=setup("/defense/projectile/Invisible");
        right1=setup("/defense/projectile/Invisible");
        right2=setup("/defense/projectile/Invisible");
        right3=setup("/defense/projectile/Invisible");
        right4=setup("/defense/projectile/Invisible");
    }


}
