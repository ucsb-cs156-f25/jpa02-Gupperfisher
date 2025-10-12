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
	     assertTrue(t.getMembers().contains("JOSEPH ALEXANDER"),"Team should contain JOSEPH ALEXANDER");
	      assertTrue(t.getMembers().contains("KHAM"),"Team should contain KHAM");
	       assertTrue(t.getMembers().contains("CHARLIE"),"Team should contain CHARLIE");
	        assertTrue(t.getMembers().contains("KEIGO"),"Team should contain KEIGO");
		 assertTrue(t.getMembers().contains("SARAH HU"),"Team should contain SARAH HU");
		  assertTrue(t.getMembers().contains("SAANVI"),"Team should contain SAANVI");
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
            n.addMember("Joseph");
            n.addMember("KHAM");
            n.addMember("Charlie");
            n.addMember("Otto Von B.");
            n.addMember("Sarah");
            n.addMember("Saanvi");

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
