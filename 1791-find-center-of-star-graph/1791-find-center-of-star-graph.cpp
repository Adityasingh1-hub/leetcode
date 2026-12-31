class Solution {
public:
int common;
    int findCenter(vector<vector<int>>& edges) {
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                if (edges[0][i] == edges[1][j]){
                   common = edges[0][i];
                  return common ;
                }
                
            }
        }

       return -1;
    }   
};