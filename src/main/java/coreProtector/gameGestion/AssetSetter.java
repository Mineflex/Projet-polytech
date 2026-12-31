package coreProtector.gameGestion;

import coreProtector.entity.defenses.CoreBox;
import coreProtector.entity.defenses.CoreVisualDown;
import coreProtector.entity.defenses.CoreVisualUp;
import coreProtector.entity.mobs.Goblin;
import coreProtector.entity.naturalResources.*;
import coreProtector.items.ExperienceOrb;

import java.util.Random;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp){
        this.gp=gp;
    }

    public void setItem(){
        gp.itm[0]=new ExperienceOrb(gp);
        gp.itm[0].worldX= 120 * gp.tileSize;
        gp.itm[0].worldY=120 * gp.tileSize;
        gp.itm[0].stack=100;


        gp.itm[1]=new ExperienceOrb(gp);
        gp.itm[1].worldX= 115 * gp.tileSize;
        gp.itm[1].worldY=120 * gp.tileSize;
        gp.itm[1].stack=20000;

        gp.itm[2]=new ExperienceOrb(gp);
        gp.itm[2].worldX= 120 * gp.tileSize;
        gp.itm[2].worldY=115 * gp.tileSize;
        gp.itm[2].stack=1000000000;



    }
    public void setMonster(){

        //ressources zone 1
        Random rd = new Random();

        for (int i = 0; i < 150 ; i++) {
            int x =   125;

            int y =   125;

            while (((x>=120 && x<=130) && ( y<=145 && y>= 105)) || ((y<=130 && y>=121) && ( x<=145 && x>= 105))  ){
                x =   rd.nextInt(101,149);

                y =   rd.nextInt(101,149);
                for (int j = 0; j < gp.ressources.length; j++) {
                    while(gp.ressources[j] !=null &&  (gp.ressources[j].worldx ==x* gp.tileSize || gp.ressources[j].worldx == (x+1) * gp.tileSize|| gp.ressources[j].worldx == (x-1) * gp.tileSize ) && (gp.ressources[j].worldy ==y* gp.tileSize || gp.ressources[j].worldy == (y+1) * gp.tileSize )){
                        x =   rd.nextInt(105,145);

                        y =   rd.nextInt(105,145);
                    }
                }

            }




            if ( i <115){
                gp.ressources[i] = new StoneEntity(gp);

            }else {
                gp.ressources[i]=new IronEntity(gp);
            }
            gp.ressources[i].worldx=x*gp.tileSize;
            gp.ressources[i].worldy=y*gp.tileSize;

        }

        for (int i = 150; i < 300 ; i++) {
            int x =   125;

            int y =   125;

            while (((x>=120 && x<=130) && ( y<=145 && y>= 105)) || ((y<=130 && y>=121) && ( x<=145 && x>= 105))  ){
                x =   rd.nextInt(101,149);

                y =   rd.nextInt(101,149);
                for (int j = 0; j < gp.ressources.length; j++) {
                    while (gp.ressources[j] !=null && gp.ressources[j].worldx == x * gp.tileSize && (gp.ressources[j].worldy ==y* gp.tileSize || gp.ressources[j].worldy == (y+1) * gp.tileSize )){
                        x =   rd.nextInt(105,145);

                        y =   rd.nextInt(105,145);
                    }
                }

            }

            if (i<250){
                gp.ressources[i] = new OakWoodEntity(gp);

            }
            else{
                gp.ressources[i] = new OakWoodEntity(gp);
            }
            gp.ressources[i].worldx=x*gp.tileSize;
            gp.ressources[i].worldy=y*gp.tileSize;

        }

        gp.monster[400]=new Goblin(gp);
        gp.monster[400].worldx=114 * gp.tileSize;
        gp.monster[400].worldy=125 * gp.tileSize;

        gp.monster[401]=new Goblin(gp);
        gp.monster[401].worldx=114 * gp.tileSize;
        gp.monster[401].worldy=124 * gp.tileSize;

        gp.monster[402]=new Goblin(gp);
        gp.monster[402].worldx=114 * gp.tileSize;
        gp.monster[402].worldy=126 * gp.tileSize;

        gp.monster[403]=new Goblin(gp);
        gp.monster[403].worldx=114 * gp.tileSize;
        gp.monster[403].worldy=125 * gp.tileSize;

    }

    public  void  setDefense(){

        gp.defense[0]=new CoreBox(gp);
        gp.defense[0].worldx=125* gp.tileSize;
        gp.defense[0].worldy=125* gp.tileSize;

        gp.core[1]=new CoreVisualUp(gp);
        gp.core[1].worldx=124* gp.tileSize;
        gp.core[1].worldy=124* gp.tileSize;
        gp.core[1].direction="up";

        gp.core[2]=new CoreVisualUp(gp);
        gp.core[2].worldx=125* gp.tileSize;
        gp.core[2].worldy=124* gp.tileSize;
        gp.core[2].direction="down";


        gp.core[3]=new CoreVisualUp(gp);
        gp.core[3].worldx=126* gp.tileSize;
        gp.core[3].worldy=124* gp.tileSize;
        gp.core[3].direction="left";

        gp.core[4]=new CoreVisualUp(gp);
        gp.core[4].worldx=124* gp.tileSize;
        gp.core[4].worldy=125* gp.tileSize;
        gp.core[4].direction="right";

        gp.core[5]=new CoreVisualDown(gp);
        gp.core[5].worldx=126* gp.tileSize;
        gp.core[5].worldy=125* gp.tileSize;
        gp.core[5].direction="up";

        gp.core[6]=new CoreVisualDown(gp);
        gp.core[6].worldx=124* gp.tileSize;
        gp.core[6].worldy=126* gp.tileSize;
        gp.core[6].direction="down";

        gp.core[7]=new CoreVisualDown(gp);
        gp.core[7].worldx=125* gp.tileSize;
        gp.core[7].worldy=126* gp.tileSize;
        gp.core[7].direction="left";

        gp.core[8]=new CoreVisualDown(gp);
        gp.core[8].worldx=126* gp.tileSize;
        gp.core[8].worldy=126* gp.tileSize;
        gp.core[8].direction="right";


    }
}
