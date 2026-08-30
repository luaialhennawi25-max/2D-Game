package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.UtilityTool;

public class TileManager {

    GamePanel gp;
    public Tile[] tile; //array of tiles
    public int mapTileNum[][]; //2D array to hold the tile numbers for the map

    public TileManager(GamePanel gp){
        
        this.gp = gp;
        
        tile = new Tile[50]; //we will have 50 different tiles
        mapTileNum = new int[gp.maxWorldRow][gp.maxWorldCol]; // initialize the mapTileNum array with the size of the world
        
        getTileImage();
        loadMap("/maps/worldV2.txt");
    }
    
    public void getTileImage(){
    
            // PLACEHOLDER TILES
            setup(0, "grass00", false);
            setup(1, "grass00", false);
            setup(2, "grass00", false);
            setup(3, "grass00", false);
            setup(4, "grass00", false);
            setup(5, "grass00", false);
            setup(6, "grass00", false);
            setup(7, "grass00", false);
            setup(8, "grass00", false);
            setup(9, "grass00", false);
            // PLACEHOLDER TILES


            setup(10, "grass00", false);
            setup(11, "grass01", false);
            setup(12, "water00", true);
            setup(13, "water01", true);
            setup(14, "water02", true);
            setup(15, "water03", true);
            setup(16, "water04", true);
            setup(17, "water05", true);
            setup(18, "water06", true);
            setup(19, "water07", true);
            setup(20, "water08", true);
            setup(21, "water09", true);
            setup(22, "water10", true);
            setup(23, "water11", true);
            setup(24, "water12", true);
            setup(25, "water13", true);
            setup(26, "road00", false);
            setup(27, "road01", false);
            setup(28, "road02", false);
            setup(29, "road03", false);
            setup(30, "road04", false);
            setup(31, "road05", false);
            setup(32, "road06", false);
            setup(33, "road07", false);
            setup(34, "road08", false);
            setup(35, "road09", false);
            setup(36, "road10", false);
            setup(37, "road11", false);
            setup(38, "road12", false);
            setup(39, "Dirt", false);
            setup(40, "wall", true);
            setup(41, "Tree1_cut_left1_s", true);







            }


    // Method to set up a tile with its image and collision property        
    public void setup(int index, String imageName, boolean collision) {
        
        UtilityTool uTool = new UtilityTool();

        try{
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResourceAsStream("/tiles/" + imageName +".png"));
            tile[index].image = uTool.scaleImage(tile[index].image, gp.tileSize, gp.tileSize);
            tile[index].collision = collision;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap(String filePath){

        try {
            InputStream is = getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            
            int col = 0;
            int row = 0;

            // Read the map file and store the tile numbers in the mapTileNum array
            while(col < gp.maxWorldCol && row < gp.maxWorldRow){
                String line = br.readLine();// read a line from the map file

                while(col < gp.maxWorldCol){
                    String numbers[] = line.split(" ");// split the line into numbers
                    int num = Integer.parseInt(numbers[col]);// convert the string to an integer

                    mapTileNum[row][col] = num;// store the tile number to the mapTileNum array
                    col++;
                }
                if(col == gp.maxWorldCol){
                    col = 0;
                    row++;
                }

            }
             br.close();
                



        } catch(Exception e) {
           
        }
    }

    public void draw(Graphics2D g2){
       
        int worldCol = 0;
        int worldRow = 0;
        
        while(worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow){

            int tileNum = mapTileNum[worldRow][worldCol];

            // Calculate the world coordinates of the tile
            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;

            // Only draw the tile if it's within the visible screen area
            if(screenX + gp.tileSize > 0 &&
               screenX < gp.screenWidth &&
               screenY + gp.tileSize > 0 &&
               screenY < gp.screenHeight){
               

                 // draw grass under tree first
                 if(tileNum == 41){
                   g2.drawImage(tile[0].image, screenX, screenY, null);
                } 
                           
                g2.drawImage(tile[tileNum].image, screenX, screenY, null);

        }
            worldCol++;
          
            if(worldCol == gp.maxWorldCol){
                worldCol = 0;
                worldRow++;
            }
        }

       

   
    }

}