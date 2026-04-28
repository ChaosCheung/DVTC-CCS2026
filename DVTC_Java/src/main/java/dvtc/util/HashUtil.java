package dvtc.util;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Collection;

public final class HashUtil {
    private HashUtil() {}

    public static BigInteger hashToZp(BigInteger p, String domain, String... values) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(domain.getBytes(StandardCharsets.UTF_8));
            digest.update((byte) 0x00);
            for (String value : values) {
                digest.update(value.getBytes(StandardCharsets.UTF_8));
                digest.update((byte) 0x1f);
            }
            return new BigInteger(1, digest.digest()).mod(p);
        } catch (Exception e) {
            throw new IllegalStateException("SHA-256 is unavailable", e);
        }
    }

    public static String joinEncodings(Collection<String> encodings) {
        StringBuilder sb = new StringBuilder();
        for (String x : encodings) sb.append(x).append('|');
        return sb.toString();
    }
}
