package OOPS;

public class MultipleInheritence {
  public static void main(String[] args) {
    Queen q = new Queen();
    q.moves();
  }
}
// 1. example : related to chess
interface ChessPlayer{
  void moves();
}

class Queen implements ChessPlayer {
  public void moves(){
    System.out.println("up,down,left,right,diagonal(In all 4 direction)");
  }
}

class Rook implements ChessPlayer {
  public void moves(){
    System.out.println("up,down,left,right");
  }
}

class King implements ChessPlayer {
  public void moves(){
    System.out.println("up,down,left,right,diagonal  -- (by 1 steps)");
  }
}

// 2. Example bear
interface carnivore{
  void eatMeats();
}
interface harbivore{
  void eatPlats();
}
class Bear implements harbivore, carnivore{
  public void eatMeats(){
    System.out.println("Bear can eat meats");
  }
  public void eatPlats(){
    System.out.println("Bear eat plants");
  }
}