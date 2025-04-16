package vn.paytech.provider.gateway.utils;

import com.google.common.base.Strings;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang.StringUtils;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;

public class EvnbacUtils {
	private static String salt = "hywebpg5";

    private static String mode = "ECB";//"CBC";

    private static String padding = "NoPadding";//"PKCS5Padding";

    public static String EncryptBank(String msg, String key) throws Exception {
        if (Strings.isNullOrEmpty(msg) || "null".equals(msg)) return "";

        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(key.getBytes("UTF-8"));
        byte[] keyBytes = Arrays.copyOf(hash, 24);
        for (int j = 0, k = 16; j < 8; ) {
            keyBytes[k++] = keyBytes[j++];
        }
        SecretKeySpec skey = new SecretKeySpec(keyBytes, "DESede");
        byte[] plainBytes = msg.getBytes("UTF-8");
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        IvParameterSpec ivspec = new IvParameterSpec(salt.getBytes());
        if ("CBC".equals(mode)) {
            cipher.init(Cipher.ENCRYPT_MODE, skey, ivspec);
        } else {
            cipher.init(Cipher.ENCRYPT_MODE, skey);
        }
        byte[] cipherText = cipher.doFinal(plainBytes);
        return byte2hex(cipherText);
    }
    
    public static String EncryptBank2(String msg, String key) throws Exception {
    	return msg;
    }

    public static String DecryptBank(String msg, String key) throws Exception {
        if (Strings.isNullOrEmpty(msg) || "null".equals(msg)) return "";
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(key.getBytes("UTF-8"));
        byte[] keyBytes = Arrays.copyOf(hash, 24);
        for (int j = 0, k = 16; j < 8; ) {
            keyBytes[k++] = keyBytes[j++];
        }
        SecretKeySpec skey = new SecretKeySpec(keyBytes, "DESede");
        byte[] inPut = hex2byte(msg);
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        IvParameterSpec ivspec = new IvParameterSpec(salt.getBytes());
        if ("CBC".equals(mode)) {
            cipher.init(Cipher.DECRYPT_MODE, skey, ivspec);
        } else {
            cipher.init(Cipher.DECRYPT_MODE, skey);
        }
        byte[] output = cipher.doFinal(inPut);
        return new String(removePadding(output));
    }

    public static String SplitString(String a, String position) {
        String[] item = a.substring(1, a.length() - 1).split("\\]\\[");
        return item[Integer.parseInt(position)];
    }

    /**
     * DESMAC.
     *
     * @param msg the msg
     * @param k   the key
     * @return the string
     * @throws NoSuchAlgorithmException           the no such algorithm exception
     * @throws NoSuchPaddingException             the no such padding exception
     * @throws InvalidKeyException                the invalid key exception
     * @throws InvalidAlgorithmParameterException the invalid algorithm parameter exception
     * @throws IllegalBlockSizeException          the illegal block size exception
     * @throws BadPaddingException                the bad padding exception
     * @throws InvalidKeySpecException
     */
    public static String DESMACOld(String msg, String k, String type) throws Exception {
        SecretKeySpec skey = getKey(k, type);
        msg = sha1(msg);
        byte[] mgsByte = macPadding(msg);
        String encMode = type + "/" + mode + "/" + padding;
        Cipher cipher = Cipher.getInstance(encMode);
        IvParameterSpec ivspec = new IvParameterSpec(salt.getBytes());
        if ("CBC".equals(mode)) {
            cipher.init(Cipher.ENCRYPT_MODE, skey, ivspec);
        } else {
            cipher.init(Cipher.ENCRYPT_MODE, skey);
        }
        byte[] cipherText = cipher.doFinal(mgsByte);

        return byte2hex(cipherText);
    }


    public static String DESMAC(String msg, String key, String type) throws Exception {
    	if(StringUtils.isEmpty(type)) {
    		type = mode;
    	}
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(key.getBytes("UTF-8"));
        byte[] keyBytes = Arrays.copyOf(hash, 24);
        for (int j = 0, k = 16; j < 8; ) {
            keyBytes[k++] = keyBytes[j++];
        }
        SecretKeySpec skey = new SecretKeySpec(keyBytes, type);
        msg = sha1(msg);
        byte[] mgsByte = macPadding(msg);
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        IvParameterSpec ivspec = new IvParameterSpec(salt.getBytes());
        if ("CBC".equals(mode)) {
            cipher.init(Cipher.ENCRYPT_MODE, skey, ivspec);
        } else {
            cipher.init(Cipher.ENCRYPT_MODE, skey);
        }
        byte[] cipherText = cipher.doFinal(mgsByte);
        return byte2hex(cipherText);
    }

    public static String sha1(String data) throws Exception {
        {
            try {
                return DigestUtils.shaHex(data).toUpperCase();
            } catch (Exception ex) {
                throw new Exception("SHA-1: " + ex.toString());
            }
        }
    }

    /**
     * Byte2hex.
     *
     * @param b the b
     * @return the string
     */
    static String byte2hex(byte[] b) {
        String hs = "";
        String stmp = "";
        for (int n = 0; n < b.length; n++) {
            stmp = (Integer.toHexString(b[n] & 0XFF));

            if (stmp.length() == 1) {
                hs = hs + "0" + stmp;
            } else {
                hs = hs + stmp;
            }

            if (n < (b.length - 1)) {
                hs = hs + "";
            }
        }
        return hs.toUpperCase();
    }

