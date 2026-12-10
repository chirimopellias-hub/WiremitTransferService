package com.chirimo.wiremitbackend.JwtSecretKey;

import java.security.SecureRandom;
import java.util.Base64;

/*Using SSL openssl rand -base64 48*/
/*
 Geneate Directly in Powershell

 $bytes = New-Object byte[] 48
 $rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
 $rng.GetBytes($bytes)
 $secret = [Convert]::ToBase64String($bytes)
 $rng.Dispose()

 Write-Output "JWT_SECRET=$secret"
*/

//Using java
public class JwtSecretGenerator {
    static void main(String[] args) {

        byte[] secret = new byte[48];

        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(secret);

        String jwtSecret = Base64.getEncoder()
                .encodeToString(secret);

        System.out.println("JWT_SECRET=" + jwtSecret);
    }
}