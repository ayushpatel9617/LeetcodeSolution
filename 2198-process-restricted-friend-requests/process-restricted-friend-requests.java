class Solution {

    class DSU{
        int[] parent;
        int[] size;

        public DSU(int n){
            parent = new int[n+1];
            size = new int[n+1];
            for (int i=0; i<=n; i++){
                parent[i]=i;
                size[i]=1;
            }
        }

        public int find(int x){
            if (parent[x]!=x){
                parent[x]=find(parent[x]);
            }
            return parent[x];
        }

        public void union(int x,int y){
            int rx = find(x);
            int ry = find(y);
            if (rx==ry) return;
            if (size[rx]<size[ry]){
                parent[rx]=ry;
                size[ry]+=size[rx];
            }
            else{
                parent[ry]=rx;
                size[rx]+=size[ry];
            }
        }

        public boolean connected(int x,int y){
            return find(x)==find(y);
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        
        boolean[] result = new boolean[requests.length];
        int idx =0;
        
        for (int[] request: requests){
            int u = request[0];
            int v = request[1];
            boolean flag = true;

            for (int[] restriction: restrictions){
                int x = restriction[0];
                int y = restriction[1];
                
                if (dsu.connected(u,x)&&dsu.connected(v,y)||dsu.connected(u,y)&&dsu.connected(v,x)){
                    flag = false;
                }
            }

            if (flag){
                result[idx++]=true;
                dsu.union(u,v);
            }
            else{
                result[idx++]=false;
            }

        }

        return result;
    }
}