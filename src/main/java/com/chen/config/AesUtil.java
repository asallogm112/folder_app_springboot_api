package com.chen.config;

import cn.hutool.Hutool;
import cn.hutool.crypto.symmetric.AES;
import org.springframework.util.StringUtils;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

public class AesUtil {
    
    //	public final static String key = "folder-app-20200520-v1.0";
    public final static String key1 = "folder-app-20220604-v1.0";
	public final static String key = "123456789abcdefg";
	
	public static HashMap<String, String> parseParam(String param) {
        
        HashMap<String, String> params_map = new HashMap<>();
        
        if (StringUtils.isEmpty(param)) {
            return params_map;
        }
        
        param = param.replace("?", "");
        String[] split = param.split("&");
        
        for (String s : split) {
            String[] kv = s.split("=");
            if (kv != null && kv.length == 2) {
                params_map.put(kv[0], kv[1]);
            }
        }
        return params_map;
    }
    
    //验证 token
    public static boolean verifyToken(String verify) {
        Hutool.getAllUtils();
        
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date now = calendar.getTime();
        
        String nowStr = dateFormat.format(now);
        nowStr = encrypt(nowStr);
        if (nowStr != null && nowStr.equals(verify)) {
            return true;
        }
        
        calendar.add(Calendar.MILLISECOND, 30 * 1000);
        Date bofore = calendar.getTime();
        String boforeStr = dateFormat.format(bofore);
        if (boforeStr != null && boforeStr.equals(verify)) {
            return true;
        }
        return false;
    }
    
    // 加密
    public static String encrypt(String plainText) {
        
        try {
            byte[] raw = key.getBytes("UTF-8");
            SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");// "算法/模式/补码方式"
            cipher.init(Cipher.ENCRYPT_MODE, skeySpec);
            byte[] encrypted = cipher.doFinal(plainText.getBytes("utf-8"));
            return Base64.getEncoder().encodeToString(encrypted);// 此处使用BASE64做转码功能，同时能起到2次加密的作用。
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // 解密
    public static String decrypt(String plainText) {
        try {
            byte[] raw = key.getBytes("UTF-8");
            SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, skeySpec);
            byte[] encrypted = Base64.getDecoder().decode(plainText);// 先用base64解密
            
            byte[] original = cipher.doFinal(encrypted);
            String originalString = new String(original, "utf-8");
            return originalString;
            
        } catch (Exception ex) {
            return null;
        }
    }
    
    public static String md5(String plainText) throws Exception {
        
        byte[] secretBytes = null;
        secretBytes = MessageDigest.getInstance("MD5").digest(plainText.getBytes());
        String md5code = new BigInteger(1, secretBytes).toString(16);
        for (int i = 0; i < 32 - md5code.length(); i++) {
            md5code = "0" + md5code;
        }
        return md5code;
    }
    
    public static void main(String[] args) {
	
		System.err.println(encrypt("qq"));
		SecretKeySpec key = new SecretKeySpec("123456789abcdefg".getBytes(StandardCharsets.UTF_8), "AES");
        System.err.println(new AES(key).encryptBase64("qq"));
    }
}
