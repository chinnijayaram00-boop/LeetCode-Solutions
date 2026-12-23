class Solution {
    public ArrayList<ArrayList<Integer>> matToAdj(int[][] mat) {
        int n = mat.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1) {
                    adj.get(i).add(j);
                }
            }
        }
       return adj; 
    }
}