package com.manjeet.security;

import java.util.Base64;
import java.util.Base64.Encoder;

public class PwdSecuritySerice {
	
	public String encode(String text) {
		
		Encoder encoder = Base64.getEncoder();
		String encodetostring = encoder.encodeToString(text.getBytes());
		
		return encodetostring;
	}

}
