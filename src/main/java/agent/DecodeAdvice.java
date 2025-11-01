package agent;

import net.bytebuddy.asm.Advice;

import java.util.Base64;
import java.util.Properties;

public class DecodeAdvice {

    @Advice.OnMethodExit
    public static void afterLoad(@Advice.This Properties props) {
        try {
            System.out.println("afterLoad");
            for (String key : props.stringPropertyNames()) {
                String value = props.getProperty(key);
                if (value != null && value.startsWith("ENC(") && value.endsWith(")")) {
                    // here comes the decryption - for demo just use base64 but could be any aes or other enc method
                    String encoded = value.substring(4, value.length() - 1);
                    String decoded = new String(Base64.getDecoder().decode(encoded));
                    props.setProperty(key, decoded);
                    System.out.println("[DecodeAgent] Decoded property: " + key);
                }
            }
        } catch (Exception e) {
            System.err.println("[DecodeAgent] Error decoding properties: " + e);
        }
    }
}
