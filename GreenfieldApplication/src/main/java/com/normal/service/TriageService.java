package com.normal.service;
import java.util.List;
import java.util.regex.Pattern;

/** Keyword urgency rules. Same rules as the website (order matters: first match wins). */
public class TriageService {

    public record Rule(Pattern pattern, String level, String advice) {}
    public record Result(String urgency, String advice) {}

    private static final Pattern SEVERE = Pattern.compile(
        "severe|unbearable|worst|extreme|intense|terrible|excruciating|can.?t move|getting worse",
        Pattern.CASE_INSENSITIVE);

    private static final List<Rule> RULES = List.of(
        new Rule(Pattern.compile("h(ea|a|e)?rt ?att?ack|heart (is |was )?(pain|paining|hurt|hurting|racing|stopp|failure)|(chest|heart).{0,15}(heavy|discomfort|squeez|burning|pressure)|dying|going to die|left arm|jaw pain|heart problem|heart pain|cardiac|chest (pain|tight|pressure|hurt)|pain in (my )?(chest|heart|left arm)|crushing|can.?t breathe|cannot breathe|not breathing|trouble breathing|difficulty breathing|struggling to breathe|short(ness)? of breath|choking|faint|collaps|unconscious|unresponsive|seizure|stroke|slurred|face droop|paraly|overdose|poison|anaphyla|suicid|kill myself|severe bleeding|bleeding (heavily|a lot)|won.?t stop bleeding|(cough|vomit)(ing)? (up )?blood", Pattern.CASE_INSENSITIVE), "Emergency", "Call emergency services now. Do not wait for an appointment."),
        new Rule(Pattern.compile("fever|vomit|diarrh|dehydrat|infection|swollen|rash|ear ?ache|urinary|burning|injur", Pattern.CASE_INSENSITIVE), "Same day", "Ask for a same-day slot today."),
        new Rule(Pattern.compile("cough|cold|sore throat|flu|headache|migraine|back pain|knee|anxiety|stress|sleep|nausea", Pattern.CASE_INSENSITIVE), "Within 48 hours", "Book the next available slot in the next two days."),
        new Rule(Pattern.compile("check-?up|screening|vaccin|certificate|refill|prescription|routine|annual|review|diabet|blood pressure|thyroid|cholesterol", Pattern.CASE_INSENSITIVE), "Routine", "A standard appointment in the next one to two weeks is fine."),
        new Rule(Pattern.compile("^", Pattern.CASE_INSENSITIVE), "Call the clinic", "We could not tell how urgent this is from that description. Please call the clinic and describe it, or book a visit with a clinician."));

    public Result triage(String text, boolean redFlag) {
        String t = text == null ? "" : text.substring(0, Math.min(text.length(), 500));
        if (redFlag) {
            return new Result("Emergency", RULES.get(0).advice());
        }
        for (Rule r : RULES) {
            if (r.pattern().matcher(t).find()) {
                boolean mild = !r.level().equals("Emergency") && !r.level().equals("Same day");
                if (mild && SEVERE.matcher(t).find()) {
                    return new Result("Same day", RULES.get(1).advice());
                }
                return new Result(r.level(), r.advice());
            }
        }
        Rule last = RULES.get(RULES.size() - 1);
        return new Result(last.level(), last.advice());
    }
}