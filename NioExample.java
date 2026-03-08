package GLab303_13_2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public class NioExample {
    public static void main(String[] args) throws IOException {

        // Change these paths to your actual file locations
        String[] inputFiles = {
                "src/GLab303_13_2/file1.txt",
                "src/GLab303_13_2/file2.txt"
        };

        // Output file path
        String outputFile = "nioOutput.txt";

        FileOutputStream fos = new FileOutputStream(outputFile);
        FileChannel targetChannel = fos.getChannel();

        for (int i = 0; i < inputFiles.length; i++) {
            FileInputStream fis = new FileInputStream(inputFiles[i]);
            FileChannel inputChannel = fis.getChannel();

            long size = inputChannel.size();
            ByteBuffer buf = ByteBuffer.allocate((int) size);

            while (inputChannel.read(buf) > 0) {
                buf.flip();

                while (buf.hasRemaining()) {
                    targetChannel.write(buf);
                }

                buf.clear();
            }

            inputChannel.close();
            fis.close();
        }

        targetChannel.close();
        fos.close();

        System.out.println("Data copied successfully to " + outputFile);
    }
}