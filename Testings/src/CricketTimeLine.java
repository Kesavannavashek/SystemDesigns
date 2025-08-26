public class CricketTimeLine {
    public static void main(String[] args) {
        String s = "1.2W4N1.6";
        trackTimeline(s);
    }

    public static void trackTimeline(String s){
        if(s.isEmpty())return;
        int player1 = 0;
        int player2 = 0;
        int extras = 0;
        boolean isPlayer1 = true;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int run = ch -'0';
                if(isPlayer1){
                    player1 += run;
                }else {
                    player2 += run;
                }
                if((run & 1) == 1) isPlayer1 = !isPlayer1;
            }
            else if(ch == 'W' || ch == 'N') extras += 1;
        }
        System.out.println("Player 1 : "+player1);
        System.out.println("Player 2 : "+player2);
        System.out.println("Extras : "+extras);
    }
}
