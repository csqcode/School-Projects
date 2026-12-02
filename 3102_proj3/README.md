## Summary
This program uses a graph data type to perform algorithms on a weighted graph represented in a file.

## How to Run
This program takes one argument: a file
- Must be a .wdg (directed) or .wug (undirected)
- Must follow the DIMACS network flow format
  - c comment content
  - p NODES EDGES (Number of Nodes/Edges)
  - n ID LABEL (Node Descriptor)
  - e SRC DST WEIGHT (Source, Destination, and Weight of edge)

Once ran, the program will present a menu requiring user input. Enter the respective integer to see the following:
  1. Prints a Breadth-First and Depth-First traversal of the graph
  2. Prints a Transitive Closure Matrix of the graph
  3. Prints the connected components of the graph
  4. Prints a Prim MST / Minimum Spanning Forest of the graph
  0. Quit



## File Breakdown
| File | Function |
| --- | --- |
| GraphDemo | Contains the main method of the program. Parses the graph file into a graph object. Contains the menu & all algorithms available to select.|
| Graph | Creates the graph class and all associated methods |
| GraphAPI | API for the graph class |
| City | Creates the city class. Objects in the GraphDemo graph are members of the city class |
| Graph Files | wdg and wug files are graph representations written in DIMACS format. pdf files are visual representations of the graphs for better user understanding.|
