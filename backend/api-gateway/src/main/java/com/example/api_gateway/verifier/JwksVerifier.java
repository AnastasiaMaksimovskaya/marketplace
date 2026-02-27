package com.example.api_gateway.verifier;

import com.example.api_gateway.properties.JwksProperties;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.jwk.source.RemoteJWKSet;
import com.nimbusds.jose.proc.SecurityContext;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.proc.ConfigurableJWTProcessor;
import com.nimbusds.jwt.proc.DefaultJWTProcessor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

import java.net.MalformedURLException;
import java.net.URL;

@Component
@EnableConfigurationProperties(JwksProperties.class)
public class JwksVerifier {

    private final JwksProperties jwksProperties;

    private final ConfigurableJWTProcessor<SecurityContext> jwtProcessor;

    public JwksVerifier(JwksProperties jwksProperties) throws MalformedURLException {
        this.jwksProperties = jwksProperties;
        jwtProcessor = new DefaultJWTProcessor<>();
        URL jwksUrl = new URL(jwksProperties.getJwksUri());
        JWKSource<SecurityContext> keySource = new RemoteJWKSet<>(jwksUrl);

        jwtProcessor.setJWSKeySelector(
                new com.nimbusds.jose.proc.JWSVerificationKeySelector<>(
                        com.nimbusds.jose.JWSAlgorithm.RS256, keySource
                )
        );
    }

    public JWTClaimsSet verifyAndGetClaims(String token) {
        try {
            return jwtProcessor.process(token, null);
        } catch (Exception e) {
            return null;
        }
    }
}
