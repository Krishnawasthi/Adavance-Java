package com.student.data.mgt.model;

import jakarta.persistence.AttributeConverter;

public class BooleanToStirngConverter implements AttributeConverter<Boolean, String> {

	@Override
	public String convertToDatabaseColumn(Boolean aBoolean) {
		
		if(aBoolean == null) return null;
		//return aBoolean ? "yes" : "no";
		
		if(aBoolean) {
			return "yes";
		}
		return "no";
	}

	@Override
	public Boolean convertToEntityAttribute(String s) {
		  if (s == null) return null;

		    if (s.equalsIgnoreCase("yes")) {
		        return true;
		    } else if (s.equalsIgnoreCase("no")) {
		        return false;
		    }

		    throw new IllegalArgumentException("Invalid value: " + s);
	
	
	}
}
