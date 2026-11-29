class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        // Initially, everyone is their own parent (individual components)
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        
        boolean[] result = new boolean[requests.length];
        
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            
            int rootU = find(parent, u);
            int rootV = find(parent, v);
            
            // If they are already in the same friend group, request is successful
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }
            
            boolean canBeFriends = true;
            // Check all restrictions to see if merging rootU and rootV violates any
            for (int[] restriction : restrictions) {
                int x = restriction[0];
                int y = restriction[1];
                
                int rootX = find(parent, x);
                int rootY = find(parent, y);
                
                // If the components of u and v match the components of a restricted pair
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    canBeFriends = false;
                    break;
                }
            }
            
            // If no restrictions are violated, process the request
            if (canBeFriends) {
                result[i] = true;
                parent[rootU] = rootV; // Union the two groups
            } else {
                result[i] = false;
            }
        }
        
        return result;
    }
    
    // Find with path compression
    private int find(int[] parent, int i) {
        if (parent[i] == i) {
            return i;
        }
        // Compress the path to make future lookups O(1)
        return parent[i] = find(parent, parent[i]); 
    }
}
