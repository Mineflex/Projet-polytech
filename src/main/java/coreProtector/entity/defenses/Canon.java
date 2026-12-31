package coreProtector.entity.defenses;

import coreProtector.entity.Entity;
import coreProtector.entity.projectiles.CanonBall;
import coreProtector.entity.projectiles.Fire;
import coreProtector.gameGestion.GamePanel;

import java.awt.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Canon extends Entity {



    GamePanel gp;
    public Canon(GamePanel gp) {
        super(gp);



        name= "Canon";
        DefType="Canon";

        level=1;
        maxLevel=2;

        nextLevel = new FlameThrower(gp);
        speed =0;
        maxLife=5;
        life=maxLife;
        int defenseLevel=1;
        maxCooldown=60*5;
        cooldown=60*5;
        this.gp=gp;
        sizeMultiplier=1;
        hitBox=new Rectangle(0 + gp.scale *8*sizeMultiplier,0 + gp.scale *8*sizeMultiplier ,gp.scale*16*sizeMultiplier,gp.scale*16*sizeMultiplier);
        hitBoxDefaultY=hitBox.y;
        hitBoxDefaultX=hitBox.x;
        projectile=  new CanonBall(gp);
        builtCost = new ArrayList<>(
                Arrays.asList(
                        0, //gold
                        10 , //oak
                        0, //birch
                        0 , //dark
                        0 , //cherry
                        0 , //brazier
                        0 ,//charged wood
                        10 , //rock
                        0,//iron
                        0,//titane
                        0, //rubis
                        0 // onyx
                )
        );
        upCost = new ArrayList<>(
                Arrays.asList(
                        3, //gold
                        10 , //oak
                        0, //birch
                        0 , //dark
                        0 , //cherry
                        0 , //brazier
                        0 ,//charged wood
                        10, //rock
                        10,//iron
                        0,//titane
                        0, //rubis
                        0 // onyx
                )
        );

        getImage();
    }
    public void getImage(){

        up1=setup("/defense/canon/lvl1_canon_sprite08");
        up2=setup("/defense/canon/lvl1_canon_sprite09");
        up3=setup("/defense/canon/lvl1_canon_sprite10");
        up4=setup("/defense/canon/lvl1_canon_sprite11");
        down1=setup("/defense/canon/lvl1_canon_sprite12");
        down2=setup("/defense/canon/lvl1_canon_sprite13");
        down3=setup("/defense/canon/lvl1_canon_sprite14");
        down4=setup("/defense/canon/lvl1_canon_sprite15");
        left1=setup("/defense/canon/lvl1_canon_sprite04");
        left2=setup("/defense/canon/lvl1_canon_sprite05");
        left3=setup("/defense/canon/lvl1_canon_sprite06");
        left4=setup("/defense/canon/lvl1_canon_sprite07");
        right1=setup("/defense/canon/lvl1_canon_sprite00");
        right2=setup("/defense/canon/lvl1_canon_sprite01");
        right3=setup("/defense/canon/lvl1_canon_sprite02");
        right4=setup("/defense/canon/lvl1_canon_sprite03");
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
        }

    }


}
