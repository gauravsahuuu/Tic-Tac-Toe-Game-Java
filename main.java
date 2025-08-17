import java.util.*;

enum Peice{
    X,O;
}

class Board{
    int size;
    Peice arr[][];
    Board(int size){
        this.size = size;
        arr = new Peice[size][size];
    }
}

class Player{
    int id;
    Peice peice;
    Player(int id,Peice p){
        this.id = id;
        this.peice = p;
    }
}

class Game{

    Deque<Player> players;
    Board board;

    Game(){

        players = new ArrayDeque();

        Player one = new Player(1,Peice.X);
        Player two = new Player(2,Peice.O);

        players.addLast(one);
        players.addLast(two);

        board = new Board(3);

        System.out.println("Player one plays with "+one.peice);
        System.out.println("Player two plays with "+two.peice);

    }

    void startGame(){

        boolean rem = true;

        while(rem){

        for(int i=0;i<board.size;i++){
            for(int j=0;j<board.size;j++){
                System.out.print(board.arr[i][j]+" |");
            }
            System.out.print("\n");
        }
        
        Player p = players.removeFirst();

        System.out.println("Player "+ p.id+" :Please enter position x y");

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        if(x>=board.size || y>=board.size || x<0 || y<0 || board.arr[x][y]!=null){
            System.out.print("enter valid coordinates\n");
            players.addFirst(p);
            continue;
        }

        board.arr[x][y] = p.peice;

        players.addLast(p);

        if(end()){
            rem = false;
        }

        }

    }

    boolean end(){

        boolean yes = true;
        Peice temp = board.arr[0][0];
        for(int i=0;i<=2;i++){
            if(board.arr[0][i]==null || board.arr[0][i]!=temp){
                yes = false;
            }
        }

        if(yes){
            for(Player j:players){
                if(temp==j.peice)
                System.out.println("Player " + j.id +" Won");
            }
            return true;
        }

        yes = true;
        temp = board.arr[1][0];
        for(int i=0;i<=2;i++){
            if(board.arr[1][i]==null || board.arr[1][i]!=temp){
                yes = false;
            }
        }

        if(yes){
            for(Player j:players){
                if(temp==j.peice)
                System.out.println("Player " + j.id +" Won");
            }
            return true;
        }

        yes = true;
        temp = board.arr[2][0];
        for(int i=0;i<=2;i++){
            if(board.arr[2][i]==null || board.arr[2][i]!=temp){
                yes = false;
            }
        }

        if(yes){
          for(Player j:players){
                if(temp==j.peice)
                System.out.println("Player " + j.id +" Won");
            }
            return true;
        }

        yes = true;
        temp = board.arr[0][0];
        for(int i=0;i<=2;i++){
            if(board.arr[i][0]==null || board.arr[i][0]!=temp){
                yes = false;
            }
        }

        if(yes){
           for(Player j:players){
                if(temp==j.peice)
                System.out.println("Player " + j.id +" Won");
            }
            return true;
        }

         yes = true;
        temp = board.arr[0][1];
        for(int i=0;i<=2;i++){
            if(board.arr[i][1]==null || board.arr[i][1]!=temp){
                yes = false;
            }
        }

        if(yes){
            for(Player j:players){
                if(temp==j.peice)
                System.out.println("Player " + j.id +" Won");
            }
            return true;
        }

        yes = true;
        temp = board.arr[0][2];
        for(int i=0;i<=2;i++){
            if(board.arr[i][2]==null || board.arr[i][2]!=temp){
                yes = false;
            }
        }

        if(yes){
           for(Player j:players){
                if(temp==j.peice)
                System.out.println("Player " + j.id +" Won");
            }
            return true;
        }

        yes = true;
        temp = board.arr[0][0];
        for(int i=0;i<=2;i++){
            if(board.arr[i][i]==null || board.arr[i][i]!=temp){
                yes = false;
            }
        }

        if(yes){
            for(Player j:players){
                if(temp==j.peice)
                System.out.println("Player " + j.id +" Won");
            }
            return true;
        }

        //other diagonal

        yes = true;
        temp = board.arr[0][2];
        
        if(board.arr[1][1]==null || board.arr[1][1]!=temp){
            yes = false;
        }

        if(board.arr[2][0]==null || board.arr[2][0]!=temp){
            yes = false;
        }

        if(yes){
            for(Player j:players){
                if(temp==j.peice)
                System.out.println("Player " + j.id +" Won");
            }
            return true;
        }

        yes = false; //remaining or not

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board.arr[i][j]==null)
                    yes = true;
            }
        }

        if(!yes){
            System.out.println("Match Tied, No one Won");
            return true;
        }

        return false;

    }

}

class main{

    public static void main(String args[]){
        Game myGame = new Game();
        myGame.startGame();
    }

}
