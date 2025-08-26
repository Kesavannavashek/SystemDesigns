import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GeneratePranthesis_II {
    public static void main(String[] args) {
        GeneratePranthesis_II g = new GeneratePranthesis_II();
        System.out.println(g.generateParenthesis(3));
    }
    class State {
        String current;
        int open;
        int close;

        State(String current, int open, int close) {
            this.current = current;
            this.open = open;
            this.close = close;
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        Queue<State> queue = new LinkedList<>();

        queue.add(new State("", 0, 0));

        while (!queue.isEmpty()) {
            State state = queue.poll();

            if (state.open == n && state.close == n) {
                result.add(state.current);
                continue;
            }

            if (state.open < n) {
                queue.add(new State(state.current + "(", state.open + 1, state.close));
            }

            if (state.close < state.open) {
                queue.add(new State(state.current + ")", state.open, state.close + 1));
            }
        }

        return result;
    }
}
