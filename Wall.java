import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
/// Creating a wall and adding them into the map.I handled the map design here.
public class Wall {
    private Image wallimage ;
    private ImageView wallimageview;
    public Wall(){
        wallimage = new Image("wall.png");
        wallimageview = new ImageView(wallimage);
    }
    public ImageView getWall() {
        return wallimageview;
    }
    public ImageView getWallimage() {
        return wallimageview;
    }
    public void setLocation(double x,double y){
        wallimageview.setX(x);
        wallimageview.setY(y);
    }
    public double getWidth(){
        return wallimage.getWidth();
    }
    public double getHeight(){
        return wallimage.getHeight();
    }

    public static void wallCreating(double width, double height, ArrayList<Wall> walls, Group objects) {
        double x=0,y=0;

        while (x<width) {
            Wall wall = new Wall();
            wall.setLocation(x,0);
            walls.add(wall);
            objects.getChildren().add(wall.getWallimage());

            Wall wall2 = new Wall();
            wall2.setLocation(x,height-wall2.getHeight());
            objects.getChildren().add(wall2.getWallimage());
            walls.add(wall2);
            x+=wall2.getWidth();

        }
        while (y<height) {
            Wall wall3 = new Wall();
            wall3.setLocation(0,y);
            walls.add(wall3);
            objects.getChildren().add(wall3.getWallimage());
            Wall wall4 = new Wall();
            wall4.setLocation(width-wall4.getWidth(),y);
            walls.add(wall4);
            objects.getChildren().add(wall4.getWallimage());
            y+=wall4.getHeight();
        }
        x=300;
        y=250;
        while (x<500) {
            Wall wall5 = new Wall();
            wall5.setLocation(x,y);
            walls.add(wall5);
            objects.getChildren().add(wall5.getWallimage());
            x+=wall5.getWidth();



        }
        x=80;
        y=250;
        while (y<500) {
            Wall wall6 = new Wall();
            wall6.setLocation(x,y);
            walls.add(wall6);
            objects.getChildren().add(wall6.getWallimage());
            Wall wall7 = new Wall();
            wall7.setLocation(x+wall7.getWidth(),y);
            walls.add(wall7);
            objects.getChildren().add(wall7.getWallimage());
            Wall wall8 = new Wall();
            wall8.setLocation(width-x-wall8.getWidth(),y);
            walls.add(wall8);
            objects.getChildren().add(wall8.getWallimage());
            Wall wall9 = new Wall();
            wall9.setLocation(width-x-2*wall9.getWidth(),y);
            walls.add(wall9);
            objects.getChildren().add(wall9.getWallimage());
            y+=wall7.getHeight();

        }
        x=180;
        y=320;
        while (y<500) {
            Wall wall10 = new Wall();
            wall10.setLocation(x,y);
            walls.add(wall10);
            objects.getChildren().add(wall10.getWallimage());
            Wall wall11 = new Wall();
            wall11.setLocation(x+wall11.getWidth(),y);
            walls.add(wall11);
            objects.getChildren().add(wall11.getWallimage());
            Wall wall12 = new Wall();
            wall12.setLocation(width-x-wall12.getWidth(),y);
            walls.add(wall12);
            objects.getChildren().add(wall12.getWallimage());
            Wall wall13 = new Wall();
            wall13.setLocation(width-x-2*wall13.getWidth(),y);
            walls.add(wall13);
            objects.getChildren().add(wall13.getWallimage());
            y+=wall12.getHeight();
        }




    }

}
