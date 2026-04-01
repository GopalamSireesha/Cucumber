package practiceQA;
 import java.util.ArrayList;
	import java.util.HashMap;
	import java.util.List;
	import java.util.Map.Entry;
	 
	public class FlatInfo {
		
		private HashMap<String, String> map=new HashMap<>();
			public void addFlatDetails(String flatId, String blockName) { 
			map.put(flatId, blockName);}
			public List<String> getTheFlatNumberByBlockName(String blockName){
				ArrayList<String> result=new ArrayList<>();
				for(Entry<String, String> entry : map.entrySet()) {
					if(entry.getValue().equalsIgnoreCase(blockName)) {
						result.add(entry.getKey());
					}
				}
				return result;
			}
			}
		
	 
	 
	 


