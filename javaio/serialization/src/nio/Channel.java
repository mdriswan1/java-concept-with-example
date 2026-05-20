package nio;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Channel {
	public static void main(String[] args) {
		Path path=Paths.get("myfolder/nio_output");
		String message="hello from file channel \n writing using java nio"+
		"is a fast and efficient";
		byte[] barray=message.getBytes();
		ByteBuffer bufferTowrite=ByteBuffer.allocate(1024*4);
		bufferTowrite.put("hello from file channel".getBytes());
		bufferTowrite.put("\n writing using java nio".getBytes());
		
		bufferTowrite.put("is fast and efficient".getBytes());
		try(FileChannel fileChannelTOwrite =FileChannel.open(path)){
			fileChannelTOwrite.write(bufferTowrite);
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
}
