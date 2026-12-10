package com.training.day04;

public class Class1 {
    public static void main(String[] args) {
        String story = """
            "When I use a word," Humpty Dumpty said,
            in rather a scornful tone, "it means just what I
            choose it to mean - neither more nor less."
            "The question is," said Alice, "whether you
            can make words mean so many different things."
            "The question is," said Humpty Dumpty,
            "which is to be master - that's all."
        """;
        System.out.println(story);

        String story1 = """
            "When I use a word," Humpty Dumpty said,
            in rather a scornful tone, "it means just what I
            choose it to mean - neither more nor less."
            "The question is," said Alice, "whether you
            can make words mean so many different things."
            "The question is," said Humpty Dumpty,
            "which is to be master - that's all." """;


        System.out.println(story1);

        String text = """
        The quick brown fox jumps over the lazy dog
        """;

        String code =
                """
                String text = \"""
                    The quick brown fox jumps over the lazy dog
                \""";
                """;
        System.out.println(text);
        System.out.println(code);

    }
}
