class Solution {
    public boolean isRobotBounded(String instructions) {
        
        int x =0;
        int y =0;
        int dir = 0;
        // think dir = 0 (north) , 1 (east),2(south),3(west)

        for(int i =0;i<instructions.length();i++){

            char ch = instructions.charAt(i);

            if(ch == 'G'){

                if(dir == 0){
                    y++;
                }
                else if(dir == 1){
                    x++;
                }
                else if(dir == 2){
                    y--;
                }
                else{
                    x--;
                }
            }

            if(ch == 'L'){
                dir = (dir + 1) % 4;
            }

            if(ch == 'R'){
                dir = (dir + 3) % 4;
            }
        }

         return (x == 0 && y == 0) || dir != 0;
    }
}


// Assume directions:
// dir	Direction
// 0	North
// 1	East
// 2	South
// 3	West