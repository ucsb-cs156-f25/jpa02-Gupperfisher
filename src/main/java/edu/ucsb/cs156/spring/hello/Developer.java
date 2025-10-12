package edu.ucsb.cs156.spring.hello;

/**
 * A class with static methods to provide information about the developer.
 */

public class Developer {

    // This class is not meant to be instantiated
    // so we make the constructor private

    private Developer() {}
    
    /**
     * Get the name of the developer
     */

    public static String getName() {
        return "Charlie N.";
    }

    /**
     * Get the github id of the developer
     * @return github id of the developer
     */

    public static String getGithubId() {
        return "Gupperfisher";
    }

    /**
     * Get the developers team
     * @return developers team as a Java object
     */

['KHAM', 'KEIGO', 'JOSEPH ALEXANDER', 'CHARLIE', 'SAANVI', 'SARAH HU']
    
    public static Team getTeam() {
        Team team = new Team("f25-10");
        team.addMember("KHAM");
        team.addMember("KEIGO");
        team.addMember("CHARLIE");
        team.addMember("SAANVI");
        team.addMember("SARAH HU");
        team.addMember("JOSEPH ALEXANDER");
        return team;
    }
}
