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

        gp.monster[0]= new Goblin(gp);
        gp.monster[0].worldx=115*gp.tileSize;
        gp.monster[0].worldy=125*gp.tileSize;



        gp.monster[1]= new Slime(gp);
        gp.monster[1].worldx=116*gp.tileSize;
        gp.monster[1].worldy=125*gp.tileSize;

        gp.monster[2]= new DarkOakWoodEntity(gp);
        gp.monster[2].worldx=110*gp.tileSize;
        gp.monster[2].worldy=115*gp.tileSize;

        gp.monster[3]= new CherryWoodEntity(gp);
        gp.monster[3].worldx=115*gp.tileSize;
        gp.monster[3].worldy=110*gp.tileSize;

        gp.monster[4]= new BlazingWoodEntity(gp);
        gp.monster[4].worldx=110*gp.tileSize;
        gp.monster[4].worldy=110*gp.tileSize;

        gp.monster[5]= new Goblin(gp);
        gp.monster[5].worldx=117*gp.tileSize;
        gp.monster[5].worldy=125*gp.tileSize;

        gp.monster[6]= new Goblin(gp);
        gp.monster[6].worldx=118*gp.tileSize;
        gp.monster[6].worldy=125*gp.tileSize;

        gp.monster[7]= new OakWoodEntity(gp);
        gp.monster[7].worldx=116*gp.tileSize;
        gp.monster[7].worldy=130*gp.tileSize;

        gp.monster[8]= new StoneEntity(gp);
        gp.monster[8].worldx=110*gp.tileSize;
        gp.monster[8].worldy=130*gp.tileSize;

        gp.monster[9]= new IronEntity(gp);
        gp.monster[9].worldx=112*gp.tileSize;
        gp.monster[9].worldy=130*gp.tileSize;

        gp.monster[10]= new OnyxEntity(gp);
        gp.monster[10].worldx=114*gp.tileSize;
        gp.monster[10].worldy=130*gp.tileSize;
        gp.monster[11]= new Core(gp);
        gp.monster[11].worldx=123*gp.tileSize;
        gp.monster[11].worldy=123*gp.tileSize;

        Random rd = new Random();
        for (int i = 12; i < 45 ; i++) {
           int x =   125;

           int y =   125;

           while (((x>=122 && x<=128) && ( y<=145 && y>= 105)) || ((y>=131 && y<=122) && ( x<=145 && x>= 105))  ){
                x =   rd.nextInt(105,145);

                y =   rd.nextInt(105,145);
               for (int j = 0; j < gp.monster.length; j++) {
                   if(gp.monster[i] !=null && gp.monster[i].worldx == x * gp.tileSize && (gp.monster[i].worldy ==y* gp.tileSize || gp.monster[i].worldy == (y+1) * gp.tileSize )){
                       x =   rd.nextInt(105,145);

                       y =   rd.nextInt(105,145);
                   }
               }

           }





           gp.monster[i] = new OakWoodEntity(gp);
           gp.monster[i].worldx=x*gp.tileSize;
           gp.monster[i].worldy=y*gp.tileSize;

        }

        for (int i = 45; i < 75 ; i++) {
            int x =   125;

            int y =   125;

            while (((x>=122 && x<=128) && ( y<=145 && y>= 105)) || ((y>=131 && y<=122) && ( x<=145 && x>= 105))  ){
                x =   rd.nextInt(105,145);

                y =   rd.nextInt(105,145);
                for (int j = 0; j < gp.monster.length; j++) {
                    if(gp.monster[i] !=null && gp.monster[i].worldx == x * gp.tileSize && (gp.monster[i].worldy ==y* gp.tileSize || gp.monster[i].worldy == (y+1) * gp.tileSize )){
                        x =   rd.nextInt(105,145);

                        y =   rd.nextInt(105,145);
                    }
                }

            }





            gp.monster[i] = new StoneEntity(gp);
            gp.monster[i].worldx=x*gp.tileSize;
            gp.monster[i].worldy=y*gp.tileSize;

        }

    }

    public  void  setDefense(){


    }
}
