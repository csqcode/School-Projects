package graphdemo;

/**
 * A test bed for a weighted digraph abstract data type implementation
 * and implementations of elementary classical graph algorithms that use the
 * ADT
 * @see GraphAPI.java, Graph.java, City.java
 * @author Duncan, Cole Cadarette
 * <pre>
 * usage: GraphDemo <graphFileName>
 * <graphFileName> - a text file containing the description of the graph
 * in DIMACS file format
 * Date: 11/22/2026
 * course: csc 3102
 * programming project 3
 * Instructor: Dr. Duncan
 * </pre>
 */

import java.io.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.concurrent.atomic.AtomicBoolean;

public class GraphDemo
{
   public static final Double INFINITY = Double.POSITIVE_INFINITY;
   public static final Integer NIL = -1;

   public static void main(String[] args) throws GraphException
   {
    /*!SECTION
    TODO
        GraphDemo
        - bfsTraverse call (case 1) - done
        - dfsTraverse call (case 1) - done
        - Transitive closure matrix - done, size - done, edge density - done (case 2)
        - Print connected components (case 3) - done
        - primMST w/ priority queue - done
        - getComponent (use in connected components, method) - done
        - Make sure indexing is correct with primMST and component methods
        
        Graph
        - isEdge | returns boolean if edge exists between a and b - done
        - isPath | returns boolean if path exists between a and b - done
        - countEdges | returns long representing number of edges - done
 */
      if (args.length != 1)
      {
         System.out.println("Usage: GraphDemo <filename>");
         System.exit(1);
      }
      City c1, c2;
      Scanner console;
      int menuReturnValue, i,j;
      Function<City,PrintStream> f = aCity -> System.out.printf("%-2d  %-30s%n",aCity.getKey(),aCity.getLabel().trim());      
      Graph<City> g = readGraph(args[0]);      
      long s = g.getOrder();
      menuReturnValue = -1;
      while (menuReturnValue != 0)
      {
         menuReturnValue = menu();
         switch(menuReturnValue)
         {
            case 1: //post-order depth-first-search traversal of g'
               System.out.println();
               System.out.println("Breadth-First-Search Traversal of the Graph In "+args[0]);
               System.out.println("==========================================================================");
               //invoke the bfsTraverse function
               // Output should be aligned in two-column format as illustrated below:
               // 1     Charlottetown
               // 4     Halifax
               // 2     Edmonton     

               g.bfsTraverse(f);

               System.out.println("==========================================================================");
               System.out.println();
               System.out.println("Depth-First-Search Traversal of the Graph In "+args[0]);
               System.out.println("==========================================================================");
               //invoke the dfsTraverse function
               // Output should be aligned in two-column format as illustrated below:
               // 1     Charlottetown
               // 4     Halifax
               // 2     Edmonton     

               g.dfsTraverse(f);


               System.out.println("==========================================================================");
               System.out.println();
               System.out.println();
               break;
            case 2: //Transitive closure (reachability matrix), size, and edge density of the digraph
               System.out.println();
               System.out.println("Transitive Closure of the Digraph in "+args[0]);
               System.out.println("=========================================================================================");
               //Add code here to generate the 0-1 matrix with column widths of 3 system.out.printf("%3d", val)
               //Diagonal will be 1
               //Use isPath method (Determines if one vertex can reach another thorugh a path)

               for(int q = 0; q < g.getOrder(); q++)
               {
                City from = new City(q+1);
                for(int w = 0; w < g.getOrder();w++)
                {
                    City to = new City(w+1);
                    if(g.isPath(from,to))
                        System.out.printf("%3d", 1);
                    else
                        System.out.printf("%3d", 0);
                    
                }
                System.out.println();
               }

			   
			   //End matrix generation here 
               System.out.println("=========================================================================================");

 			   //Add code to display the size of the graph, and compute and display its edge density:
 			   //Size of the Graph: xxx
               System.out.println("Size of the Graph: " + g.countEdges());

               //Edge Density: xxxxx.xx% (fix?)
               //Use countEdges method
               //case 1: undirected graph - 2|E|/|v|(|V|-1) * 100
               //case 2: directed graph - |E|/|V|(|V|-1)*100
               //Treat all as digraph
               double top = g.countEdges();
               double bottom = g.getOrder() * (g.getOrder()-1);
               System.out.println("Edge Density: %" + (top / bottom) * 100);
                

               //End addition of code here
               System.out.println();
               System.out.println();
               break;			   
            case 3: //Connected Components of G                 
                 System.out.println();
                 System.out.println("Connected Components in "+args[0]);
                 System.out.println();      
                 if (g.getOrder() > 0) 
                 {
                     //Add code here to print the list of cities in each component of the graph.
                     //For example:
                     //*** Component # 1 ***
                     //Baton Rouge
                     //Gonzales
                     //Metaire                   
                     //*** Component # 2 ***
                     //Lafayette
                     //Independence
                     //*** Component # 3 ***
                     //Baker
                     //Eunice
                     //Franklin
                     //--------------------------
                     //Number of Components: 3
                     //Use getComponents method


                     int[] components = new int[(int)g.getOrder()];
                     int num = getComponents(g, components);

                     for(int q = 0; q < num; q++)
                     {
                        System.out.println("*** Component # " + (q + 1) + " ***");
                        for(int w = 0; w < components.length; w++)
                        {
                            if(components[w] == (q+1))
                            {
                                City retrieve = new City(w+1);
                                System.out.println(g.retrieveVertex(retrieve).getLabel());
                            }
                                
                        }
                     }
                     System.out.println("--------------------------");
                     System.out.println("Number of Components: " + num);


                     
					 
					 
                     //End code                  
				 }
                 else
                     System.out.println("The graph has no connected component.");
                 System.out.println();
                 System.out.println();
                 System.out.println();
                 break;                            
            case 4: //primMST;
			   int edgesInMST = 0;
               System.out.printf("Enter the root of the MST: ");
               console = new Scanner(System.in);
               j=console.nextInt();                
               int[] mst = new int[(int)g.getOrder()];
               double totalWt = primMST(g,j,mst);
               String cityNameA,cityNameB;
               System.out.println();
               for (i=1; i<=g.getOrder(); i++)
               {
                   if (mst[i-1] < 1)
                       cityNameA = "NONE";
                   else
				   {
					   edgesInMST++;
                       cityNameA = g.retrieveVertex(new City(mst[i-1])).getLabel().trim();
				   }
                   cityNameB = g.retrieveVertex(new City(i)).getLabel().trim();                       
                   System.out.printf("%d-%s parent[%d] <- %d (%s)%n",i,cityNameB,i,mst[i-1],cityNameA);
               }
               System.out.printf("The weight of the minimum spanning tree/forest is %.2f miles.%n",totalWt);    
               System.out.printf("Spanning Tree Edge Density is %.2f%%.%n%n",100.0*edgesInMST/g.countEdges());
			   break;
            default: ;
         } //end switch
      }//end while
   }//end main

