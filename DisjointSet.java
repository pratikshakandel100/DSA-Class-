public class DisjointSet {
    int vertices;
    int parent[];
    int size[];
 
    DisjointSet(int vertices) {
        this.vertices = vertices;
        parent = new int[vertices];
        size = new int[vertices];
        for (int i = 0; i < vertices; i++) {
            parent[i] = -1; // each vertex is its own parent initially
 
        }
    }
 
    void detectedCycle(int u, int v) {
        int uabsroot = find(u); // find the root of the source vertex
        int vabsroot = find(v); // find the root of the destination vertex
        if (uabsroot == vabsroot) {
            System.out.println("cycle detected between " + u + " and " + v);
        }
        union(uabsroot, vabsroot); // union the two sets
    }
 
    int find(int u){
        if(parent[u]==-1){
            return u;
        }
        parent[u] = find(parent[u]); // path compression
        return parent[u];
    }
 
    void union(int uabsroot, int vabsroot){
        if(size[uabsroot]>size[vabsroot]){
            parent[vabsroot] = uabsroot; // make uabsroot the parent of vabsroot
        } else if(size[uabsroot]<size[vabsroot]) {
            parent[uabsroot] = vabsroot; // make vabsroot the parent of uabsroot
           
        } else {
            parent[vabsroot] = uabsroot; // make uabsroot the parent of
            size[uabsroot]++; // update the size of the new root
   
                }
            }
 
            public static void main(String[] args) {
                DisjointSet d=new DisjointSet(4);
                d.detectedCycle(0, 1);
                d.detectedCycle(1, 2);
                d.detectedCycle(2, 3);
                d.detectedCycle(3, 0);
            }
        }
