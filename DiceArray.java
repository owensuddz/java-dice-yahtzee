import java.util.Random;

public class DiceArray {
   public static void main(String[] args) {
      Random rand = new Random();

      int[] dice = new int[5];
      int yahtzeeCount = 0;

      for (int i = 0; i < 7776; i++) {

         for (int j = 0; j < 5; j++) {
            dice[j] = rand.nextInt(6) + 1;
            System.out.print(dice[j]);
         }
         System.out.println();

         if (dice[0] == dice[1] && dice[1] == dice[2] &&
               dice[2] == dice[3] && dice[3] == dice[4]) {
            yahtzeeCount = yahtzeeCount + 1;
         }
      }
      System.out.println(yahtzeeCount + " total Yahtzees after 7,776 rolls.");
      System.out.println();

      int[][] grid = new int[5][5];

      for (int r = 0; r < 5; r++) {
         for (int c = 0; c < 5; c++) {
            grid[r][c] = rand.nextInt(6) + 1;
            System.out.print(grid[r][c]);
         }
         System.out.println();
      }

      int rowYahtzees = 0;
      for (int r = 0; r < 5; r++) {
         if (grid[r][0] == grid[r][1] && grid[r][1] == grid[r][2] &&
               grid[r][2] == grid[r][3] && grid[r][3] == grid[r][4]) {
            rowYahtzees = rowYahtzees + 1;
         }
      }

      int colYahtzees = 0;
      for (int c = 0; c < 5; c++) {
         if (grid[0][c] == grid[1][c] && grid[1][c] == grid[2][c] &&
               grid[2][c] == grid[3][c] && grid[3][c] == grid[4][c]) {
            colYahtzees = colYahtzees + 1;
         }
      }

      int diagYahtzees = 0;
      // Top-left to bottom-right
      if (grid[0][0] == grid[1][1] && grid[1][1] == grid[2][2] &&
            grid[2][2] == grid[3][3] && grid[3][3] == grid[4][4]) {
         diagYahtzees = diagYahtzees + 1;
      }
      if (grid[0][4] == grid[1][3] && grid[1][3] == grid[2][2] &&
            grid[2][2] == grid[3][1] && grid[3][1] == grid[4][0]) {
         diagYahtzees = diagYahtzees + 1;
      }

      System.out.println("There are " + rowYahtzees + " row Yahtzees");
      System.out.println("There are " + colYahtzees + " column Yahtzees");
      System.out.println("There are " + diagYahtzees + " diagonal Yahtzees");
   }
}