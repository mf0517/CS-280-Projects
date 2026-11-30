package assignments.algorithms;

import java.util.Set;
import java.util.HashSet;

import assignments.graphs.AdjacencyList;
import assignments.graphs.AdjacencyMatrix;
import assignments.graphs.Edge;


public class GraphRepresentations {
    public static void main(String[] args) {
        // Toy graph: verticies 0-3, edges 0 -> 1, 1 -> 2, 2 -> 0, 2 -> 3
        Set<Integer> V = new HashSet<Integer>();
        for(int i = 0; i < 4; i++)
        {
            V.add(i);
        }

        Set<Edge> E = new HashSet<Edge>();
        E.add(new Edge(0,1));
        E.add(new Edge(1,2));
        E.add(new Edge(2,0));
        E.add(new Edge(2,3));

        AdjacencyList list = new AdjacencyList(V, E);
        AdjacencyMatrix matrix = new AdjacencyMatrix(V, E);
        //converting one to the other
        AdjacencyMatrix matrixFromList = new AdjacencyMatrix(list);
        AdjacencyList listFromMatrix = new AdjacencyList(matrix);


        System.out.println("List:       " + list.getVertices().equals(V) + " "+ list.getEdges().equals(E));
        System.out.println("Matrix:     " + matrix.getVertices().equals(V) + " " + matrix.getEdges().equals(E));
        System.out.println("List -> Matrix  " + matrixFromList.getVertices().equals(V)+ " "+ matrixFromList.getEdges().equals(E));
        System.out.println("Matrix -> List  " + listFromMatrix.getVertices().equals(V) + " " + listFromMatrix.getEdges().equals(E));


    }
}
