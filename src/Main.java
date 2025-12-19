//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        GraphImplementation<String> graph = new GraphImplementation<>(false);


        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("E");

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "E");


        System.out.println("Graph structure:");
        graph.printGraph();


        System.out.print("\nBredthFirstSearch from A: ");
        graph.breadthFirstSearch("A");


        System.out.print("\nDepthFirstSearch from A: ");
        graph.depthFirstSearch("A");


        System.out.println("\n\nVertex count: " + graph.vertexCount());
        System.out.println("Edge count: " + graph.edgeCount());


        System.out.println("\nContains vertex C: " + graph.containsVertex("C"));
        System.out.println("Contains edge A-B: " + graph.conatinsEdge("A", "B"));


        System.out.println("\nNeighbors of A: " + graph.getNeighbours("A"));



        graph.deleteEdge("A", "B");
        graph.removeVertex("E");

        System.out.println("\nGraph after removals:");
        graph.printGraph();

    }
}