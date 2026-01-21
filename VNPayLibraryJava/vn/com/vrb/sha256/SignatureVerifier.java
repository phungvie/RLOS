package vn.com.vrb.sha256;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class SignatureVerifier {

    private static final String KEY_ALGORITHM = "RSA";
    private static final String SIGN_ALGORITHM = "SHA1withRSA";

    /**
     * @param message       Chuỗi dữ liệu gốc đã ký
     * @param signatureB64 Chữ ký Base64
     * @param publicKeyPem Public key PEM (BEGIN PUBLIC KEY)
     */
    public static String verify(
            String message,
            String signatureB64,
            String publicKeyPem) {

        try {
            // B1: Làm sạch public key PEM
            String cleanKey = publicKeyPem
                    .replace("-----BEGIN PUBLIC KEY-----", "")
                    .replace("-----END PUBLIC KEY-----", "")
                    .replaceAll("\\s", "");

            byte[] keyBytes = Base64.getDecoder().decode(cleanKey);

            // B2: Tạo PublicKey (X509)
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
            PublicKey publicKey = keyFactory.generatePublic(keySpec);

            // B3: Verify chữ ký (SHA1withRSA)
            Signature signature = Signature.getInstance(SIGN_ALGORITHM);
            signature.initVerify(publicKey);
            signature.update(message.getBytes(StandardCharsets.UTF_8));

            byte[] signBytes = Base64.getDecoder().decode(signatureB64);
            boolean valid = signature.verify(signBytes);

            return valid ? "OK" : "ERROR_INVALID_SIGNATURE";

        } catch (Exception e) {
            return "ERROR_VERIFY_SHA1:" +
                    e.getClass().getSimpleName() + ":" + e.getMessage();
        }
    }
}
