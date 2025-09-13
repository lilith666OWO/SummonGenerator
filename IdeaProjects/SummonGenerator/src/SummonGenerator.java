// SummonGenerator.java

import java.util.*;
import java.io.*;
import java.util.List;

public class SummonGenerator {

    public static void main(String[] args) throws Exception {

        SummonGenerator gen = new SummonGenerator();
        Summon testSummon = gen.summoning();
        System.out.println(testSummon);

        int count = 1;
        boolean json = false;
        Long seed = null;

        // tiny CLI parsing (forwards-friendly)
        for (int i = 0; i < args.length; i++) {
            if ("--json".equals(args[i])) json = true;
            else if ("--seed".equals(args[i]) && i + 1 < args.length) {
                try {
                    seed = Long.parseLong(args[++i]);
                } catch (Exception e) { /*ignore*/ }
            } else {
                try {
                    count = Math.max(1, Integer.parseInt(args[i]));
                } catch (Exception e) { /* ignore */ }
            }
        }

//        Random rand = (seed == null) ? new Random() : new Random(seed);
//        NameGenerator ng = new NameGenerator(rand);
//        RankGenerator rg = new RankGenerator(rand);
//        StatsGenerator sg = new StatsGenerator(rand);
//        SkillPool sp = new SkillPool();
//
//        for (int i = 0; i < count; i++) {
//            String name = ng.randomName();
//            Rank rank = rg.weightedRank();      // <-- you will implement this method
//            int level = sg.levelForRank(rank);
//            int str = sg.statFor(rank);
//            int agi = sg.statFor(rank);
//            int intl = sg.statFor(rank);
//            List<String> skills = sp.pickSkillsForRank(rank, rand);
//
            // TODO: Implement the Summon record and then replace the printing below
            // with creating a Summon instance and printing it.
            //
            // Example intended usage after you implement the Summon record:
            //   Summon s = new Summon(name, rank, level, str, agi, intl, skills);
            //   if (json) System.out.println(s.toJson());
            //   else System.out.println(s);
            //
            // For now we print a simple text block so you can run the program before implementing Summon.
//            System.out.println("=== TEMP SUMMON OUTPUT ===");
//            System.out.println("Name : " + name);
//            System.out.println("Rank : " + rank);
//            System.out.println("Level: " + level);
//            System.out.println("STR  : " + str);
//            System.out.println("AGI  : " + agi);
//            System.out.println("INT  : " + intl);
//            System.out.println("Skills: " + String.join(", ", skills));
//            System.out.println();
        }

    public Summon summoning() {
        Random rng = new Random();
        RankGenerator rankGen = new RankGenerator(rng);
        Rank generatedRank = rankGen.weightedRank();

        StatsGenerator statGen = new StatsGenerator(rng);
        int level = statGen.levelForRank(generatedRank);
        Stats stats = statGen.generateStats(generatedRank);

        String[] skills = {};

        Summon summon = new Summon(generatedRank, "placeholder", level, stats, skills);
        return summon;
    }
}

/* --- Name generator (already implemented) --- */
class NameGenerator {
    private final Random rand;
    private final String[] prefixes = {"Iron", "Shadow", "Azure", "Night", "Storm", "Void", "Crimson", "Stone", "Silver", "Gold"};
    private final String[] suffixes = {"wing", "claw", "heart", "fist", "seer", "blade", "born", "wyrm", "shade", "spark"};

    public NameGenerator(Random rand) {
        this.rand = rand;
    }

    public String randomName() {
        return prefixes[rand.nextInt(prefixes.length)] + suffixes[rand.nextInt(suffixes.length)];
    }
}

/* --- Rank generator (STUB) ---
   TODO #2: implement weightedRank() yourself.
   Signature must be: public String weightedRank()
   It should return one of: "S","A","B","C","D","E" with weighted probabilities.

   For now it throws an exception to make it obvious when you haven't implemented it.
*/
class RankGenerator {
    private final Random rand;
    int totalWeight = 100;
    Rank[] ranks = Rank.values();

    public RankGenerator(Random rand) {
        this.rand = rand;
    }

    public Rank weightedRank() {
        int randNum = this.rand.nextInt(totalWeight);
        int cumulative = 0;

        for (Rank r : ranks) {
            cumulative += r.weight;
            if (randNum < cumulative) return r;
        }
        return null;
    }

    // (Optionally after you implement weightedRank) you can add helper methods for probabilities.
}

/* --- Stats generator (stubs to implement) --- */
class StatsGenerator {
    private final Random rand;

    public StatsGenerator(Random rand) {
        this.rand = rand;
    }

    public int levelForRank(Rank rank) {
        switch (rank) {
            case S -> {
                return rand.nextInt(90, 101);
            }
            case A -> {
                return rand.nextInt(80, 91);
            }
            case B -> {
                return rand.nextInt(60, 81);
            }
            case C -> {
                return rand.nextInt(40, 61);
            }
            case D -> {
                return rand.nextInt(20, 41);
            }
            default -> {
                return rand.nextInt(1, 21);
            }
        }
    }

    /**
     * Later switch this to distribute a number of stat "points" randomly generated based on
     * summons rank. Then distribute the stat "points" across the different stats with a min of 1.
     */

    public int statFor(Rank rank) {
        switch (rank) {
            case S -> {
                return rand.nextInt(150, 201);
            }
            case A -> {
                return rand.nextInt(100, 151);
            }
            case B -> {
                return rand.nextInt(75, 101);
            }
            case C -> {
                return rand.nextInt(50, 76);
            }
            case D -> {
                return rand.nextInt(25, 51);
            }
            default -> {
                return rand.nextInt(1, 26);
            }
        }
    }

    public Stats generateStats(Rank rank) {
        return new Stats(
                statFor(rank),
                statFor(rank),
                statFor(rank),
                statFor(rank),
                statFor(rank)
        );
    }
}

/* --- Skill pool (stubs to implement) --- */
class SkillPool {
    private final Map<String, String[]> skillsByRank = new HashMap<>();

    public SkillPool() {
        skillsByRank.put("S", new String[]{"Celestial Slash", "Worldbreaker", "Absolute Guard", "Soul Devour"});
        skillsByRank.put("A", new String[]{"Meteor Strike", "Blade Tempest", "Iron Will", "Phantom Step"});
        skillsByRank.put("B", new String[]{"Power Surge", "Quickstep", "Stone Skin", "Spirit Shot"});
        skillsByRank.put("C", new String[]{"Slash", "Dodge", "Punch", "Minor Heal"});
        skillsByRank.put("D", new String[]{"Claw", "Stumble", "Bark", "Tackle"});
        skillsByRank.put("E", new String[]{"Peck", "Scratch", "Nudge"});
    }

    // TODO implement: pick 1-3 distinct skills for a given rank using provided Random
    public List<String> pickSkillsForRank(Rank rank, Random rand) {
        throw new UnsupportedOperationException("TODO: implement SkillPool.pickSkillsForRank()");
    }
}