    /**
     * Byte2hex1.
     *
     * @param b the b
     * @return the string
     */
    String byte2hex1(byte[] b) {
        String hs = "";
        String stmp = "";
        for (int n = b.length - 16; n < b.length - 8; n++) {
            stmp = (Integer.toHexString(b[n] & 0XFF));

            if (stmp.length() == 1) {
                hs = hs + "0" + stmp;
            } else {
                hs = hs + stmp;
            }

            if (n < (b.length - 1)) {
                hs = hs + "";
            }
        }
        return hs.toUpperCase();
    }

    /**
     * Byte2hex_24.
     *
     * @param b the b
     * @return the string
     */
    String byte2hex_24(byte[] b) {
        String hs = "";
        String stmp = "";
        for (int n = b.length - 32; n < b.length - 8; n++) {
            stmp = (Integer.toHexString(b[n] & 0XFF));
            if (stmp.length() == 1) {
                hs = hs + "0" + stmp;
            } else {
                hs = hs + stmp;
            }

            if (n < b.length - 1) {
                hs = hs + "";
            }
        }
        return hs.toUpperCase();
    }

    /**
     * Byte2hex_24_en.
     *
     * @param b the b
     * @return the string
     */
    String byte2hex_24_en(byte[] b) {
        String hs = "";
        String stmp = "";
        for (int n = b.length - 24; n < b.length; n++) {
            stmp = (Integer.toHexString(b[n] & 0XFF));
            if (stmp.length() == 1) {
                hs = hs + "0" + stmp;
            } else {
                hs = hs + stmp;
            }
            if (n < (b.length - 1)) {
                hs = hs + "";
            }
        }
        return hs.toUpperCase();
    }

    public String byte2hex2(byte[] b) {
        String hs = "";
        String stmp = "";
        for (int n = 0; n < b.length; n++) {
            stmp = Integer.toHexString(b[n] & 0XFF);

            if (stmp.length() == 1) {
                hs = hs + "0" + stmp;
            } else {
                hs = hs + stmp;
            }

            if (n < (b.length - 1)) {
                hs = hs + "";
            }
        }
        return hs.toUpperCase();
    }

    /**
     * Hex2byte.
     *
     * @param hex the hex
     * @return the byte[]
     * @throws IllegalArgumentException the illegal argument exception
     */
    static byte[] hex2byte(String hex) throws IllegalArgumentException {
        if ((hex.length() % 2) != 0) {
            throw new IllegalArgumentException();
        }
        char[] arr = hex.toCharArray();
        byte[] b = new byte[hex.length() / 2];

        for (int i = 0, j = 0, l = hex.length(); i < l; i++, j++) {
            String swap = "" + arr[i++] + arr[i];
            int byteint = Integer.parseInt(swap, 16) & 0xFF;
            b[j] = new Integer(byteint).byteValue();
        }
        return b;
    }

    private static String padding(String str) throws Exception {
        System.out.println(str.length());
        byte[] oldByteArray = str.getBytes();
        int numberToPad = 8 - oldByteArray.length % 8;
        byte[] newByteArray = new byte[oldByteArray.length + numberToPad];
        System.arraycopy(oldByteArray, 0, newByteArray, 0, oldByteArray.length);
        for (int i = oldByteArray.length; i < newByteArray.length; ++i) {
            newByteArray[i] = 0;
        }
        return new String(newByteArray);
    }

    private byte[] hex2packbyte(String s) {
        int ii = 0;
        int sif = 0;
        try {

            if (null != s && s.length() > 0) {
                int offset = 0;
                int len = s.length();
                byte[] b = s.getBytes();
                byte[] d = new byte[len];
                for (int i = 0; i < len * 2; i++) {
                    ii = i;
                    int shift = i % 2 == 1 ? 0 : 4;
                    sif = shift;
                    d[i >> 1] |= Character.digit((char) b[offset + i], 16) << shift;
                }
                return d;
            }
        } catch (Exception e) {
            System.out.println(ii);
            System.out.println(sif);
        }
        return null;
    }

    public static byte[] hexStringToByteArray(String s) {
        int len = s.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
                    + Character.digit(s.charAt(i + 1), 16));
        }
        return data;
    }


    private static byte[] macPadding(String str) {
        byte[] oldByteArray = hexStringToByteArray(str);
        int numberToPad = 8 - oldByteArray.length % 8;
        byte[] newByteArray = new byte[oldByteArray.length + numberToPad];
        System.arraycopy(oldByteArray, 0, newByteArray, 0, oldByteArray.length);
        for (int i = oldByteArray.length; i < newByteArray.length; ++i) {
            newByteArray[i] = 0;
        }
        return newByteArray;
    }

    private static byte[] removePadding(byte[] oldByteArray) {
        int numberPaded = 0;
        for (int i = oldByteArray.length; i >= 0; --i) {
            if (oldByteArray[(i - 1)] != 0) {
                numberPaded = oldByteArray.length - i;
                break;
            }
        }

        byte[] newByteArray = new byte[oldByteArray.length - numberPaded];
        System.arraycopy(oldByteArray, 0, newByteArray, 0, newByteArray.length);

        return newByteArray;
    }

    /**
     * Gets the key.
     *
     * @param keys the keys
     * @param mode the mode
     * @return the key
     */
    private static SecretKeySpec getKey(String keys, String mode) {
        SecretKeySpec pass = null;
        pass = new SecretKeySpec(keys.getBytes(), mode);
        return pass;
    }
    
    public static void main(String[] args) throws Exception {
    	String input = "hallo";
		System.out.println("input: " + input);
		
		String inputEncrypt = EvnbacUtils.EncryptBank(input, "jPXpvDZISs7B8tte1qPu2hWd");
		System.out.println("inputEncrypt: " + inputEncrypt);
		
		String outPut = EvnbacUtils.DecryptBank(inputEncrypt, "jPXpvDZISs7B8tte1qPu2hWd");
		System.out.println("outPut: " + outPut);
	}
}
