class Solution {
    
    public int flipLights(int n, int p) {
        // possible status after pressing some buttons `p` times
        // n <= 1000 
        // I can have a final mast that tells me what is final position.
        HashSet<String> finalState = new HashSet<>(); 
        for(int mask = 0; mask < 16; mask++) {
            int cnt = Integer.bitCount(mask); 
            if(cnt <= p &&  (p - cnt) % 2 == 0) {
                // valid... Now we apply to the bulbs 
                StringBuilder str = new StringBuilder(); 
                for(int j = 1; j <= Math.min(n, 6); j++) {
                    // what is state of this b1 
                    int state = 1; // on 
                    if((mask & 1) != 0 ) state ^= 1; // b1 button 
                    if((mask & 2) != 0 && j % 2 == 0) state ^= 1; // b2 button 
                    if((mask & 4) != 0 && j % 2 != 0) state ^= 1; // b3 button 
                    if((mask & 8) != 0 && j % 3 == 1) state ^= 1; // b4 button  

                    str.append(state); 
                }
                finalState.add(String.valueOf(str)); 
            }
        }
        return finalState.size(); 
    }
}

// b1 -> flip all
// b2 -> flip even 
// b3 -> flip odd 
// b4 -> flip j = 3k + 1 

// x1b1 + x2b2 + x3b3 + x4b4 = State 
// x1 + x2 + x3 + x4 = p 

// Now pressing a button 2 times cancells it's effect so for each x1, x2 ... either 0 or 1

// means we have total 2^4 combinations = 16. 