package org.csystem.regioninfo.io.file.util.delete;

import org.csystem.util.console.Console;

public class DeleteRegionInfoEofRunnable implements Runnable {
    private final long m_id;

    public DeleteRegionInfoEofRunnable(long id)
    {
        m_id = id;
    }

    public void run()
    {
        Console.writeLine("Region info with id %d not found", m_id);
    }
}
