package preda01;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
	public static int FILE_NOT_FOUND = 0;
	public static int FILE_EXISTS = 1;
	public static int NOT_A_FILE = 2;
	public static int FILE_UNREADABLE = 3;
	public static int FILE_OK = 4;
	public static int FOLDER_NOT_FOUND = 5;
	public static int FOLDER_UNWRITABLE = 6;
	public static int BAD_PATH = 7;
	public static int FOLDER_OK = 8;

	public FileManager() {
		
	}

	private boolean isPath(String path)
	{
		try
		{
		// Raises InvalidPathException if path syntax is bad
			Paths.get(path).toAbsolutePath().normalize();
		}
		catch (InvalidPathException ipe)
		{
			return false;
		}
		return true;
	}

	public int analyzeSourceFile(String path)
	{
		// Check path syntax
		if (!this.isPath(path))
			return FileManager.BAD_PATH;

		File source = new File(path);
		
		// Check source
		if(!source.exists())
			return FileManager.FILE_NOT_FOUND;

		if(!source.isFile())
			return FileManager.NOT_A_FILE;
		
		if(!source.canRead())
			return FileManager.FILE_UNREADABLE;
		
		return FileManager.FILE_OK;
	}
	
	public int analyzeDestinationFolder(String path)
	{
		// Check path syntax
		if (!this.isPath(path))
			return FileManager.BAD_PATH;
			
		Path destination = Paths.get(path).toAbsolutePath().normalize();

		// Check if parent folder exists
		if (destination.getParent() == null
			|| !Files.isDirectory(destination.getParent())) {
			return FileManager.FOLDER_NOT_FOUND;
		}
		if (!Files.isWritable(destination.getParent())) {
			return FileManager.FOLDER_UNWRITABLE;
		}
		
		return FileManager.FOLDER_OK;
	}
	
	public boolean fileExists(String path)
	{
		// Check path syntax
		if (!this.isPath(path))
			return false;

		File source = new File(path);
		if(source.exists() && source.isFile())
			return true;
		
		return false;
	}
	public void writeOutput(String path, List<String> result) throws IOException
	{
		Path destination = Paths.get(path).toAbsolutePath().normalize();
		OpenOption[] write_options = new OpenOption[]{
				StandardOpenOption.CREATE,
				StandardOpenOption.TRUNCATE_EXISTING,
				StandardOpenOption.WRITE};
		Files.write(destination, result, StandardCharsets.UTF_8, write_options);
	}

	public ArrayList<String> readInput(String path) throws IOException
	{
		return this.readInput(path, 0);
	}
	
	public ArrayList<String> readInput(String path, int lines) throws IOException
	{
		
		File source = new File(path);
		ArrayList<String> result = new ArrayList<>();

		try (BufferedReader br = Files.newBufferedReader(
					Paths.get(source.getAbsolutePath()),
					StandardCharsets.UTF_8))
		{
			int counter = 0;
			String line;
			while((line = br.readLine())!=null)
			{
				if ((lines > 0) && (counter == lines))
					break;
				
				result.add(line);
			}
		}
		return result;
	}
	
}