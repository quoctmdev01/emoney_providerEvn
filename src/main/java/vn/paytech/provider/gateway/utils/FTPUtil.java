package vn.paytech.provider.gateway.utils;

import java.io.File;
import java.io.IOException;

public interface FTPUtil {
	
	public int getId();

	public String uploadFile(String location, File file) throws IOException;

	public void generateDirectory(String path) throws IOException;
	
	byte[] downloadFromFTP(String path) throws Exception;

	public void getFile(String pathFtp, String pathLocal) throws IOException;
	
}
