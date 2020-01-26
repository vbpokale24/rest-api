package com.org.utils;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.org.service.business.errorhandling.exception.BadRequestException;
import com.org.service.interfaces.IMessages;

import io.jsonwebtoken.Claims;

@Component
public class ValidateToken {

	
	@Autowired
	private IMessages messages;
	
	public boolean judgeToken(HttpServletRequest request) {
        String token = request.getHeader("Authorization");       
        if (token == null) {
        	
        	throw new BadRequestException(BadRequestException.INVALID_FIELDS,null, messages, "");
            //throw new BadRequestException(HttpStatus.BAD_REQUEST, "Token expired or Invalid",null);
        }else {
        Claims claims = new JWTUtils().decodeJWT(token);
        // need to write the time validation
        if(claims.getIssuer().equals("Admin")) {
        	return true;
        }else {
        	throw new BadRequestException(BadRequestException.INVALID_FIELDS,null, messages, "");
        }
    }		
	}
}
