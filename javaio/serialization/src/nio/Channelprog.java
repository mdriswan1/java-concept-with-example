package nio;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class Channelprog {
	public static void main(String[] args) {
		Path path=Paths.get("myfolder/riswan.txt");
		String context="hello this is riswan";
		ByteBuffer bf=ByteBuffer.wrap(context.getBytes());
	
		try(FileChannel fileChannel=FileChannel.open(path,StandardOpenOption.CREATE,
				StandardOpenOption.READ,
				StandardOpenOption.WRITE)){
			fileChannel.write(bf);
			
			System.out.println("Successfully");
			fileChannel.position(0);
			ByteBuffer bfs=ByteBuffer.allocate(1024);
			int bytesread=fileChannel.read(bfs);
			bfs.flip();
			
			
				byte[]data =new byte[bfs.remaining()];
				bfs.get(data);
				System.out.println("data read from file");
				System.out.println(new String(data));
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
