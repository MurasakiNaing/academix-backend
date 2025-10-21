package com.academix.lms.auth;

import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final String SECRET_KEY = "ac1981b64ac36c3483999f01aa51ec0c0e719e3c2aa3d363a24a014c81c06f21fda17c4a4fef4781cd2425808aa67e363b330cc0c6bed3b129c3d8b085e5db2ca86bf515e418ab4bf4a1b1914b26ad7eebaf44664701d0f56cb4f1c316e94ac5ff9aec55dd0e3b28190fc08e09242f415d623ad6e44fcb67c62369d2cbcc13652ddd11815c4835c087cedfee83f350498d69b4cc3564fa3d8bec411429b3ac126e3f00304c8474fcd951b24d92c62bed2640925a597e42f2510ac102440552907595e8465f0ab284313f3169b86366835d844732453005188b76dea55c20f248ab9ed4759b5b944e1b9a7bcbdefff4b15ac4df710824a7905b2dcbf5eaa2371e";

	public String extractUsername(String token) {
		return extractClaims(token, Claims::getSubject);
	}

	public Date extractExpiration(String token) {
		return extractClaims(token, Claims::getExpiration);
	}

	public String generateToken(UserDetails userDetails) {
		return Jwts.builder().subject(userDetails.getUsername()).issuedAt(new Date(System.currentTimeMillis())).claim("role", userDetails.getAuthorities().toString())
				.expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)).signWith(getSecretKey()).compact();
	}

	public Boolean validateToken(String token, UserDetails userDetails) {
		var username = extractUsername(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}

	public <T> T extractClaims(String token, Function<Claims, T> claimsResolver) {
		Claims claims = extractAllClaims(token);
		return claimsResolver.apply(claims);
	}

	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}

	private Claims extractAllClaims(String token) {
		return Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token).getPayload();
	}

	private SecretKey getSecretKey() {
		byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(keyBytes);
	}
}
