import java.util.List;
import java.util.Set;

public interface Graph<T> {
    public void addVertex(T vertex);
    public void removeVertex(T vertex);
    public boolean containsVertex(T vertex);
    public Set<T> getAllVertices();

    public void addEdge(T source,T destination);
    public void deleteEdge(T source,T destination);
    public boolean conatinsEdge(T source,T destination);
    public List<T> getNeighbours(T vertex);

    public void breadthFirstSearch(T start);
    public void depthFirstSearch(T start);

    public int vertexCount();
    public int edgeCount();
    public void printGraph();

}
