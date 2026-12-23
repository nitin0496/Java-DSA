package Graphs;
import java.util.*;

public class Leetcode797 {

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

        List<List<Integer>> ans = new ArrayList<>();

        List<Integer> temp = new ArrayList<>();

        boolean[] visited = new boolean[graph.length];

        dfs(0, graph.length - 1, graph, visited, temp, ans);

        return ans;
    }

    public void dfs(int curr, int target, int[][] graph,
                    boolean[] visited, List<Integer> temp,
                    List<List<Integer>> ans) {

        visited[curr] = true;
        temp.add(curr);

        if(curr == target) {
            ans.add(new ArrayList<>(temp));
        }
        else {

            for(int i = 0; i < graph[curr].length; i++) {

                int neighbor = graph[curr][i];

                if(!visited[neighbor]) {
                    dfs(neighbor, target, graph, visited, temp, ans);
                }
            }
        }

        temp.remove(temp.size() - 1);
        visited[curr] = false;
    }
}
