package graph;

public class directedGraph {
    public int numVertices,numEdge;
    public int[][] matrix = new int[20][20];

    void print(){
        if(numVertices==0){
            System.out.println("Graph is empty");
            return;
        }
        for(int i=1;i<=numVertices;i++){
            for(int j=1;j<=numVertices;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    
    //insert a vertex into the graph
    void insertVertex(int num_incoming_edge,int num_outgoing_edge,int[] incoming,int[] outgoing){
        numVertices++;
        for(int i=1;i<numVertices;i++){
            matrix[i][numVertices]=0;
            matrix[numVertices][i]=0;
        }
        for(int i=1;i<=num_incoming_edge;i++){
            if(incoming[i]>0 && incoming[i]<numVertices){
                matrix[incoming[i]][numVertices]=1;
            }else{
                System.out.println("invalid vertex");
            }
        }

        for(int i=1;i<=num_outgoing_edge;i++){
            if(outgoing[i]>0 && outgoing[i]<numVertices){
                matrix[numVertices][outgoing[i]]=1;
            }else{
                System.out.println("invalid edge");
            }
        }
    }
    //insert an edge in directed graph
    void insertEdge(int s,int d){
        if(s<=numVertices && d<=numVertices && s>=0 && d>=0){
            if(matrix[s][d]==1){
                System.out.println("Already exist path");
                return;
            }
            matrix[s][d]=1;
        }else{
            System.out.println("Invalid Edge");
        }
    }

    //delete vertex in directed graph
    void deleteVertex(int delVertex){
        if(numVertices==0){
            System.out.println("graph is empty");
            return;
        }
        if(numVertices<delVertex || delVertex<=0){
            System.out.println("invalid vertex");
            return;
        }
        int j = delVertex;
        for(int i=j;i<numVertices;i++){
            for(int k=1;k<=numVertices;k++){
                matrix[k][i] = matrix[k+1][i];
            }
        }
        for(int i=j;i<numVertices;i++){
            for(int k=1;k<=numVertices;k++){
                matrix[i][k]=matrix[i+1][k];
            }
        }
        numVertices--;
    }
    void deleteEdge(int s,int d){
        if(s>0 && d>0 && s<=numVertices && d<=numVertices){
            if(matrix[s][d]==0){
                System.out.println("already does not have any path");
                return;
            }
            matrix[s][d]=0;
        }else{
            System.out.println("inavlid Edge");
        }
    }
    public static void main(String[] args) {
        directedGraph g = new directedGraph();
        g.insertVertex(0, 0, new int[20], new int[20]);
        g.insertVertex(0, 0, new int[20], new int[20]);
        g.insertVertex(0, 0, new int[20], new int[20]);

        g.insertEdge(1, 2);
        g.insertEdge(2, 3);
        g.insertEdge(1, 3);

        System.out.println("Original Graph:");
        g.print();


        g.deleteEdge(1, 3);

        System.out.println("\nAfter deleting edge 1 -> 3:");
        g.print();

        g.deleteVertex(2);

        System.out.println("\nAfter deleting vertex 2:");
        g.print();
    }
}
