package coreProtector.gameGestion;

import coreProtector.entity.Entity;
import coreProtector.entity.Player;
import coreProtector.entity.PlayerXP;
import coreProtector.entity.mobs.Goblin;
import coreProtector.items.*;
import coreProtector.tiles.TileManager;
import coreProtector.userInterface.UI;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements  Runnable{
    //paramettres de l'ecran---------------

    final int originalTileSize=32; // la taille de chacun de nos sprites et tiles (pixel art)
    public final int scale=4; // un multiplicateur pour augmenter la taille sur l'ecran car sinon tout est minuscule
    public final int tileSize= originalTileSize*scale; // La taille visible, donc agrandie, en pixel de chaque sprites

    public final int maxScreenCol=12; //Le nombre max de tiles en largeur sur l'ecran
    public final int maxScreenRow=6; // idem mais en hauteur
    public final int screenWidth=tileSize*maxScreenCol; // la taille final de l'ecran
    public final int screenHeight=tileSize*maxScreenRow;//    ^
    //-------------------------------------

    //parametre monde
    public final int maxWorldCol=250; // nombre max de tile en longueur
    public final int maxWorldRow=250;//^Idem mais en hauteur
    public final int worldWidth= tileSize*maxWorldCol;//^Idem mais en pixel
    public final int worldHeight= tileSize*maxWorldRow;//^Idem mais en hauteur

    //état du jeu
    public int GameState;
    final public int PlayState = 1;
    final public int GameOverState = 2;
    //l'intérêts des "gamestate" est de pouvoir changer le comportement du jeux en fonction des besoins, par exemple
    //quand le jeu en en états de game over, certaine touche seront désactivée (on ne pourra par exemple plus ouvrir l'inventaire)


    int FPS=60;// Fps

    public TileManager tileM= new TileManager(this);
    KeyHandler keyH= new KeyHandler(this);
    public MouseHandler mouseH=new MouseHandler();


    Thread gameThread;
    public CollisionManager collisionM= new CollisionManager(this);
    public AssetSetter aSetter= new AssetSetter(this);
    public  UI ui=new UI(this);
    public Player player= new Player(this, keyH);
    public PlayerXP playerXP= new PlayerXP(this);
    public SuperItem itm[]=new  SuperItem[1000];
    public DayCycle dayCycle = new DayCycle();

    public Entity monster[] = new Entity[1000];
    public Entity ressources[] = new Entity[1000];

    public Entity defense[] = new Entity[1000];
    public Entity core[] = new Entity[9];



    ArrayList<Entity> entityList = new ArrayList<>();
    public ArrayList<Entity> projectileList = new ArrayList<>();





    // creer un un panel qui va prendre toutes les info utiles de l'ecran pour y afficher
    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth,screenHeight));
        this.setBackground(Color.white);
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.setFocusTraversalKeysEnabled(false);
        this.addKeyListener(keyH);

        this.addMouseListener(mouseH);
        this.setFocusable(true);
    }

    public void setupGame(){
        aSetter.setItem();
        aSetter.setMonster();
        aSetter.setDefense();
        GameState = PlayState;
        player.setDefaultValues();
        playerXP.setDefaultXP();
        dayCycle.setDefaultTime();
    }


    public void startGameThread(){
        gameThread=new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval=1000000000/FPS; //L'intervalle ou on va mettre a jour l'ecran en nansec
        double delta=0;
        long lastTime=System.nanoTime();
        long currentTime;
        long timer=0;
        int drawCount=0;

       while ( gameThread !=null){
        //Gestion de la MAJ de l'ecran.
           currentTime=System.nanoTime();
           delta +=(currentTime- lastTime)/drawInterval;
           timer+=(currentTime-lastTime);
           lastTime=currentTime;

           if(delta >=1){
               update();
               repaint();
               delta--;
               drawCount++;
           }

           if(timer>= 1000000000){
               timer=0;
               drawCount=0;
           }


       }
    }

    public void update(){
        Random rd= new Random();
        player.update();
        ui.update();
        dayCycle.update();

        for (int i = 0; i <projectileList.size();i++){
            if (projectileList.get(i) !=null){
                if (projectileList.get(i).alive==true){
                    projectileList.get(i).update();
                }if (projectileList.get(i).alive==false){
                    projectileList.remove(i);
                }

            }
        }

        for (int i =0; i < defense.length; i++) {
            if (defense[i] != null) {
                defense[i].update();
            }
            if (defense[i] !=null && defense[i].life<=0) {

                if (defense[i].name=="Core Box"){

                    GameState=GameOverState;

                    ui.uiGameover = true;






                }else{
                    defense[i]=null;
                }


            }
        }

        for (int i =0; i < monster.length; i++){
            if (monster[i]!= null){
                monster[i].update();
            }
            if (monster[i] !=null && monster[i].life<=0){
                String mob = monster[i].name;
                int stack;
                switch (mob){



                    case "Goblin Lvl1":
                        playerXP.updateExperience(25);

                        break;
                }
                monster[i]=null;


            }
        }


        for (int i =0; i < ressources.length; i++){
            if (ressources[i]!= null){
                ressources[i].update();
            }
            if (ressources[i] !=null && ressources[i].life<=0){
                String mob = ressources[i].name;
                int stack;
                switch (mob){

                    case "Oak Wood":
                        playerXP.updateExperience(5);
                        stack= rd.nextInt(3,5);
                        for (int j = 0; j < 9999; j++) {
                            if (itm[j]==null){
                                itm[j]=new OakWoodItem(this);
                                itm[j].worldX= ressources[i].worldx+ ressources[i].hitBox.width/2 ;
                                itm[j].worldY=ressources[i].worldy + ressources[i].hitBox.height/2;
                                itm[j].stack=stack;
                                break;
                            }
                        }


                        break;


                    case "Dark Oak Wood":
                        playerXP.updateExperience(5);
                        stack= rd.nextInt(3,5);
                        for (int j = 0; j < 9999; j++) {
                            if (itm[j]==null){
                                itm[j]=new DarkOakWoodItem(this);
                                itm[j].worldX= ressources[i].worldx+ ressources[i].hitBox.width/2 ;
                                itm[j].worldY=ressources[i].worldy + ressources[i].hitBox.height/2;
                                itm[j].stack=stack;
                                break;
                            }
                        }


                        break;


                    case "Cherry Wood":
                        playerXP.updateExperience(5);
                        stack= rd.nextInt(3,5);
                        for (int j = 0; j < 9999; j++) {
                            if (itm[j]==null){
                                itm[j]=new CherryWoodItem(this);
                                itm[j].worldX= ressources[i].worldx+ ressources[i].hitBox.width/2 ;
                                itm[j].worldY=ressources[i].worldy + ressources[i].hitBox.height/2;
                                itm[j].stack=stack;
                                break;
                            }
                        }


                        break;



                    case "Blazing Wood":
                        playerXP.updateExperience(5);
                        stack= rd.nextInt(3,5);
                        for (int j = 0; j < 9999; j++) {
                            if (itm[j]==null){
                                itm[j]=new BlazingWoodItem(this);
                                itm[j].worldX= ressources[i].worldx+ ressources[i].hitBox.width/2 ;
                                itm[j].worldY=ressources[i].worldy + ressources[i].hitBox.height/2;
                                itm[j].stack=stack;
                                break;
                            }
                        }
                    case "onyx":
                        playerXP.updateExperience(5);
                        stack= rd.nextInt(3,5);
                        for (int j = 0; j < 9999; j++) {
                            if (itm[j]==null){
                                itm[j]=new OnyxItem(this);
                                itm[j].worldX= ressources[i].worldx+ ressources[i].hitBox.width/2 ;
                                itm[j].worldY=ressources[i].worldy + ressources[i].hitBox.height/2;
                                itm[j].stack=stack;
                                break;
                            }
                        }


                        break;

                    case "iron":
                        playerXP.updateExperience(5);
                        stack= rd.nextInt(3,5);
                        for (int j = 0; j < 9999; j++) {
                            if (itm[j]==null){
                                itm[j]=new IronItem(this);
                                itm[j].worldX= ressources[i].worldx+ ressources[i].hitBox.width/2 ;
                                itm[j].worldY=ressources[i].worldy + ressources[i].hitBox.height/2;
                                itm[j].stack=stack;
                                break;
                            }
                        }


                        break;
                    case "stone":
                        playerXP.updateExperience(5);
                        stack= rd.nextInt(3,5);
                        for (int j = 0; j < 9999; j++) {
                            if (itm[j]==null){
                                itm[j]=new StoneItem(this);
                                itm[j].worldX= ressources[i].worldx+ ressources[i].hitBox.width/2 ;
                                itm[j].worldY=ressources[i].worldy + ressources[i].hitBox.height/2;
                                itm[j].stack=stack;
                                break;
                            }
                        }


                        break;

                    case "ruby":
                        playerXP.updateExperience(5);
                        stack= rd.nextInt(3,5);
                        for (int j = 0; j < 9999; j++) {
                            if (itm[j]==null){
                                itm[j]=new RubyItem(this);
                                itm[j].worldX= ressources[i].worldx+ ressources[i].hitBox.width/2 ;
                                itm[j].worldY=ressources[i].worldy + ressources[i].hitBox.height/2;
                                itm[j].stack=stack;
                                break;
                            }
                        }


                        break;



                }
                ressources[i]=null;


            }
        }






    }

    //Methode pour dessiner avec Jpanel
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        // on modifie car c'est mieux pour faire un jeux que en 2D
        Graphics2D g2= (Graphics2D) g;

        tileM.draw(g2);

        for(int i=0;i<itm.length; i++){
            if(itm[i]!=null){
                itm[i].draw(g2,this);
            }
        }
        for(int i=0;i<defense.length; i++){
            if(defense[i]!=null){
                defense[i].draw(g2);
            }
        }
        for(int i=0;i<core.length; i++){
            if(core[i]!=null){
                core[i].draw(g2);
            }
        }
        for(int i=0;i<monster.length; i++){
            if(monster[i]!=null){
                monster[i].draw(g2);
            }
        }

        for(int i=0;i<ressources.length; i++){
            if(ressources[i]!=null){
                ressources[i].draw(g2);
            }
        }
        for(int i=0;i<projectileList.size(); i++){
            if(projectileList.get(i) !=null){
                projectileList.get(i).draw(g2);
            }
        }

        player.draw(g2);

        ui.draw(g2);
        //Une fois afficher le pc peut y enlever de la memoire( c'est pour pas surcharger la ram)
        g2.dispose();
    }


}
