package ica2.model;

import java.time.LocalDateTime;
import java.util.Set;

public final class FeatureRequest extends Ticket{

    private int complexity;

    public FeatureRequest(int id, Priority priority, Status status, LocalDateTime postedDateTime, Agent agent, Set<String> tags, int complexity)
    {
        if (complexity != 1 && complexity != 2 && complexity != 3)
        {
            throw new IllegalArgumentException("Number must be either 1, 2 or 3 !! : "+complexity);
        }
        super(id, priority, status,postedDateTime,agent,tags);
        this.complexity = complexity;

    }

    public int getComplexity()
    {
        return complexity;
    }

    @Override
    protected int effortAdjustment()
    {
        if (complexity == 1)
        {
            return 1;
        }
        else if (complexity == 2)
        {
            return 2;
        }
        else
        {
            return 4;
        }
    }

//the higher the number the more complex the feature is.

}
