package lab;
import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;


class Point {
   int x, y;


   Point(int x, int y) {
       this.x = x;
       this.y = y;
   }
}


public class test {
   static int N = 8;


   // ทิศทางการเคลื่อนที่ 4 ด้าน (บน, ล่าง, ซ้าย, ขวา)
   static int[] dx = { -1, 1, 0, 0 };
   static int[] dy = { 0, 0, -1, 1 };


   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       // แผนที่เขาวงกต (1 = ผนัง, 0 = ทางเดิน)
       int[][] maze = {
               { 1, 1, 1, 1, 1, 1, 1, 1 },
               { 1, 0, 0, 0, 0, 0, 0, 1 },
               { 1, 0, 1, 0, 1, 1, 1, 1 },
               { 1, 0, 1, 0, 0, 0, 0, 1 },
               { 1, 1, 1, 1, 1, 1, 0, 1 },
               { 1, 0, 1, 1, 0, 1, 0, 1 },
               { 1, 0, 0, 0, 0, 1, 0, 1 },
               { 1, 1, 1, 1, 1, 1, 1, 1 }
       };
       System.out.print(" ");
       for (int i = 0; i < 8; i++)
           System.out.print(i);
       System.out.println();


       for (int i = 0; i < 8; i++) {
           System.out.print(i);
           for (int j = 0; j < 8; j++) {
               if (maze[i][j] == 0)
                   System.out.print(" ");
               else
                   System.out.print("#");
           }
           System.out.println();
       }
       int startX, startY;
       while (true) {
           // รับค่าจุดเริ่มต้น
           System.out.print("กรุณากรอกตำแหน่งเริ่มต้น (x y): ");
           startX = sc.nextInt();
           startY = sc.nextInt();
           if (checkWall(maze, startX, startY)) {
               System.out.println("จุดเริ่มต้นอยู่ในผนัง ❌");
           }else {
               break;
           }
       }
       int endX, endY;
       while (true) {
           // รับค่าจุดสิ้นสุด
           System.out.print("กรุณากรอกตำแหน่งสิ้นสุด (x y): ");
           endX = sc.nextInt();
           endY = sc.nextInt();
           if (checkWall(maze, endX, endY)) {
               System.out.println("จุดสิ้นสุดอยู่ในผนัง ❌");
           }else {
               break;
           }
       }
       sc.close();
       // ตรวจสอบว่าเดินถึงหรือไม่
       if (bfs(maze, startY, startX, endX, endY)) {
           System.out.println("สามารถเดินจากจุดเริ่มต้นไปยังจุดสิ้นสุดได้ ✅");
       } else {
           System.out.println("ไม่สามารถเดินไปถึงจุดสิ้นสุดได้ ❌");
       }
   }


   static boolean checkWall(int[][] maze, int x, int y) {
       return maze[x][y] == 1;
   }


   // ใช้ BFS ตรวจสอบเส้นทาง
   static boolean bfs(int[][] maze, int startX, int startY, int endX, int endY) {
       boolean[][] visited = new boolean[N][N];
       Queue<Point> queue = new LinkedList<>();
       queue.add(new Point(startX, startY));
       visited[startX][startY] = true;
       while (!queue.isEmpty()) {
           Point p = queue.poll();
           // ถ้าถึงจุดสิ้นสุด
           if (p.x == endX && p.y == endY) {
               return true;
           }
           // ตรวจสอบเพื่อนบ้าน 4 ทิศ
           for (int i = 0; i < 4; i++) {
               int nx = p.x + dx[i];
               int ny = p.y + dy[i];
               // ตรวจสอบว่าอยู่ในขอบเขต และยังไม่ถูกเยี่ยม และเป็นทางเดิน
               if (nx >= 0 && ny >= 0 && nx < N && ny < N
                       && !visited[nx][ny] && maze[nx][ny] == 0) {
                   visited[nx][ny] = true;
                   queue.add(new Point(nx, ny));
               }
           }
       }
       return false; // ถ้า BFS หมดแล้วยังไม่ถึง
   }
}

