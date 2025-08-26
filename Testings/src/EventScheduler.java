import java.util.*;

public class EventScheduler {

    public static void main(String[] args) {
        int[] arr = {30, 45, 30, 60, 60, 45, 30, 50, 5, 45, 30, 5, 45, 60, 60, 60, 40, 60};
        int total = 180;
        Arrays.sort(arr);
        boolean[] visited = new boolean[arr.length];
        Set<List<Integer>> uniqueCombos = new HashSet<>();

        recursion(arr, total, 0, visited, uniqueCombos);

        for (List<Integer> combo : uniqueCombos) {
            for (int time : combo) {
                System.out.print(time + " ");
            }
            System.out.println();
        }

        System.out.println("Unique combinations: " + uniqueCombos.size());
    }

    private static void recursion(int[] arr, int total, int current, boolean[] visited, Set<List<Integer>> uniqueCombos) {
        if (current > total) return;

        if (current == total) {
            List<Integer> currentCombo = new ArrayList<>();
            for (int i = 0; i < visited.length; i++) {
                if (visited[i]) {
                    currentCombo.add(arr[i]);
                }
            }
            Collections.sort(currentCombo); // ensure duplicate value sets match
            uniqueCombos.add(currentCombo);
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            if (!visited[i]) {
                visited[i] = true;
                recursion(arr, total, current + arr[i], visited, uniqueCombos);
                visited[i] = false;
            }
        }
    }
}
