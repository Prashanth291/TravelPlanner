import java.util.*;
public class app{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Nodes:");
        int n = sc.nextInt();
        System.out.print("Enter Number of Edges:");
        int elen = sc.nextInt();
        // int[][] edges = new int[elen][4];
        List<Edge> edges = new ArrayList<>();
        for(int i=0;i<elen;i++)
        {
            int u  =sc.nextInt(), v = sc.nextInt(), w = sc.nextInt();
            double factor = sc.nextDouble();
            edges.add(new Edge(u,v,w,factor));
        }

        List<List<Pair>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++) adj.add(new ArrayList<>());
        for(Edge edge:edges)
        {
            adj.get(edge.u).add(new Pair(edge.v,(double)((1+edge.factor)*edge.w)));
            adj.get(edge.v).add(new Pair(edge.u,(double)((1+edge.factor)*edge.w)));
        }

        double[] dist = new double[n+1];
        Arrays.fill(dist,Double.MAX_VALUE);

        int[] parent = new int[n+1];
        for(int i=0;i<=n;i++) parent[i] = i;

        System.out.print("Enter Your Start POint:");
        int src = sc.nextInt();
        System.out.print("Enter Your Destination:");
        int dest = sc.nextInt();
        

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->Double.compare(a.cost,b.cost));
        pq.offer(new Pair(src,0.0));
        dist[src] = 0;
        while(!pq.isEmpty())
        {
            Pair curr = pq.poll();
            int node = curr.v;
            double cost = curr.cost;
            for(Pair p:adj.get(node))
            {
                int adjNode = p.v;
                double nextMove = p.cost;
                if(cost+nextMove<dist[adjNode])
                {
                    dist[adjNode] = cost+nextMove;
                    parent[adjNode] = node;
                    pq.offer(new Pair(adjNode,dist[adjNode]));
                }
            }
        }  

        if(dist[dest] == Double.MAX_VALUE)
        {
            System.out.println("NO Path Exist to Reach Destination");
        }
        else{
            System.out.println("Minimum Travelling time:"+dist[dest]);
            Stack<Integer> optimalPath = new Stack<>();
            printPath(parent,dest,optimalPath);
            while(!optimalPath.isEmpty())
            {
                System.out.print(optimalPath.pop());
                System.out.print(!optimalPath.isEmpty() ? "->" : "");
            }
        }


    }
    public static void printPath(int[] parent,int dest,Stack<Integer> optimalPath)
    {
        optimalPath.push(dest);
        if(parent[dest] == dest) return;
        
        printPath(parent,parent[dest],optimalPath);
    }
}


class Edge{
    int u,v,w;
    double factor;
    public Edge(int u,int v,int w,double factor)
    {
        this.u = u;
        this.v = v;
        this.w = w;
        this.factor = factor;
    }
}

class Pair{
    int v;
    double cost;
    public Pair(int v,double cost)
    {
        this.v = v;
        this.cost = cost;
    }
}