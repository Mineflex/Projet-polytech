package coreProtector.entity.defenses;


import coreProtector.entity.Entity;
import coreProtector.entity.projectiles.InvisibleSpike;
import coreProtector.gameGestion.GamePanel;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class PricklyGround_wood extends Entity{


    GamePanel gp;


    public PricklyGround_wood(GamePanel gp) {
        super(gp);
        projectile= new InvisibleSpike(gp);

        name= "Wooden Prickly Ground";
        DefType="Spick";

        level=1;
        maxLevel=2;

        speed =0;
        maxLife=60;
        life=maxLife;
        int defenseLevel=1;
        maxCooldown=30*3;
        cooldown=maxCooldown;
        this.gp=gp;
        hitBox=new Rectangle(0 ,0  ,0,0);
        hitBoxDefaultY=hitBox.y;
        hitBoxDefaultX=hitBox.x;
        nextLevel = new PricklyGround_iron(gp);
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
        upCost = new ArrayList<>(
                Arrays.asList(
                        3, //gold
                        5 , //oak
                        0, //birch
                        0 , //dark
                        0 , //cherry
                        0 , //brazier
                        0 ,//charged wood
                        5, //rock
                        10,//iron
                        0,//titane
                        0, //rubis
                        0 // onyx
                )
        );


        getImage();
    }
    public void getImage(){

        up1=setup("/defense/pricklyground/pikpik_lvl1");
        up2=setup("/defense/pricklyground/pikpik_lvl1");
        up3=setup("/defense/pricklyground/pikpik_lvl1");
        up4=setup("/defense/pricklyground/pikpik_lvl1");
        down1=setup("/defense/pricklyground/pikpik_lvl1");
        down2=setup("/defense/pricklyground/pikpik_lvl1");
        down3=setup("/defense/pricklyground/pikpik_lvl1");
        down4=setup("/defense/pricklyground/pikpik_lvl1");
        left1=setup("/defense/pricklyground/pikpik_lvl1");
        left2=setup("/defense/pricklyground/pikpik_lvl1");
        left3=setup("/defense/pricklyground/pikpik_lvl1");
        left4=setup("/defense/pricklyground/pikpik_lvl1");
        right1=setup("/defense/pricklyground/pikpik_lvl1");
        right2=setup("/defense/pricklyground/pikpik_lvl1");
        right3=setup("/defense/pricklyground/pikpik_lvl1");
        right4=setup("/defense/pricklyground/pikpik_lvl1");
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
