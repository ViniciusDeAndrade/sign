package br.com.sign.config.security


import br.com.sign.model.Client
import org.springframework.security.core.Authentication
import org.springframework.stereotype.Service
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import org.springframework.beans.factory.annotation.Value
import java.util.*

@Service
class TokenService (
    @Value("\${jwt.secret}") private val secret: String,
    @Value("\${jwt.expiration}") private val expiration: Long
){
    fun createToken(authentication: Authentication): String {
        val logged = authentication.principal as Client
        val today = Date()
        val expirationDate = Date(today.time + expiration)
        return Jwts.builder()
                .setIssuer("sign-api")
                .setSubject(logged.id.toString())
                .setIssuedAt(today)
                .setExpiration(expirationDate)
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact()
    }

    fun isTokenValid(token: String?): Boolean =
        try {
            Jwts.parser().setSigningKey(secret).parseClaimsJws(token)
            true
        }catch (ex: Exception){
            false
        }

    fun getUserId(token: String): Long = Jwts.parser()
            .setSigningKey(secret)
            .parseClaimsJws(token)
            .body.subject.toLong()

}
