package br.com.fiap.petcare360_java.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {

	private final SecretKey secretKey;
	private final Integer expirationMinutes;

	public JwtService(
			@Value("${petcare360.jwt.secret}") String secret,
			@Value("${petcare360.jwt.expiration-minutes}") Integer expirationMinutes) {
		this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		this.expirationMinutes = expirationMinutes;
	}

	public String generateToken(String username) {
		Date now = new Date();
		Date expiresAt = new Date(now.getTime() + (1000L * 60L * expirationMinutes));

		return Jwts.builder()
				.subject(username)
				.issuedAt(now)
				.expiration(expiresAt)
				.signWith(secretKey)
				.compact();
	}

	public String extractUsername(String token) {
		try {
			return Jwts.parser()
					.verifyWith(secretKey)
					.build()
					.parseSignedClaims(token)
					.getPayload()
					.getSubject();
		} catch (Exception ex) {
			return null;
		}
	}

	public boolean isValid(String token) {
		try {
			Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}
