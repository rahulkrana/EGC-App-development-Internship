
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

    public class RandomStoryGenerator extends JFrame {

        // Arrays for story parts
        private final String[] characters = {
                "A wizard", "A brave knight", "A clever fox", "An alien", "A young princess", "A robot",
                "A wizard with a broken wand","A Black Dog","A man and a woman",
                "A brave knight who is afraid of chickens", "A clever fox wearing sunglasses",
                "An alien who loves pizza","A chicken who thinks it’s Superman", "A dog that teaches yoga",
                "A potato with a PhD", "A young princess with a skateboard", "A robot that only speaks in jokes",
                "A ghost who is scared of the dark", "A talking banana","Rahul is with his girlfriend",
                "A superhero who always forgets his cape","A cat who thinks it’s a dog"
        };

        private final String[] settings = {
                "in Paris", "in a haunted forest", "under the sea","on the moon", "in a desert", "inside a castle",
                "in Paris on a rainy Tuesday","inside a haunted ice-cream shop","on the moon but forgot their helmet",
                "at school during math class","in a jungle made of candy","laugh at","at the bottom of the swimming pool",
                "on top of a giant turtle", "inside a video game world","in a desert full of Wi-Fi towers",
                "in a castle made of pancakes","inside a washing machine","in a classroom made of cheese",
                "at the zoo but all animals escaped","in the middle of a TikTok dance","at the dentist eating candy",
                "on top of a mountain of french fries", "in a swimming pool full of cola"
        };

        private final String[] actions = {
                "stole a rainbow", "found a hidden treasure", "fought a dragon","doing some work","made a new friend",
                "solved a mystery", "escaped danger","stole a rainbow and used it as a slide",
                "found a treasure chest full of socks","fought a dragon that sneezed fire",
                "stole all the toilet paper","danced until their shoes exploded","found a talking refrigerator",
                "sneezed so hard they flew","ate 100 ice creams in one bite", "argued with a parrot",
                "fell asleep on a rollercoaster","sang opera to a cow","built a rocket out of potatoes",
                "hid inside a pizza box","made a new friend who was invisible","solved a mystery about missing cookies",
                "escaped danger by dancing","invented a flying bicycle","turned into a potato for one hour",
                "sang karaoke with aliens","running on the water","dancing on the floor","stealing heart",
                "built a castle out of Lego bricks"
        };

        private final String[] morals = {
                "🌸 Moral: Kindness always wins.",
                "🚀 Moral: Never stop exploring.",
                "❤️ Moral: Bravery comes from the heart.",
                "🤝 Moral: True friends are treasures.",
                "✨ Moral: Imagination makes life magical.",
                "🌸 Moral: Never trust a ghost with your snacks.",
                "🚀 Moral: Always carry pizza when meeting aliens.",
                "🤝 Moral: Friends who share cookies are the best friends.",
                "✨ Moral: Skateboards work better on the ground, not on the moon.",
                "🍌 Moral: Talking bananas are wiser than they look.",
                "💰 Moral: Treasure is fun, but friendship is richer.",
                "😂 Moral: If you trip, make it look like a dance move.",
                "🐱 Moral: Cats secretly rule the universe.",
                "🦊 Moral: Cleverness works better than strength.",
                "🎩 Moral: Magic is fun, but Wi-Fi is better.",
                "🥞 Moral: Pancakes taste better than castles.",
                "🍕 Moral: Pizza solves 99% of problems.",
                "👽 Moral: Sharing food makes even aliens your friends.",
                "🤣 Moral: Even superheroes need bathroom breaks.",
                "🦄 Moral: Unicorns don’t like traffic jams.",
                "🍩 Moral: Donuts are round for a reason nobody knows.",
                "🥔 Moral: Potatoes can do anything if they believe.",
                "🐒 Moral: Monkeys invented TikTok dances first.",
                "🚽 Moral: Toilet paper is more valuable than gold.",
                "🍫 Moral: Sharing chocolate is the hardest test of friendship.",
                "🎤 Moral: Karaoke fixes all broken hearts.",
                "🤖 Moral: Even smart robots need a reboot sometimes."
        };

        // UI Components
        private JTextArea storyArea;
        private JButton generateButton;
        private Random random;

        public RandomStoryGenerator() {
            // Frame settings
            setTitle("Random Story Generator");
            setSize(500, 300);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new BorderLayout());

            random = new Random();

            // Text Area
            storyArea = new JTextArea("Generate a story!");
            storyArea.setFont(new Font("Serief", Font.PLAIN, 18));
            storyArea.setBackground(new Color(218, 236, 245));
            storyArea.setWrapStyleWord(true);
            storyArea.setLineWrap(true);
            storyArea.setEditable(false);
            storyArea.setMargin(new Insets(70,70,30,30));
            add(new JScrollPane(storyArea), BorderLayout.CENTER);

            // Button
            generateButton = new JButton("Click me to get Story 🎲");
            generateButton.setFont(new Font("SansSerif", Font.BOLD, 16));
            generateButton.setBackground(new Color(70, 130, 180));
            generateButton.setForeground(Color.WHITE);
            generateButton.setFocusPainted(false);
            generateButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    generateStory();
                }
            });
            add(generateButton, BorderLayout.SOUTH);

            setVisible(true);
        }

        private void generateStory() {
            String character = characters[random.nextInt(characters.length)];
            String setting = settings[random.nextInt(settings.length)];
            String action = actions[random.nextInt(actions.length)];
            String moral = morals[random.nextInt(morals.length)];

            // Create story
            String story = character + " " + setting + " " + action + ".\n\n" + moral;
            storyArea.setText(story);

        }


        public static void main(String[] args) {

            new RandomStoryGenerator();
        }
    }


