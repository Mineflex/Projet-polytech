package coreProtector.gameGestion;

import coreProtector.entity.mobs.Goblin;
import coreProtector.entity.mobs.Slime;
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
                for (int j = 0; j < gp.monster.length; j++) {
                    while(gp.monster[j] !=null &&  (gp.monster[j].worldx ==x* gp.tileSize || gp.monster[j].worldx == (x+1) * gp.tileSize|| gp.monster[j].worldx == (x-1) * gp.tileSize ) && (gp.monster[j].worldy ==y* gp.tileSize || gp.monster[j].worldy == (y+1) * gp.tileSize )){
                        x =   rd.nextInt(105,145);

                        y =   rd.nextInt(105,145);
                    }
                }

            }




            if ( i <115){
                gp.monster[i] = new StoneEntity(gp);

            }else {
                gp.monster[i]=new IronEntity(gp);
            }
            gp.monster[i].worldx=x*gp.tileSize;
            gp.monster[i].worldy=y*gp.tileSize;

        }

        for (int i = 150; i < 300 ; i++) {
            int x =   125;

            int y =   125;

            while (((x>=120 && x<=130) && ( y<=145 && y>= 105)) || ((y<=130 && y>=121) && ( x<=145 && x>= 105))  ){
                x =   rd.nextInt(101,149);

                y =   rd.nextInt(101,149);
                for (int j = 0; j < gp.monster.length; j++) {
                    while (gp.monster[j] !=null && gp.monster[j].worldx == x * gp.tileSize && (gp.monster[j].worldy ==y* gp.tileSize || gp.monster[j].worldy == (y+1) * gp.tileSize )){
                        x =   rd.nextInt(105,145);

                        y =   rd.nextInt(105,145);
                    }
                }

            }

            if (i<250){
                gp.monster[i] = new OakWoodEntity(gp);

            }
            else{
                gp.monster[i] = new OakWoodEntity(gp);
            }
            gp.monster[i].worldx=x*gp.tileSize;
            gp.monster[i].worldy=y*gp.tileSize;

        }






    }

    public  void  setDefense(){


    }
}
