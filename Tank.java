import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.Random;
///I have a abstract tank class and playerTank and enemyTank classes which extends from Tank.
/// PlayerTank have health,score,moving functions and shooting function.
/// EnemyTank have also moving functions but different from playerTank's.They move randomly.They also have shooting function.
/// I check if they collide with a wall in moving functions.


public abstract class Tank {
    protected Image tankImage;
    protected Image tankImage2;
    protected Image explosiongImage;
    protected ImageView tank;
    protected boolean gamestopped=false;
    public void stopgame(){
        if(gamestopped){
            gamestopped=false;
        }
        else{gamestopped=true;}
    }
    public boolean isDead(){
        if (tank.getImage()==explosiongImage){return true;}
        else{return false;}
    }
    public ImageView getTank() {return tank;}
    public void Remove(){
        tank=null;
    }
    public Tank(String tankImage, String tankImage2, String explosiongImage) {
        this.tankImage = new Image(tankImage);
        this.tankImage2 = new Image(tankImage2);
        this.explosiongImage = new Image(explosiongImage);
        this.tank = new ImageView(tankImage);
    }
    public void Death(){
        tank.setImage(explosiongImage);

    }






}
class PlayerTank extends Tank {
    private int health;
    public int getHealth() {return health;}
    private int score;

    public PlayerTank(Group objects,double spawnpointx,double spawnpointy) {
        super("yellowTank1.png", "yellowTank2.png", "explosion.png");
        objects.getChildren().add(tank);
        tank.setX(spawnpointx);
        tank.setY(spawnpointy);
        health=3;
        score=0;
    }
    public void getKill(){
        score+=100;
    }
    public int getScore() {return score;}



    public void goRight(ArrayList<Wall> walls) {
        if (!gamestopped) {
            if (!(tank.getImage() == explosiongImage)) {
                playeranimation.play();
                tank.setX(tank.getX() + 1);
                for (Wall wall : walls) {
                    if (tank.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                        tank.setX(tank.getX() - 1);
                    }
                }
                tank.setRotate(0);
            }
        }

    }
    public void goLeft(ArrayList<Wall> walls) {
        if (!gamestopped) {
            if (!(tank.getImage() == explosiongImage)) {
                playeranimation.play();
                tank.setX(tank.getX() - 1);
                for (Wall wall : walls) {
                    if (tank.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                        tank.setX(tank.getX() + 1);
                    }
                }
                tank.setRotate(180);
            }
        }
    }
    public void goUp(ArrayList<Wall> walls) {
        if (!gamestopped) {
            if (!(tank.getImage() == explosiongImage)) {
                playeranimation.play();
                tank.setY(tank.getY() - 1);
                for (Wall wall : walls) {
                    if (tank.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                        tank.setY(tank.getY() + 1);
                    }
                }
                tank.setRotate(270);
            }
        }
    }
    public void goDown(ArrayList<Wall> walls) {
        if (!gamestopped) {
            if (!(tank.getImage() == explosiongImage)) {
                playeranimation.play();
                tank.setY(tank.getY() + 1);
                for (Wall wall : walls) {
                    if (tank.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                        tank.setY(tank.getY() - 1);

                    }
                }
                tank.setRotate(90);
            }
        }
    }
    PauseTransition playeranimation= new PauseTransition(Duration.seconds(0.2)); {
        playeranimation.setOnFinished(event -> {
            if (!gamestopped) {
                if (!(tank.getImage() == explosiongImage)) {
                    if (tank.getImage() == tankImage2) {
                        tank.setImage(tankImage);
                    } else {
                        tank.setImage(tankImage2);
                    }
                }
            }

        });
    };

    public void shoot(ArrayList<Wall> walls,Group objects,ArrayList<Tank> enemies) {

        if (!gamestopped) {
            if (!(tank.getImage()==explosiongImage)){
                Bullet b = new Bullet();
                b.setSpawn(tank.getX() + 10, tank.getY() + 10);
                objects.getChildren().add(b.getBullet());
                b.fire(tank.getRotate(), walls, objects, enemies, this);
            }
        }


    }


