package preda01;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ReinasCaballo {
	
	public static void main(String[] args) {
		
		// Parse arguments
		ArgsParser ap = new ArgsParser(
			new String[] {"-t", "-h", "-g"},
			new String[] {"source"},
			new String[] {"destination"});
		
		HashMap <String,String> args_map = ap.parseArgs(args);
		
		// No arguments or only help, print help and exit
		if(args_map.size() == 0)
		{
			ReinasCaballo.printHelp();
			return;
		}

		// Print only help
		if (args_map.containsKey("-h"))
		{
			ReinasCaballo.printHelp();
			if (args_map.size() == 1)
				return;
		}
		
		// Check source & destination files
		// Source
		FileManager fm = new FileManager();
		String error = ReinasCaballo.checkArguments(args_map, fm);
		if (error != null)
		{
			System.out.println(error);
			return;
		}

		// Try to open source file
		ArrayList<String> params;
		try {
			params = fm.readInput(args_map.get("source"), 1);
		} catch (Exception e) {
			System.out.println("ERROR reading file: " + e.getMessage());
			return;
		}
		
		int row, col;
		try
		{
			row = Integer.parseInt(
				(String)params.get(0).subSequence(0, 1)) - 1;
			col = "abcdefgh".indexOf(
				(String)params.get(0).subSequence(1, 2));
		}
		catch (Exception e)
		{
			System.out.println("ERROR parsing parameters: " + params);
			return;
		}
		ReinasGame rg = new ReinasGame(
				args_map.containsKey("-t"),
				args_map.containsKey("-g"));
		List<String> result = rg.solve(row, col);
			
		// If no output file was defined print output on screen
		if (!args_map.containsKey("destination"))
		{
			for(int i=0; i<result.size(); i++)
				System.out.println(result.get(i));
			return;
		}
		
		// Output file exists, means error
		if (fm.fileExists(args_map.get("destination")))
		{
			System.out.println("ERROR File already exists: " + args_map.get("destination"));
			return;
		}

		// Write output file
		try
		{
			fm.writeOutput(args_map.get("destination"), result);
		} catch (Exception e) {
			System.out.println("ERROR Writing output file: " + e.getMessage());
		}
	}
	
	private static String checkArguments(HashMap<String, String> args_map, FileManager fm)
	{
		if (!args_map.containsKey("source"))
		{
			return "ERROR: Source file argument not found.";
		}
		
		int file_status = fm.analyzeSourceFile(args_map.get("source"));

		if(file_status == FileManager.BAD_PATH)
			return "ERROR: Bad path syntax: " + args_map.get("source");
		else if(file_status == FileManager.FILE_NOT_FOUND)
			return "ERROR: File not found: " + args_map.get("source");
		else if(file_status == FileManager.NOT_A_FILE)
			return "ERROR: Path is not a file: " + args_map.get("source");
		else if(file_status == FileManager.FILE_UNREADABLE)
			return "ERROR: Cannot read file: " + args_map.get("source");
		//else --> FileManager.FILE_OK at this point
		
		//Destination
		if (!args_map.containsKey("destination"))
		{
			return null;
		}
		
		file_status = fm.analyzeDestinationFolder(args_map.get("destination"));
		if(file_status == FileManager.BAD_PATH)
			return "ERROR: Bad path syntax: " + args_map.get("destination");
		else if(file_status == FileManager.FOLDER_NOT_FOUND)
			return "ERROR: Folder not found: " + args_map.get("destination");
		else if(file_status == FileManager.FOLDER_UNWRITABLE)
			return "ERROR: Folder not writable: " + args_map.get("destination");
		//else --> FileManager.FOLDER_OK at this point
		
		return null;
	}

	private static void printHelp() {
		System.out.println("SINTAXIS: reinasCaballo [-t][-h] [-g] [fichero entrada] [fichero salida]");
		System.out.println("          -t Traza cada paso");
		System.out.println("          -h Muestra esta ayuda");
		System.out.println("          -g Modo salida gráfica");
		System.out.println("          [fichero entrada] Posición del caballo (filacolumna)");
		System.out.println("          [fichero salida] Posiciones del caballo y de las reinas, o tablero gráfico");
	}

}
