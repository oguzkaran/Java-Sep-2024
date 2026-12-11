package org.csystem.regioninfo.io.file.util.update;

import org.csystem.util.console.Console;

public class UpdateRegionInfoEofRunnable implements Runnable {
    private final long m_id;

    public UpdateRegionInfoEofRunnable(long id)
    {
        m_id = id;
    }

    public void run()
    {
        Console.writeLine("Region info with id %d not found", m_id);
    }
}
