import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeSet;

class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        // Keeps track of the currently available servers
        TreeSet<Integer> available = new TreeSet<>();
        for (int i = 0; i < k; i++) {
            available.add(i);
        }
        
        // Min-heap to keep track of busy servers. Stores arrays of {endTime, serverId}
        PriorityQueue<int[]> busy = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int[] requestsHandled = new int[k];
        
        for (int i = 0; i < arrival.length; i++) {
            int t = arrival[i];
            
            // Free up servers that have completed their requests by time 't'
            while (!busy.isEmpty() && busy.peek()[0] <= t) {
                available.add(busy.poll()[1]);
            }
            
            // If no servers are available, the request is dropped
            if (available.isEmpty()) {
                continue;
            }
            
            // Find the next available server starting from i % k
            Integer serverId = available.ceiling(i % k);
            
            // If no server is available from i % k to k - 1, wrap around to the beginning
            if (serverId == null) {
                serverId = available.first();
            }
            
            // Assign the request to the chosen server
            available.remove(serverId);
            busy.offer(new int[]{t + load[i], serverId});
            requestsHandled[serverId]++;
        }
        
        // Find the maximum number of requests handled by any single server
        int maxRequests = 0;
        for (int count : requestsHandled) {
            maxRequests = Math.max(maxRequests, count);
        }
        
        // Collect all servers that handled the maximum number of requests
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            if (requestsHandled[i] == maxRequests) {
                result.add(i);
            }
        }
        
        return result;
    }
}
