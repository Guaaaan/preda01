package preda01;
import java.util.HashMap;

public class ArgsParser
{
	private String[] flags;
	private String[] mandatory;
	private String[] optional;

	public ArgsParser(String[] flags, String[] mandatory, String[] optional)
	{
		this.flags = flags;
		this.mandatory = mandatory;
		this.optional = optional;
	}
	
	public HashMap<String, String> parseArgs(String[] target)
	{
		HashMap<String, String> found = new HashMap<>();
		if(target.length == 0)
			return found;

		// Parse flags
		for(int i=0; i<this.flags.length; i++)
		{
			for(int j=0; (j<this.flags.length && j<target.length); j++)
			{
				if(target[j].equals(this.flags[i]))
					found.put(this.flags[i], target[j]);
			}
		}
		
		if(target.length <= found.size())
			return found;

		// Parse mandatory
		for(int i=0; i<this.mandatory.length; i++)
		{
			if(found.size() == target.length)
				return found;

			found.put(this.mandatory[i], target[found.size()]);
		}
		
		if(target.length <= found.size())
			return found;

		// Parse optional
		for(int i=0; i<this.optional.length; i++)
		{
			if(found.size() == target.length)
				return found;

			found.put(this.optional[i], target[found.size()]);
		}
		return found;
	}
	
}
