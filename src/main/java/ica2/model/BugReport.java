package ica2.model;

import java.time.LocalDateTime;
import java.util.Set;

public final class BugReport extends Ticket{

    private boolean reproduced;

    public BugReport(int id, Priority priority, Status status, LocalDateTime postedDateTime, Agent agent, Set<String> tags, boolean reproduced)
    {
        super(id,priority,status,postedDateTime,agent,tags);
        this.reproduced = reproduced;
    }

    public boolean getReproduced()
    {
        return this.reproduced;
    }

    @Override
    protected int effortAdjustment()
    {
        if (reproduced)
        {
            return 2;
        }
        else{
            return 4;
        }
    }


}
