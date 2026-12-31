package coreProtector.entity.defenses;


import coreProtector.entity.Entity;
import coreProtector.entity.projectiles.InvisibleSpikeUp;
import coreProtector.gameGestion.GamePanel;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class PricklyGround_iron extends Entity{


    GamePanel gp;


    public PricklyGround_iron(GamePanel gp) {
        super(gp);
        projectile= new InvisibleSpikeUp(gp);

        name= "Iron Prickly Ground";
        DefType="Spick";
        level=2;
        maxLevel=2;

        speed =0;
        maxLife=180;
        life=maxLife;
        int defenseLevel=2;
        maxCooldown=30*3;
        cooldown=maxCooldown;
        this.gp=gp;
        hitBox=new Rectangle(0 ,0  ,0,0);
        hitBoxDefaultY=hitBox.y;
        hitBoxDefaultX=hitBox.x;


        builtCost = new ArrayList<>(
                Arrays.asList(
                        0, //gold
                        10 , //oak
                        0, //birch
                        0 , //dark
                        0 , //cherry
                        0 , //brazier
                        0 ,//charged wood
                        0 , //rock
                        0,//iron
                        0,//titane
                        0, //rubis
                        0 // onyx
                )
        );


        getImage();
    }
    public void getImage(){

        up1=setup("/defense/pricklyground/pikpik_lvl2");
        up2=setup("/defense/pricklyground/pikpik_lvl2");
        up3=setup("/defense/pricklyground/pikpik_lvl2");
        up4=setup("/defense/pricklyground/pikpik_lvl2");
        down1=setup("/defense/pricklyground/pikpik_lvl2");
        down2=setup("/defense/pricklyground/pikpik_lvl2");
        down3=setup("/defense/pricklyground/pikpik_lvl2");
        down4=setup("/defense/pricklyground/pikpik_lvl2");
        left1=setup("/defense/pricklyground/pikpik_lvl2");
        left2=setup("/defense/pricklyground/pikpik_lvl2");
        left3=setup("/defense/pricklyground/pikpik_lvl2");
        left4=setup("/defense/pricklyground/pikpik_lvl2");
        right1=setup("/defense/pricklyground/pikpik_lvl2");
        right2=setup("/defense/pricklyground/pikpik_lvl2");
        right3=setup("/defense/pricklyground/pikpik_lvl2");
        right4=setup("/defense/pricklyground/pikpik_lvl2");
        hitDown1=setup("/playerSprites/player_sprite16");
        hitDown2=setup("/playerSprites/player_sprite17");
        hitUp1=setup("/playerSprites/player_sprite18");
        hitUp2=setup("/playerSprites/player_sprite19");
        hitLeft1=setup("/playerSprites/player_sprite20");
        hitLeft2=setup("/playerSprites/player_sprite21");
        hitRight1=setup("/playerSprites/player_sprite22");
        hitRight2=setup("/playerSprites/player_sprite23");




    }public void setAction(){
        cooldown--;
        if (cooldown<=0){

            projectile.set(worldx,worldy,direction,true,this);
            gp.projectileList.add(projectile);
            cooldown=maxCooldown;
            life -= 1;
        }

    }



}
