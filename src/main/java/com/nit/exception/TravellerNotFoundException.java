package com.nit.exception;

import java.util.function.Supplier;

public class TravellerNotFoundException extends RuntimeException {

	public TravellerNotFoundException() {
		super();
	}
	
	public TravellerNotFoundException(String msg) {
		super(msg);
	}

}
