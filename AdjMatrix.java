
import java.util.List;
import java.util.Stack;
import java.util.ArrayList;

public class AdjMatrix {
    int v;
    int  matrix[][];
    AdjMatrix(int v){
    this.v=v;
    matrix= new int [v][v];
    }
    void addEdge(int source,int destination, int w){ 
    matrix[source][destination]=w;
    matrix[destination][source]=w;//cmnt here then directed graph
    }
    void printGraph(){
        for (int i =0;i<v;i++){
            //i = row
            System.out.print(i+"is connected to");
            for (int j =0;j<v;j++){
                //j= column
                if(matrix[i][j]!=0){
                System.out.print(j+",");
                }
            }
            System.out.println("");
        }
    }
    List<Integer> getAdjNode(int i){
    List<Integer> list=new ArrayList<>();
    // remaining part to do
    return list;
    }
    void BFS(int s){
        Queues q=new Queues(v);
        boolean[] visited = new boolean[v];
        q.enqueue(s);
        visited[s]=true;
        while(!q.isEmpty()){
            int x=q.dequeue();
            System.out.println(x);
            for(int j=0;j<v;j++){
                //x=row,j=col in matrix
                if(matrix[x][j]!=0&& !visited[j]){
                    q.enqueue(j);
                    visited[j]=true;
                }  
            }
        }
    } 
    void dfs(int s ,boolean visited[]){
        System.out.println(s);
        visited[s]=true;
        for(int j =0;j<v;j++){
            if(matrix[s][j]!=0 && !visited[j]){
                dfs(j,visited);
            }
        }
    }
    
    void depthFirstSearch(int s){
        boolean visited[] = new boolean[v];
        dfs(s,visited);
    }
    
    int dijakstra(int source,int destination){
        int dist[] = new int[v];
        int prevpath[] = new int[v];
        boolean visited[] = new boolean[v];
        
        for(int i = 0;i<v;i++){
            dist[i] = Integer.MAX_VALUE;
            prevpath[i] = -1;
            
        }
        dist[source] = 0;
        for(int i = 0;i<0;i++){
            int minvertex=findMinVertex(dist,visited);
            visited[minvertex]=true;
            //traversing on graph
            for( int j = 0;j<v;j++){
                if(matrix[minvertex][j]!=0 && visited[j]){
                    if(dist[minvertex]+matrix[minvertex][j]<dist[j]){
                        dist[j]=dist[minvertex]+matrix[minvertex][j];
                        prevpath[j]=minvertex;
                        
                    }
                }
            }
        }
       
       Stack<Integer> stk = new Stack<>();
       int crawl = destination;
       stk.push(crawl);
       while(prevpath[crawl]!=-1){
           crawl = prevpath[crawl];
           stk.push(crawl);
       }
       while(!stk.isEmpty()){
           System.out.print(stk.pop()+",");
       }
       return dist[destination];
       
    }
    int findMinVertex(int dist[],boolean[]visited){
        int minvertex = -1;
        for(int i=0;i<v;i++){
            if((minvertex == -1 || dist[i]<dist[minvertex]) && !visited[i]){
                minvertex = i;
            }
        } 
        
        return minvertex;
        
    }
    
    //directed graph
    boolean toposort(){
        int indegree[]=new int[v];
        Queues q= new Queues(v);
        //calculate indegeree
        for(int i =0;i<v;i++){
            for(int j=0;j<v;j++){
                if(matrix[i][j]!=0){
                    indegree[j]++;
                }
            }
        } 
        //adding vertex to queue( having 0 indegree)
        for(int i=0;i<v;i++){
            if(indegree[i]==0){
                q.enqueue(i);
            }
        }
        int cnt=0;
        while(!q.isEmpty()){
            cnt++;
            int x=q.dequeue();
            System.out.println(x);
            for(int j=0;j<v;j++){
                if(matrix[x][j]!=0){
                    indegree[j]--;
                    if(indegree[j]==0){
                        q.enqueue(j);
                    }
                }
            }
            
    
        }
        if(cnt!=v){
            return true;//cycle detected
        }
        return false;
        
    }
    public static void main (String[] args){
    int v = 6;
    AdjMatrix a = new AdjMatrix(v);
    a.addEdge(0,1,2);
    a.addEdge(0,2,5);
    a.addEdge(0,5,20);
    a.addEdge(1,2,10);
    a.addEdge(1,3,10);
    a.addEdge(2,3,3);
    a.addEdge(2,4,5);
    a.addEdge(3,4,10);
    a.addEdge(3,5,5); 
    a.addEdge(4,5,20);
    a.printGraph();
    System.out.println("bfs traversing");
    a.BFS(0);
    System.out.println("dfs traversing");
    a.depthFirstSearch(0);
    System.out.println("printing shortest path & dist");
    System.out.println(a.dijakstra(0, 5));
              
    }   
}
//implement dfs algorithm without recurrsion
//graph in copy