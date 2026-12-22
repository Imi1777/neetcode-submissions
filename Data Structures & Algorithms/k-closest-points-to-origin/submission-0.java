class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
                   
        Arrays.sort(points, (a,b) ->{
     int distanceA = a[0] * a[0]  + a[1] * a[1];
     int distanceB = b[0] * b[0] + b[1] * b[1];
     return distanceA - distanceB;
        });

        int [][] results = new int[k][2];
        for(int j = 0; j < k; j++){
          results[j] = points[j];
        }
    
     return results;
  
    }
}
