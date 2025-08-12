package ExceptionTryCatch;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
public class ThrowsKeywordUsage {

	public static void main(String[] args) throws IOException, InterruptedException {

				String s = null;
				System.out.println(s.length());
				System.out.println("Hello main !!");
				File f = new File("C:\\Users\\91997\\Vcube\\test\\Suresh1.txt");
				FileReader fr = new FileReader(f);
				int i = fr.read();
				while (i != -1) {
					System.out.print((char) i);
					Thread.sleep(100);
					i = fr.read();
				}
				System.out.println("Hello main ended !!");

	}

}
