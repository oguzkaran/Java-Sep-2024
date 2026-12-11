package org.csystem.regioninfo.io.file.util;

import org.csystem.regioninfo.io.file.data.RegionInfoData;

import java.io.IOException;
import java.io.RandomAccessFile;

public interface IRegionInfoConsumerExitPredicate {
    boolean acceptAndTest(RandomAccessFile raf) throws IOException;
}
