package vn.paytech.provider.gateway.utils.impl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPReply;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import vn.paytech.provider.gateway.utils.FTPUtil;


@Primary
@RefreshScope
@Component
public class FTPUtilImpl implements FTPUtil {

	private static final Logger logger = LoggerFactory.getLogger(FTPUtilImpl.class);

	private final int FTP_TIMEOUT = 180000;
	private final int BUFFER_SIZE = 1024 * 1024 * 1;

	@Value("${ftp.server.id}")
	private int FTP_SERVER_ID;

	@Value("${ftp.server.address}")
	private String FTP_SERVER_ADDRESS;

	@Value("${ftp.server.port}")
	private int FTP_SERVER_PORT;

	@Value("${ftp.server.virtual-path}")
	private String FTP_SERVER_VIRTUAL_PATH;

	@Value("${ftp.server.username}")
	private String FTP_SERVER_USERNAME;

	@Value("${ftp.server.password}")
	private String FTP_SERVER_PASSWORD;

	@Override
	public int getId() {
		return FTP_SERVER_ID;
	}

	@Override
	public synchronized String uploadFile(String filename, File file) throws IOException {
		FTPClient ftpClient = null;
		try (InputStream is = new FileInputStream(file)) {
			ftpClient = connectFTPServer(getFTP_SERVER_ADDRESS(), getFTP_SERVER_PORT(), getFTP_SERVER_USERNAME(),
					getFTP_SERVER_PASSWORD());
			ftpClient.enterLocalPassiveMode();
			
			if (file == null || !file.exists()) {
			    throw new IllegalArgumentException("Local file does not exist: " + file.getAbsolutePath());
			}
			
			String ftpFilePath = getFTP_SERVER_VIRTUAL_PATH().concat(filename);
			logger.info("FTP ftpFilePath: {}", ftpFilePath);
			if (!ftpClient.storeFile(ftpFilePath, is)) {
				int replyCode = ftpClient.getReplyCode();
			    // In thông báo chi tiết từ server FTP
			    String replyMessage = ftpClient.getReplyString();
			    
			    logger.error("Upload failed! FTP server replied with code: {} and message: {}", replyCode, replyMessage);
				throw new IOException("Upload file to ftp server failed!");
			}
			return ftpFilePath;
		} finally {
			disconnectFTPServer(ftpClient);
		}
	}

	@Override
	public synchronized void generateDirectory(String path) throws IOException {
		FTPClient ftpClient = null;
		try {
			ftpClient = connectFTPServer(getFTP_SERVER_ADDRESS(), getFTP_SERVER_PORT(), getFTP_SERVER_USERNAME(),
					getFTP_SERVER_PASSWORD());
			int index = path.indexOf("/");
			while (index > -1) {
				ftpClient.changeWorkingDirectory(getFTP_SERVER_VIRTUAL_PATH().concat(path.substring(0, index)));
				if (ftpClient.getReplyCode() == 550) {
					ftpClient.makeDirectory(getFTP_SERVER_VIRTUAL_PATH().concat(path.substring(0, index)));
				}
				index = path.indexOf("/", index + 1);
			}
			ftpClient.changeWorkingDirectory(path);
			if (ftpClient.getReplyCode() == 550) {
				ftpClient.makeDirectory(getFTP_SERVER_VIRTUAL_PATH().concat(path));
			}
		} finally {
			disconnectFTPServer(ftpClient);
		}
	}

	@Override
	public byte[] downloadFromFTP(String path) throws IOException {
		FTPClient ftpClient = connectFTPServer(getFTP_SERVER_ADDRESS(), getFTP_SERVER_PORT(), getFTP_SERVER_USERNAME(),
				getFTP_SERVER_PASSWORD());
		try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			ftpClient.retrieveFile(path, out);
			byte[] rs = out.toByteArray();
			return rs;
		} finally {
			disconnectFTPServer(ftpClient);
		}
	}

	private FTPClient connectFTPServer(String address, int port, String username, String password) throws IOException {
		FTPClient ftpClient = new FTPClient();
		try {
			ftpClient.setDefaultTimeout(FTP_TIMEOUT);
			ftpClient.setControlEncoding("UTF-8");
			ftpClient.connect(address, port);
			ftpClient.enterLocalPassiveMode();
			if (!FTPReply.isPositiveCompletion(ftpClient.getReplyCode())) {
				logger.info("FTP server not respond!");
				throw new IOException("FTP server not respond!");
			} else {
				ftpClient.setSoTimeout(FTP_TIMEOUT);
				if (!ftpClient.login(username, password)) {
					logger.info("Username or password is incorrect!");
					throw new IOException("Username or password is incorrect!");
				}
				ftpClient.setDataTimeout(FTP_TIMEOUT);
				ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
				ftpClient.setBufferSize(BUFFER_SIZE);
			}
		} catch (Exception e) {
			disconnectFTPServer(ftpClient);
			throw e;
		}
		logger.info("FTP server connect success.");
		return ftpClient;
	}

	private void disconnectFTPServer(FTPClient ftpClient) {
		if (ftpClient != null && ftpClient.isConnected()) {
			try {
				ftpClient.logout();
				ftpClient.disconnect();
				logger.info("FTP server disconnect.");
			} catch (IOException ex) {
				logger.error(ex.toString());
			}
		}
	}

	@Override
	public void getFile(String pathFtp, String pathLocal) throws IOException {
		FTPClient ftpClient = null;
		File downloadFile = new File(pathLocal);
		boolean result = false;
		FileOutputStream outputStream;
		try {
			outputStream = new FileOutputStream(downloadFile);
			ftpClient = connectFTPServer(getFTP_SERVER_ADDRESS(), getFTP_SERVER_PORT(), getFTP_SERVER_USERNAME(),
					getFTP_SERVER_PASSWORD());
			result = ftpClient.retrieveFile(pathFtp, outputStream);
		} finally {
			disconnectFTPServer(ftpClient);
		}

		if (result == true) {
			logger.info("File is downloaded successfully! path:" + pathFtp);
		} else {
			logger.info("File downloading failed! server path:" + pathFtp);
		}

	}

	protected int getBUFFER_SIZE() {
		return BUFFER_SIZE;
	}

	protected int getFTP_TIMEOUT() {
		return FTP_TIMEOUT;
	}

	protected String getFTP_SERVER_VIRTUAL_PATH() {
		return FTP_SERVER_VIRTUAL_PATH;
	}

	protected String getFTP_SERVER_ADDRESS() {
		return FTP_SERVER_ADDRESS;
	}

	protected int getFTP_SERVER_PORT() {
		return FTP_SERVER_PORT;
	}

	protected String getFTP_SERVER_USERNAME() {
		return FTP_SERVER_USERNAME;
	}

	public String getFTP_SERVER_PASSWORD() {
		return FTP_SERVER_PASSWORD;
	}

}
