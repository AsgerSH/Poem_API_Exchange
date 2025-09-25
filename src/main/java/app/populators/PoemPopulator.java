package app.populators;

import app.config.HibernateConfig;
import app.entities.Poem;

public class PoemPopulator {

    public static void populate() {
        var emf = HibernateConfig.getEntityManagerFactory();
        try (var em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            tx.begin();

            // Mac Miller inspired
            em.persist(new Poem(0, "Moonlight Drive",
                    "Coasting through the night,\n" +
                            "dreams are painted on the tide,\n" +
                            "soft beats guide my soul.",
                    "Mac Miller (inspired)"));

            // Eminem inspired
            em.persist(new Poem(0, "Fight Back",
                    "Words cut deep like knives,\n" +
                            "spitting truth to save my life,\n" +
                            "fire keeps me strong.",
                    "Eminem (inspired)"));

            // Kanye inspired
            em.persist(new Poem(0, "Crown Heavy",
                    "Built a throne from dust,\n" +
                            "ego fighting with my trust,\n" +
                            "faith carries the weight.",
                    "Kanye West (inspired)"));

            // Mac Miller inspired
            em.persist(new Poem(0, "Good Vibes Only",
                    "Clouds drift, colors blend,\n" +
                            "I find rhythm with the wind,\n" +
                            "peace is where I land.",
                    "Mac Miller (inspired)"));

            // Eminem inspired
            em.persist(new Poem(0, "The Last Round",
                    "Bruised but still I stand,\n" +
                            "turn the struggle to command,\n" +
                            "nothing breaks my hand.",
                    "Eminem (inspired)"));

            // Kanye inspired
            em.persist(new Poem(0, "Skyline Dreams",
                    "City lights ignite,\n" +
                            "ambition sparks through the night,\n" +
                            "vision takes its flight.",
                    "Kanye West (inspired)"));

            // Mac Miller inspired
            em.persist(new Poem(0, "Swimming Thoughts",
                    "Floating past the pain,\n" +
                            "silver linings in the rain,\n" +
                            "growth is never plain.",
                    "Mac Miller (inspired)"));

            // Eminem inspired
            em.persist(new Poem(0, "No Chains",
                    "Every scar’s a key,\n" +
                            "unlocking the real in me,\n" +
                            "freedom’s victory.",
                    "Eminem (inspired)"));

            // Kanye inspired
            em.persist(new Poem(0, "Power Moves",
                    "Battles in my head,\n" +
                            "hunger keeps my spirit fed,\n" +
                            "future stays ahead.",
                    "Kanye West (inspired)"));

            // Mac Miller inspired
            em.persist(new Poem(0, "Blue Skies",
                    "Sunrise paints my mind,\n" +
                            "hope and memory entwined,\n" +
                            "leave the dark behind.",
                    "Mac Miller (inspired)"));

            tx.commit();
        }
    }
}
