import java.awt.*;
import java.util.*;

public class SandLab
{
  public static void main(String[] args)
  {
    SandLab lab = new SandLab(120, 80);
    lab.run();
  }
  
  //add constants for particle types here
  public static final int EMPTY = 0;
  public static final int METAL = 1;
  public static final int SAND = 2;
  public static final int WATER = 3;
  public static final int ACID = 4;
  
  //do not add any more fields
  private int[][] grid;
  private SandDisplay display;
  
  public SandLab(int numRows, int numCols)
  {
    String[] names;
    names = new String[5];
    names[EMPTY] = "Empty";
    names[METAL] = "Metal";
    names[SAND] = "Sand";
    names[WATER] = "Water";
    names[ACID] = "Acid";

    display = new SandDisplay("Falling Sand", numRows, numCols, names);
    grid = new int[numRows][numCols]; 
  }
  
  //called when the user clicks on a location using the given tool
  private void locationClicked(int row, int col, int tool)
  {
    grid[row][col] = tool; 
  }

  //copies each element of grid into the display
  public void updateDisplay()
  {
    for (int i= 0; i<grid.length; i++){
      for (int j = 0; j<grid[0].length; j++){
        if (grid[i][j] == EMPTY) {
          display.setColor(i, j, Color.BLACK);
        }
        else if (grid[i][j] == METAL){ //if tool is metal
          display.setColor(i, j, Color.gray);
        }
        else if (grid[i][j] == SAND){ //if tool is metal
          display.setColor(i, j, Color.yellow);
        }
        else if (grid[i][j] == WATER){ //if tool is metal
          display.setColor(i, j, Color.blue);
        }
        else if (grid[i][j] == ACID){ //if tool is metal
          display.setColor(i, j, Color.green);
        }
      }
    }
  }
  public void step()
  {
    int randomRow = (int)(Math.random()*(grid.length));
    int randomCol = (int)(Math.random()*(grid[0].length));
    int randomDirec = (int)(Math.random()*3);

    if (grid[randomRow][randomCol] == SAND && randomRow<grid.length && randomCol<grid[0].length && randomRow<grid.length-1){
      if (grid[randomRow+1][randomCol]== WATER){
        grid[randomRow+1][randomCol] = SAND;
        grid[randomRow][randomCol] = WATER; 
      }
      else{
        grid[randomRow+1][randomCol] = SAND;
        grid[randomRow][randomCol] = EMPTY; 
      }
    }
    else if (grid[randomRow][randomCol] == WATER && randomRow<grid.length && randomCol<grid[0].length && randomRow<grid.length-1 && randomCol<grid[0].length-1 && randomCol>0){
      if (randomDirec == 0){
          grid[randomRow+1][randomCol] = WATER; 
          grid[randomRow][randomCol] = EMPTY; 
      }
      else if (randomDirec == 1){
          grid[randomRow][randomCol-1] = WATER; 
          grid[randomRow][randomCol] = EMPTY; 
      }
      else{
          grid[randomRow][randomCol+1] = WATER; 
          grid[randomRow][randomCol] = EMPTY; 
      }

    }
    if (grid[randomRow][randomCol] == ACID && randomRow<grid.length && randomCol<grid[0].length && randomRow>0){
        grid[randomRow-1][randomCol] = ACID;
        grid[randomRow][randomCol] = EMPTY; 
      }

  }
  
  //do not modify
  public void run()
  {
    while (true)
    {
      for (int i = 0; i < display.getSpeed(); i++)
        step();
      updateDisplay();
      display.repaint();
      display.pause(1);  //wait for redrawing and for mouse
      int[] mouseLoc = display.getMouseLocation();
      if (mouseLoc != null)  //test if mouse clicked
        locationClicked(mouseLoc[0], mouseLoc[1], display.getTool());
    }
  }
}
