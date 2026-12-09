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
        if (priority == null) {
            throw new IllegalArgumentException("priority cannot be null !");
        }
        if (status == null) {
            throw new IllegalArgumentException("status cannot be null !");
        }
        if (postedDateTime == null) {
            throw new IllegalArgumentException("postedDateTime cannot be null !");
        }
        if (tags == null) {
            throw new IllegalArgumentException("tags cannot be null !");
        }
        if (id < 1)
        {
            throw new IllegalArgumentException("ID cannot be lower than 1 !");
        }

        this.id = id;
        this.priority = priority;
        this.status = status;
        this.postedDateTime = postedDateTime;
        this.agent = agent;
        this.tags = new HashSet<>(tags);
    }
    public int getId()
    {
        return this.id;
    }

    public Set<String> getTags()
    {
        return new HashSet<>(this.tags);
    }

    public Priority getPriority()
    {
        return this.priority;
    }

    public Status getStatus()
    {
        return this.status;
    }
    public LocalDateTime getPostedDateTime()
    {
        return this.postedDateTime;
    }

    protected int baseEffort()
    {
        return 5;
    }

    protected abstract int effortAdjustment();

    public final int effortEstimate()
    {
        return baseEffort()+effortAdjustment();
    }


    @Override
    public final boolean equals(Object obj)
    {
        if (obj instanceof Ticket)
        {
            Ticket otherTicket = (Ticket) obj;
            if (this.id == otherTicket.getId())
            {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int hashCode()
    {
        return this.id;
    }




}
