package ica2.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public sealed abstract class Ticket permits BugReport, FeatureRequest, Incident{
    final private int id;
    private Priority priority;
    private Status status;
    private LocalDateTime postedDateTime;
    private Agent agent;
    private Set<String> tags = new HashSet<>();

    public Ticket(int id, Priority priority, Status status, LocalDateTime postedDateTime, Agent agent, Set<String> tags)
    {
        this.id = id;
        this.priority = priority;
        this.status = status;
        this.postedDateTime = postedDateTime;
        this.agent = agent;
        this.tags = new HashSet<>(tags);
    }


}
