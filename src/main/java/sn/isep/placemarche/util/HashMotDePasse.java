package sn.isep.placemarche.util;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class HashMotDePasse {

    private static final int ITERATIONS = 210000;
    private static final int LONGUEUR_CLE = 256;

    public static String hacher(String motDePasse) {

        try {
            byte[] sel = new byte[16];
            new SecureRandom().nextBytes(sel);

            KeySpec spec = new PBEKeySpec(
                motDePasse.toCharArray(),
                sel,
                ITERATIONS,
                LONGUEUR_CLE
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return "PBKDF2WithHmacSHA256$"
                + ITERATIONS + "$"
                + Base64.getEncoder().encodeToString(sel) + "$"
                + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new IllegalStateException(
                "Erreur lors du hachage du mot de passe.", e
            );
        }
    }

    public static boolean verifier(String motDePasse, String hashEnregistre) {

        try {
            String[] parties = hashEnregistre.split("\\$");

            if (parties.length != 4
                    || !parties[0].equals("PBKDF2WithHmacSHA256")) {
                return false;
            }

            int iterations = Integer.parseInt(parties[1]);
            byte[] sel = Base64.getDecoder().decode(parties[2]);
            byte[] hashOriginal = Base64.getDecoder().decode(parties[3]);

            KeySpec spec = new PBEKeySpec(
                motDePasse.toCharArray(),
                sel,
                iterations,
                hashOriginal.length * 8
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] nouveauHash = factory.generateSecret(spec).getEncoded();

            return MessageDigest.isEqual(hashOriginal, nouveauHash);

        } catch (Exception e) {
            return false;
        }
    }
}