    public void respawnOrDie(double spawnpointx,double spawnpointy) {
        if (health>1) {
            tank.setImage(tankImage);
            health -= 1;
            tank.setX(spawnpointx);
            tank.setY(spawnpointy);
        }
        else {
            health = 0;
        }
    }
}







class EnemyTank extends Tank {
    public EnemyTank(double spawnx,double spawny,Group objects){
        super("whiteTank1.png","whiteTank2.png","explosion.png");
        objects.getChildren().add(tank);
        tank.setX(spawnx);
        tank.setY(spawny);
    }
    public void shoot(ArrayList<Wall> walls,Group objects,Tank player,double spawnpointx,double spawnpointy){
        Random r = new Random();


        AnimationTimer shootingtimer = new AnimationTimer() {
            long before=0;
            public void handle(long now) {
                long min= 700_000_000;
                long max= 1_000_000_000;
                long time=min+(long)((max-min)*r.nextDouble());
                if (now-before>time) {
                    if (!gamestopped) {
                        if (!(tank.getImage() == explosiongImage)) {
                            Bullet b = new Bullet();
                            b.setSpawn(tank.getX() + 10, tank.getY() + 10);
                            objects.getChildren().add(b.getBullet());
                            b.fire(tank.getRotate(), walls, objects, player, spawnpointx, spawnpointy);

                        }
                        else  {
                            stop();
                        }
                    }

                    before=now;

                }
                else if (gamestopped) {
                    before=now;
                }
            }
        };shootingtimer.start();



    }


    public void enemyTankMovement(ArrayList<Wall> walls) {
        AnimationTimer enemyanimation= new AnimationTimer() {
            long starttime=0;
            public void handle(long now) {
                if (!isDead()) {
                    if (now - starttime > 100_000_000) {
                        if (tank.getImage() == tankImage) {
                            tank.setImage(tankImage2);
                        } else {
                            tank.setImage(tankImage);
                        }
                        starttime = now;
                    }
                }
            }
        };enemyanimation.start();

        AnimationTimer right = new AnimationTimer() {
          public void handle(long now) {
              tank.setX(tank.getX() + 1);
              tank.setRotate(0);
              for (Wall wall : walls) {
                  if (tank.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                      tank.setX(tank.getX() - 1);
                      stop();
                  }
              }
          }
        };
        AnimationTimer left = new AnimationTimer() {
            public void handle(long now) {
                tank.setX(tank.getX() - 1);
                tank.setRotate(180);
                for (Wall wall : walls) {
                    if (tank.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                        tank.setX(tank.getX() + 1);
                        right.start();
                        stop();
                    }
                }
            }
        };
        AnimationTimer up = new AnimationTimer() {
            public void handle(long now) {
                tank.setY(tank.getY() - 1);
                tank.setRotate(270);
                for (Wall wall : walls) {
                    if (tank.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                        tank.setY(tank.getY() + 1);

                        stop();
                    }
                }
            }
        };
        AnimationTimer down = new AnimationTimer() {
            public void handle(long now) {
                tank.setY(tank.getY() + 1);
                tank.setRotate(90);
                for (Wall wall : walls) {
                    if (tank.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                        tank.setY(tank.getY() - 1);
                        up.start();
                        stop();
                    }
                }
            }
        };

        AnimationTimer enemymove = new AnimationTimer() {
            long before=0;
            Random random = new Random();
            public void handle(long now) {
                if(now-before>700_000_000) {
                    right.stop();
                    left.stop();
                    up.stop();
                    down.stop();
                    int x = random.nextInt(4);
                    if(x==0){right.start();}
                    else if(x==1){up.start();}
                    else if(x==2){down.start();}
                    else {left.start();}
                    before=now;
                }
            }
        };enemymove.start();
        AnimationTimer deadcheck = new AnimationTimer() {
            public void handle(long now) {
                if(tank.getImage()==explosiongImage || gamestopped) {
                    right.stop();
                    left.stop();
                    up.stop();
                    down.stop();
                    enemymove.stop();
                    enemyanimation.stop();
                }
                if (!(tank.getImage()==explosiongImage)&&!gamestopped) {
                    enemymove.start();
                    enemyanimation.start();
                }
            }

        };deadcheck.start();

    }

}
