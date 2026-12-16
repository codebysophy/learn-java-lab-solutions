void main() {

    String description = "The dragon wins! Beware the dragon!";
    String spoiler = "dragon";

    // One * for each character in the spoiler: "dragon" -> "******"
    String stars = "";
    for (int i = 0; i < spoiler.length(); i++) {
        stars += "*";
    }

    String finalDescription = description;

    // Stop at length - spoiler.length() so substring never goes out of bounds.
    // The stars are the same length as the spoiler, so the length never changes.
    for (int index = 0; index <= finalDescription.length() - spoiler.length(); index++) {
        if (finalDescription.substring(index, index + spoiler.length()).equals(spoiler)) {
            // Everything before the spoiler + stars + everything after it
            finalDescription = finalDescription.substring(0, index) + stars + finalDescription.substring(index + spoiler.length());
        }
    }

    IO.println("Original description: " + description);
    IO.println("Spoiler word:         " + spoiler);
    IO.println("Final description:    " + finalDescription);
}
