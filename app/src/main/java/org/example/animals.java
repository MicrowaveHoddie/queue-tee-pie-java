package org.example;

class Puppy implements Cutie {
    public String description() { return "Puppy"; }
    public Integer cutenessRating() { return 6; }
}

class Kitty implements Cutie {
    public String description() { return "Kitty"; }
    public Integer cutenessRating() { return 10; } // yes I'm a cat person : )
}

class PygmyMarmoset implements Cutie {
    public String description() { return "Pygmy Marmoset"; }
    public Integer cutenessRating() { return -1; }
}