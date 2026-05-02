package edu.odu.cs.cs350;

import static org.junit.jupiter.api.Assertions.*;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.geom.Point2D;

public class TestLineSegment {
	 private int p1;
	 private int p2;
	//LineSegment lm = new LineSegment();
    // TODO  Any data members that you want to share among different tests	
	
  /**
   * @throws java.lang.Exception
   */
  @BeforeEach
  public void setUp() throws Exception {
	  //TODO Any initialization of those shared data members
	 // lm = new LineSegment;
  }
  
  @Test
  public final void testSetP1() {
	//LineSegment l1 = new LineSegment(p1, p2);
	Point2D.Double p1 = null;
	Point2D.Double p2 = null;
	LineSegment l1 = new LineSegment (p1,p2);
	//assertEquals(l1.setP1(p1), null);
	//assertThat(l1.getP1(p1));
	//intersects ls = new intersects(p1,p2);       
	//if (p1 = p2) {
	//	assertFalse();
//	}
	
	
	
	  
	  
  }
  @Test
  public void testSetP2() {
	
	  
	  
  }
  
  @Test 
  public void testLineSegment() { 
	
		LineSegment ls = new LineSegment(null, null);
		 assertEquals(p1,p2);
  }
  
  
  @Test 
  public void testClone() { 
	  LineSegment ls0 = new LineSegment(null, null);
	  
	  LineSegment ls = (LineSegment)ls0.clone();
	  //for( in 1 =0 i <)
	//  assertThat(ls.getP1(), is(setP1()));
	  assertThat (ls.toString(), is(ls0.toString()));
	  assertThat(ls, equalTo(ls0));
	 //LineSegment l2 = new LineSegment(p1, p2);
	// for(int i =0; i < )
	 
	  
	  
	  
  }
  
  @Test
	 public void testY() {
		 
	 }
	@Test
	 public void testX() {
		 
	 }
	
	@Test
	public void TestToSring() {
		
		
	}
	 
}
