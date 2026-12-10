package ica2.model;

import java.time.LocalDateTime;
import java.util.Set;

public final class Incident extends Ticket
{
    private int severity;


    public Incident(int id, Priority priority, Status status, LocalDateTime postedDateTime, Agent agent, Set<String> tags, int severity)
    {
        if (severity != 1 && severity != 2 && severity != 3)
        {
            throw new IllegalArgumentException("Number must be either 1, 2 or 3 !! : "+severity);
        }
        super(id,priority,status,postedDateTime,agent,tags);
        this.severity = severity;
    }

    public int getSeverity()
    {
        return severity;
    }

    @Override
    protected int effortAdjustment()
    {
        if (severity == 1)
        {
            return 1;
        }
        else if (severity == 2)
        {
            return 2;
        }
        else
        {
            return 4;
        }
    }
}


