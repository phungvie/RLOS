package vn.com.vrb.sha256;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

public class DigitalSignature {

	private static final String KEY_ALGORITHM = "RSA";
//	private static final String CHARSET_NAME = "UTF-8";
	private static final String SIGN_ALGORITHM = "SHA1withRSA";

	public static String sign( String message,String privateKeyPem) {
        try {
            // B1: LÃ m sáº¡ch PEM
            String cleanPem = privateKeyPem
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s", "");

            // B2: Táº¡o PrivateKey
            byte[] keyBytes = Base64.getDecoder().decode(cleanPem);
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
            PrivateKey privateKey = keyFactory.generatePrivate(keySpec);

            // B3: KÃ½ sá»‘
            Signature signature = Signature.getInstance(SIGN_ALGORITHM);
            signature.initSign(privateKey);
            signature.update(message.getBytes(StandardCharsets.UTF_8));

            byte[] signedBytes = signature.sign();

            // B4: Tráº£ vá»� Base64
            return Base64.getEncoder().encodeToString(signedBytes);

        } catch (Exception e) {
            // âš  ACE khÃ´ng thÃ­ch throw exception â†’ tráº£ lá»—i dáº¡ng String
            return "ERROR_SIGN_VNPAY:" + e.getClass().getSimpleName() + ":" + e.getMessage();
        }
    }
}