package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

public class DeveloperTest {

    @Test
    public void testPrivateConstructor() throws Exception {
        // this hack is from https://www.timomeinen.de/2013/10/test-for-private-constructor-to-get-full-code-coverage/
        Constructor<Developer> constructor = Developer.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()),"Constructor is not private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    @Test
    public void getName_returns_correct_name() {
        assertEquals("Charlie N.", Developer.getName());
    }

    @Test
    public void getID_returns_correct_id()
    {
	    assertEquals("Gupperfisher", Developer.getGithubId());
    }
    @Test
    public void getTeam_returns_correct_teamNumber()
    {			
	    Team t = Developer.getTeam();
	    assertEquals("f25-10", t.getName());
    }

    @Test
    public void getTeam_returns_correct_teamNames()
    {
	    Team t = Developer.getTeam();
	     assertTrue(t.getMembers().contains("Joseph N."),"Team should contain Joseph");
	      assertTrue(t.getMembers().contains("Kham A."),"Team should contain Kham");
	       assertTrue(t.getMembers().contains("Charlie N."),"Team should contain Charlie");
	        assertTrue(t.getMembers().contains("Keigo O."),"Team should contain Keigo");
		 assertTrue(t.getMembers().contains("Sarah Y."),"Team should contain Sarah");
		  assertTrue(t.getMembers().contains("Saanvi P."),"Team should contain Saavni");
    }

    @Test
    public void toString_returns_correct_string()
    {
	    Team team;
	    team = new Team("test-team");
	    assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_returns_correct_boolean()
    {
	    int number = 25;
	    Team t = Developer.getTeam();
	    Team k = Developer.getTeam();
	    Team n;
	    n = new Team("f25-10");
            n.addMember("Joseph N.");
            n.addMember("Kham A.");
            n.addMember("Charlie N.");
            n.addMember("Otto Von B.");
            n.addMember("Sarah Y.");
            n.addMember("Saanvi P.");

	    assertTrue(t.equals(t));
	    assertTrue(t.equals(k));
	    assertTrue(!t.equals(number));
	    assertTrue(!t.equals(n));

	    n.setName("prime");

	    assertTrue(!t.equals(n));

	    n.setMembers(k.getMembers());
    }

    @Test
   public void hashCode_returns_correct_int()
   { 
          Team t1 = new Team();
   	  t1.setName("foo");
   	  t1.addMember("bar");
   	  Team t2 = new Team();
   	  t2.setName("foo");
   	  t2.addMember("bar");
   	  assertEquals(t1.hashCode(), t2.hashCode());

	  int result = t1.hashCode();
	  int expectedResult = 130294;
	  assertEquals(expectedResult, result);
   }
}