   /**
    * This method reads a text file formatted as described in the project description.
    * @param filename the name of the DIMACS formatted graph file.
    * @return an instance of a graph.
    */
   private static Graph<City> readGraph(String filename)
   {
      try
      {
         Graph<City> newGraph = new Graph();
         try (FileReader reader = new FileReader(filename)) 
         {
            char temp;
            City c1, c2, aCity;
            String tmp;
            int k, m, v1, v2, j, size=0, nEdges=0;
            Integer key, v1Key,v2Key;
            Double weight;
            Scanner in = new Scanner(reader);
            while (in.hasNext())
            {
                tmp = in.next();
                temp = tmp.charAt(0);
                if (temp == 'p')
                {
                    size = in.nextInt();
                    nEdges = in.nextInt();
                }
                else if (temp == 'c')
                {
					in.nextLine();
                }
                else if (temp == 'n')
                {
                    key = in.nextInt();
                    tmp = in.nextLine();
                    aCity = new City(key,tmp);
                    newGraph.insertVertex(aCity); 
                }
                else if (temp == 'e')
                {
                    v1Key = in.nextInt();
                    v2Key = in.nextInt();
                    weight = in.nextDouble();
                    c1 = new City(v1Key);
                    c2 = new City(v2Key);
                    newGraph.insertEdge(c1,c2,weight); 
                }
            }
         }
         return newGraph;
      }
      catch(IOException exception)
      {
            System.out.println("Error processing file: "+exception);
      }
      return null;
   } 

   /**
    * Display the menu interface for the application.
    * @return the menu option selected.
    */  
   private static int menu()
   {
      Scanner console = new Scanner(System.in);
      //int option;
      String option;
      do
      {
         System.out.println("  BASIC WEIGHTED GRAPH APPLICATION   ");
         System.out.println("=======================================================");
         System.out.println("[1] BFS/DFS Traversal of G");
         System.out.println("[2] Transitive Closure of G");
         System.out.println("[3] Connected Components of G");
         System.out.println("[4] Prim’s Minimum Spanning Tree/Forest in G");
         System.out.println("[0] Quit");
         System.out.println("=====================================");
         System.out.printf("Select an option: ");         
         option = console.nextLine().trim();
         try
         {
             int choice = Integer.parseInt(option);
             if (choice < 0 || choice >= 5)
             {
                System.out.println("Invalid option...Try again");
                System.out.println();
             }
             else
                return choice;
         }
         catch(NumberFormatException e)
         {
            System.out.println("Invalid option...Try again");
         }                           
      }while(true);
   }
  
