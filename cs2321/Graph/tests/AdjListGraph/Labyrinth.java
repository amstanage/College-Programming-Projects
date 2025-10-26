

import java.io.*;
import java.util.Scanner;
import java.util.Iterator;

import cs2321.*;

import net.datastructures.*;

/* CS2321 Project: The Labyrinth
 * 
 * 
 * Part A: Use the main method in this class for testing purposes.
 *         Do NOT change the setupLabyrinth function, except for
 *         uncommenting the graph implementation that you have chosen.
 *         
 * Part B: Implement the dfsPath, bfsPath, shortestPath, and
 *         totalPathDistance functions below.
 *         
 
 */
public class Labyrinth
{
    public static final int WALL = 1;
    public static final String PARSE_CHARACTER = ",";
    private static final int INFINITE= Integer.MAX_VALUE;

    private Graph<RoomCoordinate, Walkway> mGraph;
    private int mWidth = -1;
    private int mHeight = -1;
    
    private AdjListGraph<RoomCoordinate, Walkway> myGraph;
    
     public Labyrinth( String aFileName )
    {
        mGraph = setupLabyrinth( aFileName );
        myGraph = (AdjListGraph)mGraph;
    }

    /*
     * Width of the labyrinth (# of squares, not pixels)
     */
    public int getWidth()
    {
        return mWidth;
    }

    /*
     * Height of the labyrinth (# of squares, not pixels)
     */
    public int getHeight()
    {
        return mHeight;
    }

    public Graph<RoomCoordinate, Walkway> setupLabyrinth( String aFileName )
    {
        Scanner lFile = null;
        try
        {
            lFile = new Scanner( new File( aFileName ) );
            lFile.useDelimiter( ",\n" );
        }
        catch ( FileNotFoundException eException )
        {
            System.out.println( eException.getMessage() );
            eException.printStackTrace();
            System.exit( -1 );
        }

        Graph<RoomCoordinate, Walkway> lGraph = new AdjListGraph<RoomCoordinate, Walkway>();

        try
        {
            int lXSize = 0;
            int lYSize = 0;
            if ( lFile.hasNext() )
            {
                String[] lDimensions = lFile.nextLine().split( PARSE_CHARACTER );
                lXSize = Integer.parseInt( lDimensions[0] );
                lYSize = Integer.parseInt( lDimensions[1] );
            }

            mWidth = lXSize;
            mHeight = lYSize;

            /* Create all the room coordinates */
            Vertex<?>[][] lVertices = new Vertex<?>[lXSize][lYSize];
            for ( int lYIndex = 0; lYIndex < lYSize; lYIndex++ )
            {
                for ( int lXIndex = 0; lXIndex < lXSize; lXIndex++ )
                {
                    RoomCoordinate lNextRoomCoordinate = new RoomCoordinate(
                            lXIndex, lYIndex );
                    Vertex<RoomCoordinate> lNextRoom = lGraph
                            .insertVertex( lNextRoomCoordinate );

                    
                    lVertices[lXIndex][lYIndex] = lNextRoom;
                }
            }

            for ( int lYIndex = 0; lYIndex < lYSize; lYIndex++ )
            {               
                String[] lWalls = lFile.nextLine().split( PARSE_CHARACTER );
                for ( int lXIndex = 0; lXIndex < lXSize; lXIndex++ )
                {
                    if ( Integer.parseInt( lWalls[lXIndex] ) != WALL )
                    {
                        Vertex<RoomCoordinate> lVertex1 = ( Vertex<RoomCoordinate> )lVertices[lXIndex][lYIndex];
                        Vertex<RoomCoordinate> lVertex2 = ( Vertex<RoomCoordinate> )lVertices[lXIndex][lYIndex - 1];

//                        Walkway lNewWalkway = new Walkway( lVertex1.getElement()
//                                .toString() + lVertex2.getElement().toString(), 1 );
                        Walkway lNewWalkway = new Walkway( lVertex1.getElement().toString() +
                                lVertex2.getElement().toString(),
                                Integer.parseInt( lWalls[lXIndex] ) );
                        
                        lGraph.insertEdge( lVertex1, lVertex2, lNewWalkway );
                    }
                }
            }

            for ( int lYIndex = 0; lYIndex < lYSize; lYIndex++ )
            {
                String[] lWalls = lFile.nextLine().split( PARSE_CHARACTER );
                for ( int lXIndex = 0; lXIndex < lXSize; lXIndex++ )
                {
                    if ( Integer.parseInt( lWalls[lXIndex] ) != WALL )
                    {
                        Vertex<RoomCoordinate> lVertex1 = ( Vertex<RoomCoordinate> )lVertices[lXIndex][lYIndex];
                        Vertex<RoomCoordinate> lVertex2 = ( Vertex<RoomCoordinate> )lVertices[lXIndex - 1][lYIndex];

//                        Walkway lNewWalkway = new Walkway( lVertex1.getElement()
//                                .toString() + lVertex2.getElement().toString(), 1 );
                        Walkway lNewWalkway = new Walkway( lVertex1.getElement().toString() +
                                lVertex2.getElement().toString(),
                                Integer.parseInt( lWalls[lXIndex] ) );
                        
                        lGraph.insertEdge( lVertex1, lVertex2, lNewWalkway );
                    }
                }
            }
        }
        catch ( Exception eException )
        {
            System.out.println( eException.getMessage() );
            eException.printStackTrace();
            System.exit( -1 );
        }

        return lGraph;
    }
}
