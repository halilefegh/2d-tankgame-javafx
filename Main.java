import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.input.KeyCode;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import javafx.scene.text.Text;
import javafx.scene.layout.StackPane;
import java.util.Set;

public class Main extends Application {
    Group objects;
    ArrayList<Tank> enemies;
    ArrayList<Wall> walls;
    Tank player;
    Text score;
    Text health;
    Text pause ;
    Scene scene;
    Pane pane;
    Set<KeyCode> keys=new HashSet<>();
    boolean gamestopped=false;
    double scenewidth = 800;
    double sceneheight = 600;
    double spawnpointx = 400;
    double spawnpointy = 350;
    /// There are some start functions to restart game easier.
    public void startObject(){
        objects=new Group();
        objects.getChildren().clear();

    }
    public void startPlayer(){
        player= new PlayerTank(objects,spawnpointx,spawnpointy);
        enemies= new ArrayList<>();

    }
    public ArrayList<Wall> startWalls(){
        walls= new ArrayList<>();
        Wall.wallCreating(scenewidth, sceneheight, walls, objects);
        return walls;
    }
    public void startEnemies(){

        Random rand = new Random();
        PauseTransition enemyspawn = new PauseTransition(Duration.seconds(rand.nextInt(4)+4));
        enemyspawn.setOnFinished(e -> {
                if (!gamestopped) {
                        if (enemies.size()<6) {
                            double x = rand.nextDouble();
                            double y = rand.nextDouble();
                            Tank enemy = new EnemyTank(x * scenewidth * 0.75 + 30, y * 200 * 0.25 + 30, objects);
                            enemies.add(enemy);
                            ((EnemyTank) enemy).enemyTankMovement(walls);
                            ((EnemyTank) enemy).shoot(walls, objects, player, spawnpointx, spawnpointy);
                        }
                }enemyspawn.play();
        });enemyspawn.play();
    }
    public void restartEnemies(){
        enemies.clear();
    }
    public void startText(){
        score = new Text("Score: "+((PlayerTank) player).getScore());
        score.setFill(Color.RED);
        pane.getChildren().add(score);
        score.setX(40);
        score.setY(40);
        health = new Text("Health: "+((PlayerTank) player).getHealth());
        health.setFill(Color.RED);
        health.setX(40);
        health.setY(60);
        pane.getChildren().add(health);
        AnimationTimer update = new AnimationTimer() {
            public void handle(long now) {
                score.setText("Score: "+((PlayerTank) player).getScore());
                health.setText("Health: "+((PlayerTank) player).getHealth());
            }
        };update.start();
    }
    public void startGame(){
        pane=new Pane(objects);
        StackPane camera= new StackPane(pane);
        AnimationTimer timer = new AnimationTimer() {
            public void handle(long now) {
                if (player.getTank().getX()>300&&player.getTank().getX()<500) {objects.setLayoutX(300-player.getTank().getX());}
                if (player.getTank().getY()>200&&player.getTank().getY()<400) {objects.setLayoutY(200-player.getTank().getY());}
            }
        };timer.start();
        scene=new Scene(camera,600,400,Color.BLACK);
        pause=new Text("Game Paused");
        pause.setFill(Color.RED);
        pause.setX(180);
        pause.setY(200);
        pause.setFont(Font.font("Arial",42));
        pause.setVisible(false);
        pane.getChildren().add(pause);

    }



    public void start(Stage primaryStage) {

        startObject();
        startWalls();
        startPlayer();
        startEnemies();

        startGame();
        startText();

        ///To prevent player to shoot non stoping.
        AnimationTimer shoottimer = new AnimationTimer() {
            long starttime = 0;
            public void handle(long now) {
                if (now-starttime > 400_000_000) {
                    ((PlayerTank)player).shoot(walls,objects,enemies);
                    starttime=now;
                }

            }

        };

        AnimationTimer playermove = new AnimationTimer() {
            public void handle(long now) {
                if (keys.contains(KeyCode.RIGHT)) {((PlayerTank) player).goRight(walls); }
                else if (keys.contains(KeyCode.LEFT)) {((PlayerTank) player).goLeft(walls); }
                else if (keys.contains(KeyCode.UP)) {((PlayerTank) player).goUp(walls); }
                else if (keys.contains(KeyCode.DOWN)) {((PlayerTank) player).goDown(walls); }
                if (keys.contains(KeyCode.F)) {shoottimer.start(); }
                else{shoottimer.stop();}
            }
        };
        /// This part reads inputs and makes related opearations like pause,restart,close etc.
        AnimationTimer scenecheck = new AnimationTimer() {
            public void handle(long now) {
                playermove.start();
                scene.setOnKeyPressed(event -> {

                    if (event.getCode() == KeyCode.RIGHT) {keys.add(KeyCode.RIGHT);}
                    else if (event.getCode() == KeyCode.LEFT) {keys.add(KeyCode.LEFT);}
                    else if (event.getCode() == KeyCode.UP) {keys.add(KeyCode.UP);}
                    else if (event.getCode() == KeyCode.DOWN) {keys.add(KeyCode.DOWN);}
                    else if (event.getCode() == KeyCode.R) {
                        startObject();
                        startWalls();
                        startPlayer();
                        restartEnemies();
                        startGame();
                        startText();
                        player.getTank().setVisible(true);
                        primaryStage.setScene(scene);
                        gamestopped=false;
                    }
                    if (event.getCode() == KeyCode.F) {
                        keys.add(KeyCode.F);
                    }
                    else if (event.getCode() == KeyCode.ESCAPE) {
                        Platform.exit();
                    }
                    else if (event.getCode() == KeyCode.P) {
                        if (((PlayerTank)player).getHealth() >0) {
                            for (Tank e : enemies) {
                                e.stopgame();
                            }

                            player.stopgame();
                            if (gamestopped) {
                                pause.setVisible(false);
                                gamestopped = false;
                            } else {
                                pause.setVisible(true);


                                gamestopped = true;
                            }
                        }


                    }
                });
                scene.setOnKeyReleased(event -> {
                    if (event.getCode() == KeyCode.RIGHT) {keys.remove(KeyCode.RIGHT);}
                    else if (event.getCode() == KeyCode.LEFT) {keys.remove(KeyCode.LEFT);}
                    else if (event.getCode() == KeyCode.UP) {keys.remove(KeyCode.UP);}
                    else if (event.getCode() == KeyCode.DOWN) {keys.remove(KeyCode.DOWN);}
                    if (event.getCode() == KeyCode.F) {keys.remove(KeyCode.F);}
                });
                if (((PlayerTank)player).getHealth()<=0){
                    objects.getChildren().remove(player.getTank());
                    Text gameover = new Text("GAME OVER");
                    gameover.setFill(Color.RED);
                    gameover.setX(180);
                    gameover.setY(150);
                    gameover.setFont(Font.font("Arial",42));
                    Text score = new Text("Your Score: "+((PlayerTank) player).getScore());
                    score.setFill(Color.RED);
                    score.setX(180);
                    score.setY(210);
                    score.setFont(Font.font("Arial",32));
                    Text restart = new Text("Press R to restart!");
                    restart.setFill(Color.RED);
                    restart.setX(180);
                    restart.setY(250);
                    restart.setFont(Font.font("Arial",32));
                    pane.getChildren().add(score);
                    pane.getChildren().add(restart);
                    pane.getChildren().add(gameover);
                }
            }
        };scenecheck.start();

        primaryStage.setScene(scene);
        primaryStage.setTitle("Tank Game");
        primaryStage.show();

    }
    public static void main(String[] args) {
        launch(args);
    }








}
