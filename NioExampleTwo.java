import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

public class NioExampleTwo {
    public static void main(String[] args) throws IOException {

        // Change these paths to your actual file locations
        String[] inputFiles = {
                "src/GLab303_13_2/file1.txt",
                "src/GLab303_13_2/file2.txt"
        };

        // Output file path
        String outputFile = "nioOutput.txt";

        FileOutputStream fos = new FileOutputStream(outputFile);
        WritableByteChannel targetChannel = fos.getChannel();

        for (int i = 0; i < inputFiles.length; i++) {
            FileInputStream fis = new FileInputStream(inputFiles[i]);
            FileChannel inputChannel = fis.getChannel();

            // Transfer data from input channel to output channel
            inputChannel.transferTo(0, inputChannel.size(), targetChannel);

            inputChannel.close();
            fis.close();
        }

        targetChannel.close();
        fos.close();

        System.out.println("Data transferred successfully to " + outputFile);
    }
}