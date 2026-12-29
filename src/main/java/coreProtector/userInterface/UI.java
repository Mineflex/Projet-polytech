package coreProtector.userInterface;
import coreProtector.entity.Player;
import coreProtector.entity.defenses.Canon;
import coreProtector.entity.defenses.FlameThrower;
import coreProtector.entity.defenses.WoodWall;
import coreProtector.entity.defenses.PricklyGround_wood;
import coreProtector.gameGestion.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class UI {
    GamePanel gp;
    AssetSetter aSetter;
    DefenseManager dManager;
    Font arial_15;
    Font arial_20;
    Font arial_28_Bold;
    Font arial_40_Bold;
    Font arial_80_Bold;
    KeyHandler keyH;
    public String uiPanel = "basic";
    public boolean isPlacingDef=false;
    public boolean showControl;
    public boolean uiInventory;
    public boolean uiGameover;

    public Rectangle btnSeeHealthBar;
    public Rectangle btnSpeedUpgrade1;
    public Rectangle btnSpeedUpgrade2;
    public Rectangle btnSpeedUpgrade3;
    public Rectangle btnSpeedUpgrade4;
    public Rectangle btnEnduranceUpgrade1;
    public Rectangle btnEnduranceUpgrade2;
    public Rectangle btnEnduranceUpgrade3;
    public Rectangle btnEnduranceUpgrade4;
    public Rectangle btnStrengthUpgrade1;
    public Rectangle btnStrengthUpgrade2;
    public Rectangle btnStrengthUpgrade3;
    public Rectangle btnStrengthUpgrade4;
    public Rectangle btnExpUpgrade1;
    public Rectangle btnExpUpgrade2;
    public Rectangle btnExpUpgrade3;
    public Rectangle btnExpUpgrade4;
    public Rectangle btnRFortune;


    public Rectangle btnGoldFortune;


    public Rectangle btnRetry;


    BufferedImage goldCoin=null;
    BufferedImage oak=null;
    BufferedImage birch=null;
    BufferedImage darkOak=null;
    BufferedImage cherryWood=null;
    BufferedImage woodBrazier=null;
    BufferedImage chargedWood=null;
    BufferedImage rock=null;
    BufferedImage iron=null;
    BufferedImage titane=null;
    BufferedImage ruby=null;
    BufferedImage onyx=null;
    BufferedImage chargedRock=null;
    BufferedImage volcanicRock=null;
    BufferedImage sand=null;
    BufferedImage runeBrazier=null;
    BufferedImage chargedRune=null;
    BufferedImage physicalRune=null;

    BufferedImage logo=null;

    BufferedImage canon=null;
    BufferedImage flameThrower=null;
    BufferedImage wall=null;
    //BufferedImage catapult=null;
    BufferedImage slingshot = null;
    BufferedImage pricklyGround = null;
    BufferedImage spearThrower = null;
    //BufferedImage DEF8 = null;
    //il faudra changer les noms des défenses par celles qu on gardera



    public Rectangle btnCanon;
    public Rectangle btnFlameThrower;
    public Rectangle btnWall;
    //public Rectangle btnCatapult;
    public Rectangle btnSlingshot;
    public Rectangle btnPricklyGround;
    public Rectangle btnSpearThrower;
    //public Rectangle btnDEF8;





    private boolean mousePressed = false;
    public int alpha;

    public int controlMenuX=0;
    public String defType="";

    public UI(GamePanel gp){

        this.gp=gp;
        this.aSetter = new AssetSetter(gp);
        this.dManager=new DefenseManager(gp);
        arial_15=new Font("Arial",Font.PLAIN,15);
        arial_20=new Font("Arial",Font.PLAIN,20);
        arial_28_Bold = new Font("Arial", Font.BOLD,28);
        arial_40_Bold = new Font("Arial", Font.BOLD, 40 );
        arial_80_Bold = new Font("Arial", Font.BOLD, 80);

        try {
            //ressources
            goldCoin = ImageIO.read(getClass().getResourceAsStream("/UI/gold_coinUI.png"));
            oak = ImageIO.read(getClass().getResourceAsStream("/UI/oak_woodUI.png"));
            darkOak = ImageIO.read(getClass().getResourceAsStream("/UI/darkoak_wood_ui.png"));
            cherryWood = ImageIO.read(getClass().getResourceAsStream("/UI/cherry_wood_ui.png"));
            woodBrazier = ImageIO.read(getClass().getResourceAsStream("/UI/blazing_wood_ui.png"));
            rock = ImageIO.read(getClass().getResourceAsStream("/UI/stone_ui.png"));
            iron = ImageIO.read(getClass().getResourceAsStream("/UI/iron_ui.png"));
            onyx = ImageIO.read(getClass().getResourceAsStream("/UI/onyx_ui.png"));
            ruby = ImageIO.read(getClass().getResourceAsStream("/UI/ruby_ui.png"));


            //défenses
            canon = ImageIO.read(getClass().getResourceAsStream("/defense/canon/lvl1_canon_sprite05.png"));
            flameThrower = ImageIO.read(getClass().getResourceAsStream("/defense/flamethrower/lvl1_flameT_sprite_06.png"));
            wall =ImageIO.read(getClass().getResourceAsStream("/defense/wall/wood_wall_0.png"));
            //catapult (si on a le temps)
            //slingshot =
            pricklyGround = ImageIO.read(getClass().getResourceAsStream("/defense/pricklyground/pikpik_lvl1.png"));
            spearThrower =ImageIO.read(getClass().getResourceAsStream("/defense/upgrade.png"));

            //DEF8 (si on a le temps)
            // il faudra compléter cette partie du code quand les images du reste des défenses et ressources seront faites

            logo = ImageIO.read(getClass().getResourceAsStream("/UI/logo.png"));


        } catch (Exception e) {
            e.printStackTrace();
        }
        btnSeeHealthBar = new Rectangle(gp.screenWidth/2 - 100, gp.screenHeight - 80, 200, 50); // x, y, largeur, hauteur
        btnSpeedUpgrade1 = new Rectangle(300, 60, 200, 50); // x, y, largeur, hauteur
        btnSpeedUpgrade2 = new Rectangle(300, 120, 200, 50);
        btnSpeedUpgrade3 = new Rectangle(300, 180, 200, 50);
        btnSpeedUpgrade4 = new Rectangle(300, 240, 200, 50);
        btnEnduranceUpgrade1 = new Rectangle(550, 60, 200, 50); // x, y, largeur, hauteur
        btnEnduranceUpgrade2 = new Rectangle(550, 120, 200, 50);
        btnEnduranceUpgrade3 = new Rectangle(550, 180, 200, 50);
        btnEnduranceUpgrade4 = new Rectangle(550, 240, 200, 50);
        btnStrengthUpgrade1 = new Rectangle(800 , 60 ,200,50);
        btnStrengthUpgrade2 = new Rectangle(800 , 120 ,200,50);
        btnStrengthUpgrade3 = new Rectangle(800 , 180 ,200,50);
        btnStrengthUpgrade4 = new Rectangle(800 , 240 ,200,50);
        btnExpUpgrade1 = new Rectangle(50 , 60 ,200,50);
        btnExpUpgrade2 = new Rectangle(50 , 120 ,200,50);
        btnExpUpgrade3 = new Rectangle(50 , 180 ,200,50);
        btnExpUpgrade4 = new Rectangle(50 , 240 ,200,50);



        btnRFortune = new Rectangle(1050,60,200,50);
        btnGoldFortune = new Rectangle(1300, 60, 200, 50);

        btnRetry =new Rectangle(gp.screenWidth/2 - 100 ,465, 200, 50);

        btnCanon = new Rectangle(30, 440, canon.getWidth()*3, canon.getHeight()*3); // x, y, largeur, hauteur
        btnFlameThrower = new Rectangle(140, 440, canon.getWidth()*3, canon.getHeight()*3);
        btnWall = new Rectangle(250, 440, canon.getWidth()*3, canon.getHeight()*3);
        //btnCatapult = new Rectangle(360, 440, canon.getWidth()*3, canon.getHeight()*3);
        btnSlingshot = new Rectangle(30, 605, canon.getWidth()*3, canon.getHeight()*3);
        btnPricklyGround = new Rectangle(140, 605, canon.getWidth()*3, canon.getHeight()*3);
        btnSpearThrower = new Rectangle(250, 605, canon.getWidth()*3, canon.getHeight()*3);
        //btnDEF8 = new Rectangle(360, 605, canon.getWidth()*3, canon.getHeight()*3);

        // il faudra changer les wight et height quand les sprites seront fait pour chaque défenses
        //pour la catapulte et la 8e def on les fera si on a le temps



    }
    public void BasicUI(Graphics2D g2){
        this.keyH=keyH;





        int totalMinutes = (gp.dayCycle.hour * 60) + gp.dayCycle.min;
        int alpha = 0;

        if (totalMinutes >= 18*60 || totalMinutes <= 6*60) {

            if (totalMinutes >= 21*60+30 && totalMinutes < 22*60) {
               alpha = (totalMinutes - (21*60+30)) * 180 / 30;
            }
            else if (totalMinutes >= 22*60 || totalMinutes < 5*60) {
                alpha = 190;
            }
            else if (totalMinutes >= 5*60 && totalMinutes < 6*60) {
                alpha = 190 - ((totalMinutes-5*60) * 190 / 60);
            }

        }


            g2.setColor(new Color(10, 10, 35, alpha));
            g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);



        g2.setColor(Color.white);
        g2.drawRect(1295, 20, 215, 25);
        g2.setColor(Color.gray);
        g2.fillRect(1295, 20, 215, 25);

        if (gp.dayCycle.hour>=22 || gp.dayCycle.hour<5){
            g2.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
            g2.setColor(Color.white);

            g2.drawString(gp.dayCycle.realHour + ":" + gp.dayCycle.realMin + "-\uD83C\uDF19- DAY : " + gp.dayCycle.realDay, 1300, 40); // Heure et date

        }else {
            g2.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
            g2.setColor(Color.white);

            g2.drawString(gp.dayCycle.realHour + ":" + gp.dayCycle.realMin + "-\u2600- DAY : " + gp.dayCycle.realDay, 1300, 40); // Heure et date

        }

        g2.setColor(Color.white);
        g2.drawRect(1295, 46, 215, 25);
        g2.setColor(Color.gray);
        g2.fillRect(1295, 46, 215, 25);

        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString(" X: "+(gp.player.worldx /gp.tileSize -gp.maxWorldCol/2) + " ; Y: " +(-gp.player.worldy /gp.tileSize +gp.maxWorldRow/2), 1300,66);

        if (gp.player.canViewHealthBar){
            g2.setColor(Color.black);
            g2.drawRoundRect( 80, 35 , 500,50,20,20);
            g2.setColor(Color.red);
            g2.fillRoundRect(80 ,36,499*gp.defense[0].life/gp.defense[0].maxLife,49,20,20);
        }
        g2.setColor(Color.black);
        g2.drawRoundRect(100, 85, 300, 20, 10, 10);
        g2.setColor(new Color(0, 100, 0));
        g2.fillRoundRect(100, 86, (int) (300*gp.playerXP.playerExPo/gp.playerXP.nextLevel), 19, 10, 10);

        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("LVL: "+ gp.playerXP.playerLevel, 120, 102 );

        g2.setColor(Color.black);
        g2.drawOval(20, 20, 100, 100);
        g2.setColor(Color.blue);
        g2.fillOval(20, 20, 100, 100 );

        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("Core", 50, 75);



        if (gp.player.maxEndurance >gp.player.endurance){

            if (gp.player.endurance > gp.player.maxEndurance* 3/4){
                g2.setColor(Color.black);
                g2.drawRoundRect( gp.screenWidth/2 -24,gp.screenHeight/2 -48, 50,5,2,2);
                g2.setColor(new Color(102, 255, 0, 219));
                g2.fillRoundRect(gp.screenWidth/2 -24,gp.screenHeight/2 -48, (gp.player.endurance *50)/gp.player.maxEndurance,5,2,2);

            } else if (gp.player.endurance > gp.player.maxEndurance/2) {
                g2.setColor(Color.black);
                g2.drawRoundRect( gp.screenWidth/2 -24,gp.screenHeight/2 -48, 50,5,2,2);
                g2.setColor(new Color(255, 115, 0, 219));
                g2.fillRoundRect(gp.screenWidth/2 -24,gp.screenHeight/2 -48, (gp.player.endurance *50)/gp.player.maxEndurance,5,2,2);


            }else  {
                g2.setColor(Color.black);
                g2.drawRoundRect( gp.screenWidth/2 -24,gp.screenHeight/2 -48, 50,5,2,2);
                g2.setColor(new Color(133, 0, 0, 219));
                g2.fillRoundRect(gp.screenWidth/2 -24,gp.screenHeight/2 -48, (gp.player.endurance *50)/gp.player.maxEndurance,5,2,2);

                }
        }
    }

    public void CompetenceUI(Graphics2D g2){
        g2.setColor(Color.black);
        g2.drawRoundRect(5,5,gp.screenWidth-20,gp.screenHeight-10,10,20);
        g2.setColor(new Color(138, 92, 7, 255));
        g2.fillRoundRect(6, 6, gp.screenWidth-21, gp.screenHeight-11, 20, 20);

        g2.setColor(Color.white);
        g2.setFont(arial_40_Bold);
        g2.drawString("Compétence", gp.screenWidth/2 - 120, 50);



        g2.setColor(Color.white);
        g2.drawRect(1295, 27, 200, 31);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("Point disponible : " + gp.playerXP.cPAvailable,  1300, 50);

        g2.setColor(Color.WHITE);
        g2.draw(btnSeeHealthBar);

        g2.setColor(Color.WHITE);
        g2.draw(btnStrengthUpgrade1);
        g2.draw(btnStrengthUpgrade2);
        g2.draw(btnStrengthUpgrade3);
        g2.draw(btnStrengthUpgrade4);

        g2.draw(btnExpUpgrade1);
        g2.draw(btnExpUpgrade2);
        g2.draw(btnExpUpgrade3);
        g2.draw(btnExpUpgrade4);

        g2.setColor(Color.WHITE);
        g2.draw(btnRFortune);

        /* Voie du l'exploration
         - gold fortune
         - vitesse 1-4
         - endurence 1-4
         */

        g2.setColor(Color.WHITE);
        g2.draw(btnSpeedUpgrade1);
        g2.draw(btnSpeedUpgrade2);
        g2.draw(btnSpeedUpgrade3);
        g2.draw(btnSpeedUpgrade4);

        g2.setColor(Color.WHITE);
        g2.draw(btnEnduranceUpgrade1);
        g2.draw(btnEnduranceUpgrade2);
        g2.draw(btnEnduranceUpgrade3);
        g2.draw(btnEnduranceUpgrade4);

        g2.setColor(Color.WHITE);
        g2.draw(btnGoldFortune);

        g2.drawArc(gp.screenWidth/2, gp.screenHeight/2, 300,300,0,120);


        //Case vie du core
        if (gp.player.canViewHealthBar){


            g2.setColor(new Color(97, 64, 4, 247));

            g2.fillRect(btnSeeHealthBar.x, btnSeeHealthBar.y, btnSeeHealthBar.width, btnSeeHealthBar.height);
            g2.setFont(arial_20);
            g2.setColor(Color.white);
            g2.drawString("débloqué !", btnSeeHealthBar.x + 40, btnSeeHealthBar.y + 32);


        }else {
            g2.setFont(arial_20);
            g2.drawString("Voir la vie du Core", btnSeeHealthBar.x + 20, btnSeeHealthBar.y + 32);
        }

        // cases Vitesse
        if (gp.player.speedMultiplier == 1){
                g2.setFont(arial_20);

                g2.drawString("Vitesse 1", btnSpeedUpgrade1.x + 20, btnSpeedUpgrade1.y + 32);
                g2.drawString("Vitesse 2", btnSpeedUpgrade2.x + 20, btnSpeedUpgrade2.y + 32);
                g2.drawString("Vitesse 3", btnSpeedUpgrade3.x + 20, btnSpeedUpgrade3.y + 32);
                g2.drawString("Vitesse 4", btnSpeedUpgrade4.x + 20, btnSpeedUpgrade4.y + 32);

        }else if (gp.player.speedMultiplier > 1 && gp.player.speedMultiplier < 1.15){
            g2.setFont(arial_20);
            g2.drawString("Vitesse 2", btnSpeedUpgrade2.x + 20, btnSpeedUpgrade2.y + 32);
            g2.drawString("Vitesse 3", btnSpeedUpgrade3.x + 20, btnSpeedUpgrade3.y + 32);
            g2.drawString("Vitesse 4", btnSpeedUpgrade4.x + 20, btnSpeedUpgrade4.y + 32);

            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnSpeedUpgrade1.x, btnSpeedUpgrade1.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnSpeedUpgrade1.x + 40, btnSpeedUpgrade1.y + 32);
        }else if (gp.player.speedMultiplier > 1.09 && gp.player.speedMultiplier < 1.23){
            g2.setFont(arial_20);
            g2.drawString("Vitesse 3", btnSpeedUpgrade3.x + 20, btnSpeedUpgrade3.y + 32);
            g2.drawString("Vitesse 4", btnSpeedUpgrade4.x + 20, btnSpeedUpgrade4.y + 32);

            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnSpeedUpgrade1.x, btnSpeedUpgrade1.y, 200, 50);
            g2.fillRect(btnSpeedUpgrade2.x, btnSpeedUpgrade2.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnSpeedUpgrade1.x + 40, btnSpeedUpgrade1.y + 32);
            g2.drawString("Max !", btnSpeedUpgrade2.x + 40, btnSpeedUpgrade2.y + 32);

        }else if (gp.player.speedMultiplier > 1.17 && gp.player.speedMultiplier < 1.31){
            g2.setFont(arial_20);
            g2.drawString("Vitesse 4", btnSpeedUpgrade4.x + 20, btnSpeedUpgrade4.y + 32);

            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnSpeedUpgrade1.x, btnSpeedUpgrade1.y, 200, 50);
            g2.fillRect(btnSpeedUpgrade2.x, btnSpeedUpgrade2.y, 200, 50);
            g2.fillRect(btnSpeedUpgrade3.x, btnSpeedUpgrade3.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnSpeedUpgrade1.x + 40, btnSpeedUpgrade1.y + 32);
            g2.drawString("Max !", btnSpeedUpgrade2.x + 40, btnSpeedUpgrade2.y + 32);
            g2.drawString("Max !", btnSpeedUpgrade3.x + 40, btnSpeedUpgrade3.y + 32);


        } else {
            g2.setFont(arial_20);
            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnSpeedUpgrade1.x, btnSpeedUpgrade1.y, 200, 50);
            g2.fillRect(btnSpeedUpgrade2.x, btnSpeedUpgrade2.y, 200, 50);
            g2.fillRect(btnSpeedUpgrade3.x, btnSpeedUpgrade3.y, 200, 50);
            g2.fillRect(btnSpeedUpgrade4.x, btnSpeedUpgrade4.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnSpeedUpgrade1.x + 40, btnSpeedUpgrade1.y + 32);
            g2.drawString("Max !", btnSpeedUpgrade2.x + 40, btnSpeedUpgrade2.y + 32);
            g2.drawString("Max !", btnSpeedUpgrade3.x + 40, btnSpeedUpgrade3.y + 32);
            g2.drawString("Max !", btnSpeedUpgrade4.x + 40, btnSpeedUpgrade4.y + 32);
        }


        // Cases endurance
        if (gp.player.maxEndurance == 4){
            g2.setFont(arial_20);

            g2.drawString("Endurance 1", btnEnduranceUpgrade1.x + 20, btnEnduranceUpgrade1.y + 32);
            g2.drawString("Endurance 2", btnEnduranceUpgrade2.x + 20, btnEnduranceUpgrade2.y + 32);
            g2.drawString("Endurance 3", btnEnduranceUpgrade3.x + 20, btnEnduranceUpgrade3.y + 32);
            g2.drawString("Endurance 4", btnEnduranceUpgrade4.x + 20, btnEnduranceUpgrade4.y + 32);

        }else if (gp.player.maxEndurance == 5){
            g2.setFont(arial_20);
            g2.drawString("Endurance 2", btnEnduranceUpgrade2.x + 20, btnEnduranceUpgrade2.y + 32);
            g2.drawString("Endurance 3", btnEnduranceUpgrade3.x + 20, btnEnduranceUpgrade3.y + 32);
            g2.drawString("Endurance 4", btnEnduranceUpgrade4.x + 20, btnEnduranceUpgrade4.y + 32);

            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnEnduranceUpgrade1.x, btnEnduranceUpgrade1.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnEnduranceUpgrade1.x + 40, btnEnduranceUpgrade1.y + 32);
        }else if (gp.player.maxEndurance == 6){
            g2.setFont(arial_20);
            g2.drawString("Endurance 3", btnEnduranceUpgrade3.x + 20, btnEnduranceUpgrade3.y + 32);
            g2.drawString("Endurance 4", btnEnduranceUpgrade4.x + 20, btnEnduranceUpgrade4.y + 32);

            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnEnduranceUpgrade1.x, btnEnduranceUpgrade1.y, 200, 50);
            g2.fillRect(btnEnduranceUpgrade2.x, btnEnduranceUpgrade2.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnEnduranceUpgrade1.x + 40, btnEnduranceUpgrade1.y + 32);
            g2.drawString("Max !", btnEnduranceUpgrade2.x + 40, btnEnduranceUpgrade2.y + 32);

        }else if (gp.player.maxEndurance == 7){
            g2.setFont(arial_20);
            g2.drawString("Endurance 4", btnEnduranceUpgrade4.x + 20, btnEnduranceUpgrade4.y + 32);

            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnEnduranceUpgrade1.x, btnEnduranceUpgrade1.y, 200, 50);
            g2.fillRect(btnEnduranceUpgrade2.x, btnEnduranceUpgrade2.y, 200, 50);
            g2.fillRect(btnEnduranceUpgrade3.x, btnEnduranceUpgrade3.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnEnduranceUpgrade1.x + 40, btnEnduranceUpgrade1.y + 32);
            g2.drawString("Max !", btnEnduranceUpgrade2.x + 40, btnEnduranceUpgrade2.y + 32);
            g2.drawString("Max !", btnEnduranceUpgrade3.x + 40, btnEnduranceUpgrade3.y + 32);


        } else {
            g2.setFont(arial_20);
            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnEnduranceUpgrade1.x, btnEnduranceUpgrade1.y, 200, 50);
            g2.fillRect(btnEnduranceUpgrade2.x, btnEnduranceUpgrade2.y, 200, 50);
            g2.fillRect(btnEnduranceUpgrade3.x, btnEnduranceUpgrade3.y, 200, 50);
            g2.fillRect(btnEnduranceUpgrade4.x, btnEnduranceUpgrade4.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnEnduranceUpgrade1.x + 40, btnEnduranceUpgrade1.y + 32);
            g2.drawString("Max !", btnEnduranceUpgrade2.x + 40, btnEnduranceUpgrade2.y + 32);
            g2.drawString("Max !", btnEnduranceUpgrade3.x + 40, btnEnduranceUpgrade3.y + 32);
            g2.drawString("Max !", btnEnduranceUpgrade4.x + 40, btnEnduranceUpgrade4.y + 32);
        }


        // Cases Force
        if (gp.player.strengthMultiplier == 1){
            g2.setFont(arial_20);

            g2.drawString("Force 1", btnStrengthUpgrade1.x + 20, btnStrengthUpgrade1.y + 32);
            g2.drawString("Force 2", btnStrengthUpgrade2.x + 20, btnStrengthUpgrade2.y + 32);
            g2.drawString("Force 3", btnStrengthUpgrade3.x + 20, btnStrengthUpgrade3.y + 32);
            g2.drawString("Force 4", btnStrengthUpgrade4.x + 20, btnStrengthUpgrade4.y + 32);

        }else if (gp.player.strengthMultiplier == 2){
            g2.setFont(arial_20);
            g2.drawString("Force 2", btnStrengthUpgrade2.x + 20, btnStrengthUpgrade2.y + 32);
            g2.drawString("Force 3", btnStrengthUpgrade3.x + 20, btnStrengthUpgrade3.y + 32);
            g2.drawString("Force 4", btnStrengthUpgrade4.x + 20, btnStrengthUpgrade4.y + 32);

            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnStrengthUpgrade1.x, btnStrengthUpgrade1.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnStrengthUpgrade1.x + 40, btnStrengthUpgrade1.y + 32);
        }else if (gp.player.strengthMultiplier == 3){
            g2.setFont(arial_20);
            g2.drawString("Force 3", btnStrengthUpgrade3.x + 20, btnStrengthUpgrade3.y + 32);
            g2.drawString("Force 4", btnStrengthUpgrade4.x + 20, btnEnduranceUpgrade4.y + 32);

            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnStrengthUpgrade1.x, btnStrengthUpgrade1.y, 200, 50);
            g2.fillRect(btnStrengthUpgrade2.x, btnStrengthUpgrade2.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnStrengthUpgrade1.x + 40, btnStrengthUpgrade1.y + 32);
            g2.drawString("Max !", btnStrengthUpgrade2.x + 40, btnStrengthUpgrade2.y + 32);

        }else if (gp.player.strengthMultiplier == 4){
            g2.setFont(arial_20);
            g2.drawString("Force 4", btnStrengthUpgrade4.x + 20, btnStrengthUpgrade4.y + 32);

            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnStrengthUpgrade1.x, btnStrengthUpgrade1.y, 200, 50);
            g2.fillRect(btnStrengthUpgrade2.x, btnStrengthUpgrade2.y, 200, 50);
            g2.fillRect(btnStrengthUpgrade3.x, btnStrengthUpgrade3.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnStrengthUpgrade1.x + 40, btnStrengthUpgrade1.y + 32);
            g2.drawString("Max !", btnStrengthUpgrade2.x + 40, btnStrengthUpgrade2.y + 32);
            g2.drawString("Max !", btnStrengthUpgrade3.x + 40, btnStrengthUpgrade3.y + 32);


        } else {
            g2.setFont(arial_20);
            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnStrengthUpgrade1.x, btnStrengthUpgrade1.y, 200, 50);
            g2.fillRect(btnStrengthUpgrade2.x, btnStrengthUpgrade2.y, 200, 50);
            g2.fillRect(btnStrengthUpgrade3.x, btnStrengthUpgrade3.y, 200, 50);
            g2.fillRect(btnStrengthUpgrade4.x, btnStrengthUpgrade4.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnStrengthUpgrade1.x + 40, btnStrengthUpgrade1.y + 32);
            g2.drawString("Max !", btnStrengthUpgrade2.x + 40, btnStrengthUpgrade2.y + 32);
            g2.drawString("Max !", btnStrengthUpgrade3.x + 40, btnStrengthUpgrade3.y + 32);
            g2.drawString("Max !", btnStrengthUpgrade4.x + 40, btnStrengthUpgrade4.y + 32);
        }

        //Case EXP
        if (gp.player.expMultiplier == 1){
            g2.setFont(arial_20);

            g2.drawString("EXP 1", btnExpUpgrade1.x + 20, btnExpUpgrade1.y + 32);
            g2.drawString("EXP 2", btnExpUpgrade2.x + 20, btnExpUpgrade2.y + 32);
            g2.drawString("EXP 3", btnExpUpgrade3.x + 20, btnExpUpgrade3.y + 32);
            g2.drawString("EXP 4", btnExpUpgrade4.x + 20, btnExpUpgrade4.y + 32);

        }else if (gp.player.expMultiplier > 1 && gp.player.expMultiplier < 1.99){
            g2.setFont(arial_20);
            g2.drawString("EXP 2", btnExpUpgrade2.x + 20, btnExpUpgrade2.y + 32);
            g2.drawString("EXP 3", btnExpUpgrade3.x + 20, btnExpUpgrade3.y + 32);
            g2.drawString("EXP 4", btnExpUpgrade4.x + 20, btnExpUpgrade4.y + 32);

            g2.setFont(arial_20);
            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnExpUpgrade1.x, btnExpUpgrade1.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnExpUpgrade1.x + 40, btnExpUpgrade1.y + 32);
        }else if (gp.player.expMultiplier > 1.51 && gp.player.expMultiplier < 2.49){
            g2.setFont(arial_20);
            g2.drawString("EXP 3", btnExpUpgrade3.x + 20, btnExpUpgrade3.y + 32);
            g2.drawString("EXP 4", btnExpUpgrade4.x + 20, btnExpUpgrade4.y + 32);

            g2.setFont(arial_20);
            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnExpUpgrade1.x, btnExpUpgrade1.y, 200, 50);
            g2.fillRect(btnExpUpgrade2.x, btnExpUpgrade2.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnExpUpgrade1.x + 40, btnExpUpgrade1.y + 32);
            g2.drawString("Max !", btnExpUpgrade2.x + 40, btnExpUpgrade2.y + 32);

        }else if (gp.player.expMultiplier > 2.01 && gp.player.expMultiplier < 2.99){
            g2.setFont(arial_20);
            g2.drawString("EXP 4", btnExpUpgrade4.x + 20, btnExpUpgrade4.y + 32);

            g2.setFont(arial_20);
            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnExpUpgrade1.x, btnExpUpgrade1.y, 200, 50);
            g2.fillRect(btnExpUpgrade2.x, btnExpUpgrade2.y, 200, 50);
            g2.fillRect(btnExpUpgrade3.x, btnExpUpgrade3.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnExpUpgrade1.x + 40, btnExpUpgrade1.y + 32);
            g2.drawString("Max !", btnExpUpgrade2.x + 40, btnExpUpgrade2.y + 32);
            g2.drawString("Max !", btnExpUpgrade3.x + 40, btnExpUpgrade3.y + 32);


        } else {
            g2.setFont(arial_20);
            g2.setColor(new Color(97, 64, 4, 247));
            g2.fillRect(btnExpUpgrade1.x, btnExpUpgrade1.y, 200, 50);
            g2.fillRect(btnExpUpgrade2.x, btnExpUpgrade2.y, 200, 50);
            g2.fillRect(btnExpUpgrade3.x, btnExpUpgrade3.y, 200, 50);
            g2.fillRect(btnExpUpgrade4.x, btnExpUpgrade4.y, 200, 50);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnExpUpgrade1.x + 40, btnExpUpgrade1.y + 32);
            g2.drawString("Max !", btnExpUpgrade2.x + 40, btnExpUpgrade2.y + 32);
            g2.drawString("Max !", btnExpUpgrade3.x + 40, btnExpUpgrade3.y + 32);
            g2.drawString("Max !", btnExpUpgrade4.x + 40, btnExpUpgrade4.y + 32);
        }


        //Case Ressource fortune
        if (gp.player.ressourcesFortune<2){
            g2.setFont(arial_20);
            g2.drawString("Ressource ++", btnRFortune.x + 20, btnRFortune.y + 32);
        }else {

            g2.setColor(new Color(97, 64, 4, 247));

            g2.fillRect(btnRFortune.x, btnRFortune.y, 200, 50);
            g2.setFont(arial_20);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnRFortune.x + 40, btnRFortune.y + 32);
        }

        //Case Gold Fortune
        if (gp.player.goldFortune<2){
            g2.setFont(arial_20);
            g2.drawString("Gold ++", btnGoldFortune.x + 20, btnGoldFortune.y + 32);
        }else {

            g2.setColor(new Color(97, 64, 4, 247));

            g2.fillRect(btnGoldFortune.x, btnGoldFortune.y, 200, 50);
            g2.setFont(arial_20);
            g2.setColor(Color.white);
            g2.drawString("Max !", btnGoldFortune.x + 40, btnGoldFortune.y + 32);
        }



    }

    public void ControllUI(Graphics2D g2){
        g2.setColor(new Color(97, 64, 4, 169));

        g2.fillRect(controlMenuX+ gp.screenWidth-400, 150, 380, gp.screenHeight-170);
        g2.setColor(Color.white);
        g2.setFont(arial_40_Bold);
        g2.drawString("Touches", controlMenuX+ gp.screenWidth-290,  200);
        g2.setFont(arial_28_Bold);
        g2.drawString("Z/Q/S/D : Bouger",  controlMenuX+ gp.screenWidth-370,  260);
        g2.drawString("Maj : Sprinter", controlMenuX+ gp.screenWidth-370,  310);
        g2.drawString("Espace : Taper",  controlMenuX+ gp.screenWidth-370,  360);
        g2.drawString("C : Compétences",  controlMenuX+ gp.screenWidth-370,  410);
        g2.drawString("Tab : Menu des touches",  controlMenuX+ gp.screenWidth-370,  460);
        g2.drawString("E : Inventaire",  controlMenuX+ gp.screenWidth-370,  510);



    }


    public void StatsUI(Graphics2D g2){
        g2.setColor(new Color(97, 64, 4, 168));

        g2.fillRect(15, 150, 380, gp.screenHeight-170);
        g2.setColor(Color.white);
        g2.setFont(arial_40_Bold);
        g2.drawString("Statistique", 100,  200);
        g2.setFont(arial_28_Bold);
        g2.drawString("Endurance : "+gp.player.maxEndurance, 40,  260);
        g2.drawString("Vitesse : "+gp.player.speedMultiplier,  40,  310);
        g2.drawString("Force : "+gp.player.strengthMultiplier,  40,  360);
        g2.drawString("Gold Fortune : × "+ gp.player.goldFortune, 40,  410);
        g2.drawString("Ressources Fortune : × "+gp.player.ressourcesFortune,  40,  460);
        g2.drawString("Multiplicateur d'EXP : "+gp.player.expMultiplier,  40,  510);
        g2.drawString("Vie du Core : "+gp.player.health,  40,  560);

    }


    public void InventaireUI(Graphics2D g2){


        //ressources
        g2.setColor(new Color(97, 64, 4, 169));
        g2.fillRoundRect(6, 6, gp.screenWidth/3 - 40, gp.screenHeight/2 - 9, 50, 50);
        g2.setFont(arial_28_Bold);
        g2.setColor(Color.white);
        g2.drawString("Ressources", 150 , 40);


        //gold
        g2.drawImage(goldCoin, 380, 15, goldCoin.getWidth() ,goldCoin.getHeight(),null);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("×" + gp.player.goldCoin, goldCoin.getWidth() + 377, goldCoin.getHeight() + 7);

        //bois (il faudra finir cette partie une fois les sprites finis)
        g2.setColor(Color.white);
        g2.drawRoundRect(16,195, gp.screenWidth/3 - 60, 115, 50, 50);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRoundRect(16,195, gp.screenWidth/3 - 60, 115, 50, 50);

        g2.drawImage(oak, 45, 195, oak.getWidth() *2 ,oak.getHeight() *2,null);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("×" + gp.player.oak, 105, 240);

        g2.drawImage(darkOak, 45, 250, darkOak.getWidth() *2 ,darkOak.getHeight() *2,null);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("×" + gp.player.darkOak, 105, 295);

        g2.drawImage(cherryWood, 190, 195, cherryWood.getWidth() *2 ,cherryWood.getHeight() *2,null);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("×" + gp.player.cherryWood, 250, 240);

        g2.drawImage(woodBrazier, 330, 195, woodBrazier.getWidth() *2 ,woodBrazier.getHeight() *2,null);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("×" + gp.player.woodBrazier, 390, 240);


        //minerais (il faudra finir cette partie une fois les sprites finis)
        g2.setColor(Color.white);
        g2.drawRoundRect(16,50, gp.screenWidth/3 - 60, 140, 50, 50);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRoundRect(16,50, gp.screenWidth/3 - 60, 140, 50, 50);

        g2.drawImage(rock, 40, 50, rock.getWidth() *2 ,rock.getHeight() *2,null);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("×" + gp.player.rock, 100, 95);

        g2.drawImage(iron, 40, 115, iron.getWidth() *2 ,iron.getHeight() *2,null);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("×" + gp.player.iron, 100, 160);

        g2.drawImage(onyx, 155, 50, onyx.getWidth() *2 ,onyx.getHeight() *2,null);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("×" + gp.player.onyx, 215, 95);

        g2.drawImage(ruby, 155, 115, ruby.getWidth() *2 ,ruby.getHeight() *2,null);
        g2.setFont(arial_20);
        g2.setColor(Color.white);
        g2.drawString("×" + gp.player.rubis, 215, 160);

        //runes (il faudra finir cette partie une fois les sprites finis)
        g2.setColor(Color.white);
        g2.drawRoundRect(16,315, gp.screenWidth/3 - 60, 60, 50, 50);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRoundRect(16,315, gp.screenWidth/3 - 60, 60, 50, 50);






        //défences
        g2.setColor(new Color(97, 64, 4, 169));
        g2.fillRoundRect(6, gp.screenHeight/2 + 3, gp.screenWidth/3 - 40, gp.screenHeight/2 - 9, 50, 50);
        g2.setColor(Color.white);
        g2.setFont(arial_28_Bold);
        g2.drawString("Défenses", 180 , 420);


        //canon
        g2.setColor(Color.WHITE);
        g2.draw(btnCanon);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRect(btnCanon.x, btnCanon.y, btnCanon.width, btnCanon.height);
        g2.drawImage(canon, btnCanon.x + 3, btnCanon.y - 10, btnCanon.width , btnCanon.height, null);
        g2.drawImage(oak, btnCanon.x + 3, btnCanon.y + 100 , oak.getWidth() ,oak.getHeight(),null); //coût
        g2.setFont(arial_15);
        if (gp.player.oak < 10){
            g2.setColor(Color.red);
        }else{
            g2.setColor(Color.white);
        }
        g2.drawString("×10", btnCanon.x + 30, btnCanon.y + 125);

        //lance flamme
        g2.setColor(Color.WHITE);
        g2.draw(btnFlameThrower);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRect(btnFlameThrower.x, btnFlameThrower.y, btnFlameThrower.width, btnFlameThrower.height);
        g2.drawImage(flameThrower, btnFlameThrower.x, btnFlameThrower.y, btnFlameThrower.width , btnFlameThrower.height, null);
        g2.drawImage(woodBrazier, btnFlameThrower.x + 3, btnFlameThrower.y + 100 , woodBrazier.getWidth() ,woodBrazier.getHeight(),null); //coût
        g2.setFont(arial_15);
        if (gp.player.woodBrazier < 10){
            g2.setColor(Color.red);
        }else{
            g2.setColor(Color.white);
        }
        g2.drawString("×10", btnFlameThrower.x + 30, btnFlameThrower.y + 125);

        //mur
        g2.setColor(Color.WHITE);
        g2.draw(btnWall);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRect(btnWall.x, btnWall.y, btnWall.width, btnWall.height);
        g2.drawImage(wall, btnWall.x, btnWall.y, btnWall.width , btnWall.height, null);

        //catapulte (on la fera si on a le temps)
        /*g2.setColor(Color.WHITE);
        g2.draw(btnCatapult);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRect(btnCatapult.x, btnCatapult.y, btnCatapult.width, btnCatapult.height);
        g2.drawImage(catapult, btnCatapult.x, btnCatapult.y, btnCatapult.width , btnCatapult.height, null);
         */

        //lance pierre
        g2.setColor(Color.WHITE);
        g2.draw(btnSlingshot);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRect(btnSlingshot.x, btnSlingshot.y, btnSlingshot.width, btnSlingshot.height);
        g2.drawImage(slingshot, btnSlingshot.x, btnSlingshot.y, btnSlingshot.width , btnSlingshot.height, null);

        //Sol piquant
        g2.setColor(Color.WHITE);
        g2.draw(btnPricklyGround);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRect(btnPricklyGround.x, btnPricklyGround.y, btnPricklyGround.width, btnPricklyGround.height);
        g2.drawImage(pricklyGround, btnPricklyGround.x, btnPricklyGround.y, btnPricklyGround.width , btnPricklyGround.height, null);

        //Baliste
        g2.setColor(Color.WHITE);
        g2.draw(btnSpearThrower);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRect(btnSpearThrower.x, btnSpearThrower.y, btnSpearThrower.width, btnSpearThrower.height);
        g2.drawImage(spearThrower, btnSpearThrower.x, btnSpearThrower.y, btnSpearThrower.width , btnSpearThrower.height, null);

        //DEF8
        /*g2.setColor(Color.WHITE);
        g2.draw(btnDEF8);
        g2.setColor(new Color(97, 64, 4, 247));
        g2.fillRect(btnDEF8.x, btnDEF8.y, btnDEF8.width, btnDEF8.height);
        g2.drawImage(DEF8, btnDEF8.x, btnDEF8.y, btnDEF8.width , btnDEF8.height, null);
         */




    }

    public void GameOverUI(Graphics2D g2){
        g2.setColor(new Color(0, 0, 0, 255));
        String gameOver = "Game Over";
        String Retry = "Retry";
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        g2.setColor(new Color(0, 15, 55, 255));
        g2.fillRect(0, 25, gp.screenWidth, btnCanon.height*3);
        g2.setColor(Color.white);
        g2.setFont(arial_80_Bold);
        int score = (int) Math.round((0.1*gp.playerXP.playerExPoSave * (gp.dayCycle.day * 100 + gp.dayCycle.hour)) );

        g2.drawString(gameOver, gp.screenWidth/2  - gameOver.length()*20 - 40 ,  200);
        g2.setFont(arial_28_Bold);
        String scoreS = "score : " + score;
        g2.drawString(scoreS, gp.screenWidth/2  -scoreS.length()*7 ,  300);

        g2.setColor(Color.WHITE);
        g2.draw(btnRetry);
        g2.setColor(new Color(250, 250, 250, 50));
        g2.fillRect(gp.screenWidth/2 - 100, 465, 200, 50);
        g2.setColor(Color.WHITE);
        g2.setFont(arial_28_Bold);

        g2.drawString(Retry, gp.screenWidth/2 -Retry.length()*7,  500);
        g2.drawImage(logo, 50, 50, btnCanon.height*3 ,btnCanon.height*3,null);


        g2.drawImage(logo, gp.screenWidth - btnCanon.height*3 - 50, 50, btnCanon.height*3 ,btnCanon.height*3,null);





    }




    public void draw(Graphics2D g2){
        if (uiPanel == "basic"){
            BasicUI(g2);

        } if (uiPanel == "competence"){
            CompetenceUI(g2);
        }
        if (showControl==true){
            ControllUI(g2);
            StatsUI(g2);
        }
        if (uiInventory == true){
            InventaireUI(g2);
        }
        if (uiGameover == true){
           GameOverUI(g2);
        }

    }

    public void update() {

        if (isPlacingDef) {
            gp.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
        } else {
            gp.setCursor(Cursor.getDefaultCursor());
        }
        if (uiPanel.equals("competence")) {
            if (gp.mouseH.mousePressedVar) {
                if (gp.playerXP.cPAvailable > 0) {
                    Point mousePoint = new Point(gp.mouseH.x, gp.mouseH.y);

                    if (btnSeeHealthBar.contains(mousePoint)) {


                        if (gp.player.canViewHealthBar == false) {
                            gp.mouseH.mousePressedVar = false;
                            gp.playerXP.cPAvailable -= 1;
                            gp.playerXP.cPUsed += 1;
                        }
                        gp.player.canViewHealthBar = true;


                    }
                    if (btnSpeedUpgrade1.contains(mousePoint) && gp.player.speedMultiplier == 1) {
                        gp.player.speedMultiplier += 0.08;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnSpeedUpgrade2.contains(mousePoint) && gp.player.speedMultiplier > 1 && gp.player.speedMultiplier < 1.15) {
                        gp.player.speedMultiplier += 0.08;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnSpeedUpgrade3.contains(mousePoint) && gp.player.speedMultiplier > 1.09 && gp.player.speedMultiplier < 1.23) {
                        gp.player.speedMultiplier += 0.08;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnSpeedUpgrade4.contains(mousePoint) && gp.player.speedMultiplier > 1.17 && gp.player.speedMultiplier < 1.31) {
                        gp.player.speedMultiplier += 0.08;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnEnduranceUpgrade1.contains(mousePoint) && gp.player.maxEndurance == 4) {
                        gp.player.maxEndurance += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnEnduranceUpgrade2.contains(mousePoint) && gp.player.maxEndurance == 5) {
                        gp.player.maxEndurance += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnEnduranceUpgrade3.contains(mousePoint) && gp.player.maxEndurance == 6) {
                        gp.player.maxEndurance += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnEnduranceUpgrade4.contains(mousePoint) && gp.player.maxEndurance == 7) {
                        gp.player.maxEndurance += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnStrengthUpgrade1.contains(mousePoint) && gp.player.strengthMultiplier == 1) {
                        gp.player.strengthMultiplier += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnStrengthUpgrade2.contains(mousePoint) && gp.player.strengthMultiplier == 2) {
                        gp.player.strengthMultiplier += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnStrengthUpgrade3.contains(mousePoint) && gp.player.strengthMultiplier == 3) {
                        gp.player.strengthMultiplier += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnStrengthUpgrade4.contains(mousePoint) && gp.player.strengthMultiplier == 4) {
                        gp.player.strengthMultiplier += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnExpUpgrade1.contains(mousePoint) && gp.player.expMultiplier == 1) {
                        gp.player.expMultiplier += 0.5;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnExpUpgrade2.contains(mousePoint) && gp.player.expMultiplier > 1 && gp.player.expMultiplier < 1.99) {
                        gp.player.expMultiplier += 0.5;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnExpUpgrade3.contains(mousePoint) && gp.player.expMultiplier > 1.51 && gp.player.expMultiplier < 2.49) {
                        gp.player.expMultiplier += 0.5;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnExpUpgrade4.contains(mousePoint) && gp.player.expMultiplier > 2.01 && gp.player.expMultiplier < 2.99) {
                        gp.player.expMultiplier += 0.5;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnRFortune.contains(mousePoint) && gp.player.ressourcesFortune < 2) {
                        gp.player.ressourcesFortune += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }
                    if (btnGoldFortune.contains(mousePoint) && gp.player.goldFortune < 2) {
                        gp.player.goldFortune += 1;

                        gp.mouseH.mousePressedVar = false;
                        gp.playerXP.cPAvailable -= 1;
                        gp.playerXP.cPUsed += 1;

                    }


                }
            }
        }
        if (uiGameover == true) {
            if (gp.mouseH.mousePressedVar) {
                Point mousePoint = new Point(gp.mouseH.x, gp.mouseH.y);
                if (btnRetry.contains(mousePoint)) {

                    //c'est mieux comme ça
                    for (int i =0; i < gp.defense.length; i++) {
                        gp.defense[i] = null;
                    }

                    for (int i =0; i < gp.itm.length; i++) {
                        gp.itm[i] = null;
                    }
                    for (int i =0; i < gp.monster.length; i++) {
                        gp.monster[i] = null;
                    }
                    for (int i =0; i < gp.core.length; i++) {
                        gp.core[i] = null;
                    }


                    gp.player.setDefaultValues();
                    aSetter.setItem();
                    gp.playerXP.setDefaultXP();
                    gp.dayCycle.setDefaultTime();


                    aSetter.setDefense();
                    aSetter.setMonster();

                    gp.GameState = gp.PlayState;
                    uiGameover = false;
                    gp.player.speed=4;
                }
            }

        }



        if (uiInventory == true) {
            if (gp.mouseH.mousePressedVar) {
                Point mousePoint = new Point(gp.mouseH.x, gp.mouseH.y);
                if (btnCanon.contains(mousePoint) && gp.player.oak >= 10) {
                    isPlacingDef = true;
                    gp.mouseH.mousePressedVar = false;
                    defType="canon";
                } else if (btnFlameThrower.contains(mousePoint) && gp.player.woodBrazier >= 10) {
                    isPlacingDef = true;
                    gp.mouseH.mousePressedVar = false;
                    defType="flameThrower";
                }else if (btnPricklyGround.contains(mousePoint) && gp.player.oak >= 15) {
                    isPlacingDef = true;
                    gp.mouseH.mousePressedVar = false;
                    defType="pricklyGround";

                }else if (btnWall.contains(mousePoint) && gp.player.oak >= 15) {
                    isPlacingDef = true;
                    gp.mouseH.mousePressedVar = false;
                    defType="wall";

                } else if (btnSpearThrower.contains(mousePoint) ) {
                    isPlacingDef = true;
                     gp.mouseH.mousePressedVar = false;
                     defType="upgrade";

            }
            }

        }
        if (isPlacingDef == true) {
            if (gp.mouseH.mousePressedVar) {


                Point mousePoint = new Point(gp.mouseH.x, gp.mouseH.y);
                int mouseX = mousePoint.x;
                int mouseY = mousePoint.y;

                int worldMouseX = mouseX + gp.player.worldx - gp.player.screenX;
                int worldMouseY = mouseY + gp.player.worldy - gp.player.screenY;

                int col = worldMouseX / gp.tileSize;
                int row = worldMouseY / gp.tileSize;
                    if (col >= 0 && row >= 0 && col < gp.tileM.mapTileNumber.length && row < gp.tileM.mapTileNumber[0].length) {
                        int clickedTileID = 0;
                        if (clickedTileID == 0) {

                            for (int i = 0; i < gp.defense.length ; i++) {
                                if (gp.defense[i] !=null &&   gp.defense[i].worldx==col * gp.tileSize && gp.defense[i].worldy==row * gp.tileSize){
                                    if ( defType =="upgrade" && gp.defense[i].upCost!=null){
                                            Player p = gp.player;
                                            ArrayList<Integer> d = gp.defense[i].upCost ;
                                            if (
                                                p.goldCoin >= d.get(0) &&
                                                p.oak>=d.get(1) &&
                                                p.birch>= d.get(2) &&
                                                p.darkOak>=d.get(3) &&
                                                p.cherryWood>=d.get(4) &&
                                                p.woodBrazier>=d.get(5) &&
                                                p.chargedWood>=d.get(6) &&
                                                p.rock>=d.get(7)&&
                                                p.iron>= d.get(8) &&
                                                p.titane>=d.get(9) &&
                                                p.rubis >= d.get(10) &&
                                                p.onyx>=d.get(11) &&
                                                        gp.defense[i].level< gp.defense[i].maxLevel
                                            ){

                                                p.goldCoin -= d.get(0) ;
                                                        p.oak-=d.get(1);
                                                        p.birch-=d.get(2);
                                                        p.darkOak-=d.get(3);
                                                        p.cherryWood-=d.get(4) ;
                                                        p.woodBrazier-=d.get(5) ;
                                                        p.chargedWood-=d.get(6) ;
                                                        p.rock-=d.get(7);
                                                        p.iron-= d.get(8);
                                                        p.titane-=d.get(9);
                                                        p.rubis -= d.get(10);
                                                        p.onyx-=d.get(11);
                                                String dir = gp.defense[i].direction;
                                                gp.defense[i]=gp.defense[i].nextLevel;
                                                gp.defense[i].worldx=col * gp.tileSize;
                                                gp.defense[i].worldy=row * gp.tileSize;
                                                gp.defense[i].direction=dir;

                                        }
                                    }
                                    isPlacingDef=false;
                                }
                            }
                            if (isPlacingDef==true && defType !="upgrade"){
                                isPlacingDef = false;

                                Player p = gp.player;

                                ArrayList<Integer> placeCost= new ArrayList<Integer>();


                                switch (defType){
                                    case "canon":
                                        Canon defenseClass1 = new Canon(gp);

                                         placeCost = defenseClass1.builtCost;

                                        break;


                                    case "wall" :
                                        WoodWall defenseClass2 = new WoodWall(gp);

                                        placeCost = defenseClass2.builtCost;

                                        break;

                                    case "flameThrower":
                                        FlameThrower defenseClass3 = new FlameThrower(gp);

                                        placeCost = defenseClass3.builtCost;

                                        break;

                                    case "pricklyGround":
                                        PricklyGround_wood defenseClass4 = new PricklyGround_wood(gp);

                                        placeCost = defenseClass4.builtCost;

                                        break;
                                }






                                if (
                                        p.goldCoin >= placeCost.get(0) &&
                                                p.oak>=placeCost.get(1) &&
                                                p.birch>= placeCost.get(2) &&
                                                p.darkOak>=placeCost.get(3) &&
                                                p.cherryWood>=placeCost.get(4) &&
                                                p.woodBrazier>=placeCost.get(5) &&
                                                p.chargedWood>=placeCost.get(6) &&
                                                p.rock>=placeCost.get(7)&&
                                                p.iron>= placeCost.get(8) &&
                                                p.titane>=placeCost.get(9) &&
                                                p.rubis >= placeCost.get(10) &&
                                                p.onyx>=placeCost.get(11)
                                ){

                                    p.goldCoin -= placeCost.get(0) ;
                                    p.oak-=placeCost.get(1);
                                    p.birch-=placeCost.get(2);
                                    p.darkOak-=placeCost.get(3);
                                    p.cherryWood-=placeCost.get(4) ;
                                    p.woodBrazier-=placeCost.get(5) ;
                                    p.chargedWood-=placeCost.get(6) ;
                                    p.rock-=placeCost.get(7);
                                    p.iron-= placeCost.get(8);
                                    p.titane-=placeCost.get(9);
                                    p.rubis -= placeCost.get(10);
                                    p.onyx-=placeCost.get(11);
                                    dManager.addDefense(defType, col * gp.tileSize, row * gp.tileSize);

                                }

                            }


                            gp.mouseH.mousePressedVar = false;


                        }
                    }
                }
            }
        }
    }