   /**
    * This method generates a minimum spanning tree rooted at a given
    * vertex, root. If no such MST exists, then it generates a minimum
    * spanning forest.
    * @param g a weighted undirected graph
    * @param root root of the minimum spanning tree, when one exists.
    * @param parent the parent implementation of the minimum spanning tree/forest
    * @return the weight of such a tree or forest.
    * @throws GraphException when this graph is empty
    * <pre>
    * {@code
    * If a minimum spanning tree rooted at r is in the graph,
    * the parent implementation of a minimum spanning tree or forest is
    * determined. If no such tree exist, the parent implementation 
    * of an MSF is generated. If the tree is empty, an exception 
    * is generated.
    * }
    * </pre>
    */ 
   private static double  primMST(Graph<City> g, int root, int[] parent) throws GraphException
   {
      //implement this method
      int i;
      if (g.isEmpty())
          throw new GraphException("Empty graph in call to primMST()");
      if (!g.isVertex(new City(root)))
          throw new GraphException("Non-existent root in call to primMST()");
      int numVertices = (int)g.getOrder();
      //distance array
      double[] dist = new double[numVertices];
      //processed array
      boolean[] processed = new boolean[numVertices];
      for (i=0; i< numVertices; i++) 
      {
          dist[i] = INFINITY;
          parent[i] = -1;
      }
      dist[root - 1] = 0;
      //return - total weight of tree
      double totalWeight = 0;
      class Node
      {
          public int parent, id;
          public double key;
          public Node()
          {
              
          }
          public Node(int p, int v, double k)
          {
              parent = p;
              id = v;
              key = k;
              //key is weight of edge connecting to parent
          }           
      }

      Comparator<Node> cmp = (v1, v2) -> 
      {
          double d = v1.key - v2.key;
          if (d < 0)
              return -1;
          if (d > 0)
              return 1;
          d = v1.id - v2.id;
          if (d < 0)
              return -1;
          if (d > 0)
              return 1;
          return 0;           
      };
      //Define an instance of the PriorityQueue class that uses the comparator
      //Then implement the priority-queue-based Prim's MST algorithm
      PriorityQueue<Node> list = new PriorityQueue(cmp);

      Node start = new Node(-1,root,0);
      list.add(start);

      //main prim
      //treat as undirected
      while(!list.isEmpty())
      {
        Node current = list.poll();

        if(!processed[current.id - 1] && current.key == dist[current.id - 1])
        {
            processed[current.id - 1] = true;
            totalWeight += current.key;
            parent[current.id - 1] = current.parent;
            City currentVert = new City(current.id);

            for(int j = 0; j < dist.length; j++)
            {
                City otherVert = new City(j+1);
                if((g.isEdge(currentVert, otherVert))&& processed[j] == false)
                {
                    double edge = g.retrieveEdge(currentVert, otherVert);
                    
                    if(edge < dist[j])
                    {
                        dist[j] = edge;
                        parent[j] = current.id;
                        Node addition = new Node(current.id, j+1, edge);
                        list.add(addition);
                    }
                }
                //consider undirected
                else if((g.isEdge(otherVert, currentVert))&& processed[j] == false)
                {
                    double edge = g.retrieveEdge(otherVert, currentVert);
                    
                    if(edge < dist[j])
                    {
                        dist[j] = edge;
                        parent[j] = current.id;
                        Node addition = new Node(current.id, j+1, edge);
                        list.add(addition);
                    }
                }
            }

        }

        //Check for forest/disconnected vertices
        if(list.isEmpty())
        {
            for(int w = 0; w < processed.length; w++)
            {
                if(processed[w] == false)
                {
                    dist[w] = 0;
                    parent[w] = -1;
                    Node newRoot = new Node(-1, w + 1, 0);
                    list.add(newRoot);
                    break;
                }
            }
        }

      }

     
      return totalWeight;                 
   }         
   
   /**
    * Generates the connected components of this graph
    * @param g a graph of city objects
    * @param components an associative array of city
    * key to component number: if components[i] = k, then
    * city i+1 is in component k.
    * @return the number of components in this graph
    * @throws GraphException 
    */
   private static int getComponents(Graph<City> g, int components[]) throws GraphException
   {
      //Implement this method
      //Use isEdge method
      //components[0] = 1 - city 1 belongs to component 1
      //make sure graphs are actually accessed at retrieveVertex(j+1)

        Queue<City> checkCity = new LinkedList<>();
        int componentNum = 0;

        //add to queue
        for(int i = 0; i < g.getOrder(); i++)
        {
            if(components[i] == 0)
            {
                componentNum++;
                City retrieve = new City(i + 1);
                checkCity.add(retrieve);
                components[i] = componentNum;
                while(!checkCity.isEmpty())             
                {
                    City current = checkCity.poll();
                    for(int j = 0; j < g.getOrder(); j++)
                    {
                        City retrieve2 = new City(j + 1);
                        if(components[j] == 0 && (g.isEdge(current, retrieve2) || g.isEdge(retrieve2, current)))
                        {
                            components[j] = componentNum;
                            
                            checkCity.add(retrieve2);
                        }
                    }
                    
                }
            }
        }

	  
      return componentNum;
   }
}

