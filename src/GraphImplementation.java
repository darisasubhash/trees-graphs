import java.util.*;

public class GraphImplementation<T> implements Graph<T> {



    private Map<T, List<T>> adjacent = new HashMap<>();
    private boolean directed;

    public GraphImplementation(boolean directed) {
        this.directed = directed;
    }


    @Override
    public void addVertex(T vertex) {
        adjacent.putIfAbsent(vertex, new ArrayList<>());
    }


    @Override
    public void removeVertex(T vertex) {
        adjacent.remove(vertex);
        for(List<T> neighbours:adjacent.values()){
            neighbours.remove(vertex);
        }

    }

    @Override
    public boolean containsVertex(T vertex) {
        return adjacent.containsKey(vertex);
    }

    @Override
    public Set<T> getAllVertices() {
        return adjacent.keySet();
    }

    @Override
    public void addEdge(T source, T destination) {
        addVertex(source);
        addVertex(destination);
        adjacent.get(source).add(destination);
        if(!directed){
            adjacent.get(destination).add(source);
        }

    }

    @Override
    public void deleteEdge(T source, T destination) {
        if(adjacent.containsKey(source)){
            adjacent.get(source).remove(destination);
        }
        if(!directed && adjacent.containsKey(destination)){
            adjacent.get(destination).remove(source);
        }

    }

    @Override
    public boolean conatinsEdge(T source, T destination) {
        return adjacent.containsKey(source) && adjacent.get(source).contains(destination);
    }

    @Override
    public List<T> getNeighbours(T vertex) {
        return List.of();
    }

    @Override
    public void breadthFirstSearch(T start) {

        Set<T> visited=new HashSet<>();
        Queue<T> queue =new LinkedList<>();
        visited.add(start);
        queue.add(start);

        while(!queue.isEmpty()){
            T node=queue.poll();
            System.out.println(node+" ");
            for(T value:adjacent.get(node)){
                if(!visited.contains(value)){
                    visited.add(value);
                    queue.add(value);
                }
            }
        }

    }

    @Override
    public void depthFirstSearch(T start) {
        Set<T> visited=new HashSet<>();
        depthFirstSearchHelper(start,visited);
    }

    private void depthFirstSearchHelper(T node, Set<T> visited) {
        visited.add(node);
        System.out.println(node+" ");
        for(T value:adjacent.get(node)){
            if(!visited.contains(value)){
                depthFirstSearchHelper(value,visited);
            }
        }
    }


    @Override
    public int vertexCount() {
        return adjacent.size();
    }

    @Override
    public int edgeCount() {
        int count=0;
        for(List<T> list:adjacent.values()){
            count=count+list.size();
        }
        return directed ? count : count/2;
    }
    @Override
    public void printGraph() {
        for (T value : adjacent.keySet()) {
            System.out.println(value + " -> " + adjacent.get(value));
        }
    }
}
