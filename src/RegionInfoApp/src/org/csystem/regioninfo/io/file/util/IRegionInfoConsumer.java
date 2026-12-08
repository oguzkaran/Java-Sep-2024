package org.csystem.regioninfo.io.file.util;

import java.io.IOException;
import java.io.RandomAccessFile;

public interface IRegionInfoConsumer {
    void accept(RandomAccessFile raf) throws IOException;
}
