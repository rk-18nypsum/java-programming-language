package OOPs;

public class INterFace {
    public static void main(String[] args) {
        
    }
    interface ChessPlayer{
        void moves(); //abstract as we dont describes

    }
    class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("queen moves in all directions");
    }
    class Rook implements ChessPlayer{
        public void moves(){
            System.out.println("rook moves in straight line");
        }
        class King implements ChessPlayer{
            public void moves(){
                System.out.println("king moves one step in any direction");
            }
        }
}

    
}
}
