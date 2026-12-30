import java.io.FileInputStream;
import java.security.MessageDigest;

public  class FileIntegrity{
        public static String getHash(String filename) throws Exception{	
		FileInputStream fis = new FileInputStream(filename);
		MessageDigest md = MessageDigest.getInstance("SHA-256");


		byte[] buffer = new byte[1024];
		int bytesRead;
		while((bytesRead = fis.read(buffer)) !=-1){
			md.update(buffer,0,bytesRead);
		}
		fis.close();
		byte[] hash = md.digest();	
		StringBuilder hex = new StringBuilder();
		for(byte b : hash){
		   hex.append(String.format("%02x",b&0xff));
		}
		return hex.toString();	
 	}
	public static void main(String[] args){
		try{
			String filename = "Sample.txt";
			System.out.println("Calculating file hash............");
			String originalHash ="bc0aacd679d4391d5e3d8ecbb80dd64580f1a613c90292522b610e8d85141421";
			String currentHash = getHash(filename);
			System.out.println("Original Hash "+ originalHash);
			System.out.println("Current Hash " + currentHash);
			if(originalHash.equals(currentHash)){
				System.out.println("No File Modyfying");
			}else{
				System.out.println("File Modyfycation occurs");
			}
		}
		catch(Exception e){
			System.out.println("Error "  +e.getMessage());
		}
        }
}
















