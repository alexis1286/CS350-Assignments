package edu.odu.cs.cs350;

import java.awt.geom.Point2D;

/**
 * A line segment in the 2-D plane.
 * 
 * This is a stub that we would typically create for a class still to be
 * written, serving as a placeholder while the unit tests are being designed.
 * The function bodies are empty, except for just enough code
 * (typically "return" statements) to allow the code to compile without
 * error.
 *  
 * @author zeil
 *
 */
class LineSegment implements Cloneable {
	

	/**
	 * Create a line segment bounded by two points.
	 * @param p1  one endpoint
	 * @param p2  another endpoint
	 * 
	 * @precondition: !p1.equals(p2)
	 */
	public LineSegment (Point2D.Double p1, Point2D.Double p2)
	{
	    // TODO
		this.setP1(p1);
		this.setP2(p2);
	}

	/**
	 * Get the first endpoint defining a line segment.
	 * 
	 * @return one endpoint of the line segment
	 */
	public Point2D.Double getP1() {
        // TODO
       // return new Point2D.Double(1.0, 0.0);
		return p1;
	}

	/**
	 * Change the first endpoint defining a line segment.
	 * 
	 * @param p1 new endpoint of the line segment
	 */
	public void setP1(Point2D.Double p1) {
        // TODO
		setP1(p1);
	}

	/**
	 * Get the second endpoint defining a line segment.
	 * 
	 * @return an endpoint of the line segment
	 */
	public Point2D.Double getP2() {
        // TODO
		//return new Point2D.Double(0.0, 1.0);
		return p2;
	}

	/**
	 * Change the second endpoint defining a line segment.
	 * 
	 * @param p2 new endpoint of the line segment
	 */
	public void setP2(Point2D.Double p2) {
	       // TODO
	}

	
	
	/**
	 * Determine if two line segments intersect.
	 * @param ls a line segment
	 * @return true iff the segments intersect at a common point between their
	 *       respective pairs of endpoints.
	 */
	public boolean intersects (LineSegment ls) {
        // TODO
		Point2D.Double p = intersection(ls);
		
		
	    return true;
	}
	
	
	/**
	 * Create a string describing this line segment, identifying the two
	 * endpoints. 
	 * 
	 * @return string representation of this line.
	 */
	public String toString()
	{
        // TODO
		
		return "";
	  //  return "" + p1 + " " ;
	}

	/**
	 * Solve this segment for y. 
	 * @param x  An x value.
	 * @return The value of y such that (x,y) is a point on this segment. If there
	 *         is no unique such y value (because the line is vertical),
	 *         return NaN or if any such point (x,y) would lie outside the
	 *         two endpoints;
	 */
	double y(double x)
	{
        // TODO
		int r;
		if (r < 0 || r > 1)
		{
			final double y = start.getY + r;
			return 0.0;
		}
	    
	}

	/**
	 * Solve this segment for x. 
	 * @param y  An y value.
	 * @return The value of x such that (x,y) is a point on this segment. If there
	 *         is no unique such x value (because the line is horizontal),
	 *         return NaN.
	 */
	double x(double y)
	{
        // TODO
	    return 0.0;
	}


	/**
	 * Return the intersection of two segments
	 * @param ls a line segment
	 * @return intersection point between two segments
	 * @throws ArithmeticException if the lines are parallel or 
	 *       any intersection would lie outside the bounds of one
	 *       or both segments.  
	 */
	Point2D.Double intersection (LineSegment ls) throws ArithmeticException
	{
        // TODO
		
	    return new Point2D.Double(0.0, 0.0);
	}



	/**
	 * Compute the distance of a point from this line segment.
	 * If the orthogonal projection of this point onto the line passing
	 * through this segment lies outside the endpoints, return the distance to
	 * the closer endpoint.
	 * 
	 * @param p  A point
	 * @return distance of that point from this line
	 */
	double distance (Point2D.Double p)
	{
        // TODO
		//if(p > )
	    return 1.0;
	}
	
	
	public boolean equals(Object obj) {
        // TODO
//		if(obj instanceof Line) {
	//		Line line2 = (Line)obj;
	//		return line2.p1  == p1 && line2.p2 == p2;
		//}
		 return false;
	 
	}
	

	/**
	 * Create a deep copy of this segment.
	 */
	public Object clone() {
        // TODO
	//	LineSegment result = new LineSegment();
		
	    return this;
	}

}
