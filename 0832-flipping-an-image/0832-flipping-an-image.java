class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0; i<image.length; i++){
            for(int j=0; j<(image[i].length+1)/2; j++){
                int temp=image[i][j] ^ 1;
                image[i][j]=image[i][image[i].length-1-j] ^ 1;
                image[i][image[i].length-1-j]=temp;
                // i=0 last=3 last-1-i  0-->2
                // i=1 last=3 last-1-i  1-->1
            }
        }
        return image;
    }
}