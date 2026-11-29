package org.csystem.app.io.file.input;

import org.csystem.util.console.Console;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.csystem.util.console.commandline.CommandLineArgsUtil.checkLengthEquals;

public class ReadBytesViaBufferedInputStreamApp {
    private static void readFile(String path)
    {
        try (BufferedInputStream bis = new BufferedInputStream(Files.newInputStream(Path.of(path)))) {
            int v;

            while ((v = bis.read()) != -1) {
                byte b = (byte)v;

                Console.write("%d ", b);
            }

            Console.writeLine();
        }
        catch (IOException e) {
            Console.writeErrLine("IO error occurred:%s", e.getMessage());
        }
    }

    private static void run(String[] args)
    {
        checkLengthEquals(1, args.length, "Wrong number of arguments");

        try {
            readFile(args[0]);
        }
        catch (Exception e) {
            Console.writeErrLine("Error occurred:%s", e.getMessage());
        }
    }

    public static void main(String[] args)
    {
        run(args);
    }
}
