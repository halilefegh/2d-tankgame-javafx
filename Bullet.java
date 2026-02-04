import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.Group;
import javafx.util.Duration;

import java.util.ArrayList;

/// In bullet class,I have to fire functions.One is for enemy's,other for player.I made it like that because enemies can not shoot each other.
/// Bullets also have some moving functions.Bullets go in the same direction as Tank's.I check if a bullet collide with a wall here.
public class Bullet {
    private Image bulletImage;
    private Image explosion;
    private ImageView bullet;

    public Bullet(){
        bulletImage = new Image("bullet.png");
        explosion = new Image("smallExplosion.png");
        bullet = new ImageView(bulletImage);
    }
    public void setSpawn(double x, double y){
        bullet.setX(x);
        bullet.setY(y);
    }
    public ImageView getBullet(){
        return bullet;
    }

    public void fire(double angle, ArrayList<Wall> walls, Group objects,ArrayList<Tank> enemies,Tank player) {
        AnimationTimer bulletboom = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    objects.getChildren().remove(bullet);
                    stop();
                }
            }
        };



        AnimationTimer bulletcheck = new AnimationTimer() {
            public void handle(long now) {
                for (Tank tank : enemies) {
                    if (!tank.isDead()) {
                        if (tank.getTank().getBoundsInParent().intersects(bullet.getBoundsInParent())) {
                            objects.getChildren().remove(bullet);
                            bullet.setImage(explosion);
                            tank.Death();
                            ((PlayerTank) player).getKill();
                            AnimationTimer tankboom = new AnimationTimer() {
                                public void handle(long now) {
                                    if (!player.gamestopped) {
                                        enemies.remove(tank);
                                        objects.getChildren().remove(tank.getTank());
                                        stop();
                                    }
                                }
                            };
                            PauseTransition death = new PauseTransition(Duration.seconds(1));
                            death.setOnFinished(e -> {
                                tankboom.start();

                            });
                            death.play();
                            stop();

                        }
                    }
                }

            }
        };bulletcheck.start();

        PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
        AnimationTimer right = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    bullet.setX(bullet.getX() + 2);
                    for (Wall wall : walls) {
                        if (bullet.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                            bullet.setImage(explosion);
                            stop();
                            bulletcheck.stop();
                            pause.setOnFinished(e -> {
                                bulletboom.start();
                            });
                            pause.play();
                        }
                    }
                }
            }
        };
        AnimationTimer left = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    bullet.setX(bullet.getX() - 2);
                    for (Wall wall : walls) {
                        if (bullet.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                            bullet.setImage(explosion);
                            bulletcheck.stop();
                            stop();
                            pause.setOnFinished(e -> {
                                bulletboom.start();
                            });
                            pause.play();
                        }
                    }
                }
            }
        };
        AnimationTimer down = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    bullet.setY(bullet.getY() + 2);
                    for (Wall wall : walls) {
                        if (bullet.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                            bullet.setImage(explosion);
                            bulletcheck.stop();
                            stop();
                            pause.setOnFinished(e -> {
                                bulletboom.start();
                            });
                            pause.play();
                        }
                    }
                }
            }
        };

        AnimationTimer up = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    bullet.setY(bullet.getY() - 2);
                    for (Wall wall : walls) {
                        if (bullet.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                            bullet.setImage(explosion);
                            bulletcheck.stop();
                            stop();
                            pause.setOnFinished(e -> {
                                bulletboom.start();
                            });
                            pause.play();
                        }
                    }
                }
            }
        };

        bullet.setRotate(angle);
        if (angle==0){right.start();}
        else if(angle==90){down.start();}
        else if(angle==180){left.start();}
        else if(angle==270){up.start();}

    }
    public void fire(double angle, ArrayList<Wall> walls, Group objects,Tank player,double spawnpointx,double spawnpointy) {
        AnimationTimer bulletboom = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    objects.getChildren().remove(bullet);
                    stop();
                }
            }
        };

        AnimationTimer bulletcheck = new AnimationTimer() {
            public void handle(long now) {
                if (!player.isDead()) {
                    if (player.getTank().getBoundsInParent().intersects(bullet.getBoundsInParent())) {
                        player.Death();
                        objects.getChildren().remove(bullet);
                        PauseTransition death = new PauseTransition(Duration.seconds(1));
                        death.setOnFinished(e -> {
                            ((PlayerTank) player).respawnOrDie(spawnpointx, spawnpointy);
                        });
                        death.play();

                    }
                }
            }

        };bulletcheck.start();

        PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
        AnimationTimer right = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    bullet.setX(bullet.getX() + 2);
                    for (Wall wall : walls) {
                        if (bullet.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                            bullet.setImage(explosion);
                            stop();
                            bulletcheck.stop();
                            pause.setOnFinished(e -> {
                                bulletboom.start();
                            });
                            pause.play();
                        }
                    }
                }
            }
        };
        AnimationTimer left = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    bullet.setX(bullet.getX() - 2);
                    for (Wall wall : walls) {
                        if (bullet.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                            bullet.setImage(explosion);
                            bulletcheck.stop();
                            stop();
                            pause.setOnFinished(e -> {
                                bulletboom.start();
                            });
                            pause.play();
                        }
                    }
                }
            }
        };
        AnimationTimer up = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    bullet.setY(bullet.getY() - 2);
                    for (Wall wall : walls) {
                        if (bullet.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                            bullet.setImage(explosion);
                            bulletcheck.stop();
                            stop();
                            pause.setOnFinished(e -> {
                                bulletboom.start();
                            });
                            pause.play();
                        }
                    }
                }
            }
        };
        AnimationTimer down = new AnimationTimer() {
            public void handle(long now) {
                if (!player.gamestopped) {
                    bullet.setY(bullet.getY() + 2);
                    for (Wall wall : walls) {
                        if (bullet.getBoundsInParent().intersects(wall.getWall().getBoundsInParent())) {
                            bullet.setImage(explosion);
                            bulletcheck.stop();
                            stop();
                            pause.setOnFinished(e -> {
                                bulletboom.start();
                            });

                            pause.play();
                        }
                    }
                }
            }
        };
        bullet.setRotate(angle);
        if (angle==0){right.start();}
        else if(angle==90){down.start();}
        else if(angle==180){left.start();}
        else if(angle==270){up.start();}

    }
}
