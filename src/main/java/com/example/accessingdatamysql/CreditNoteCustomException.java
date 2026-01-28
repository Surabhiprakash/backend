package com.example.accessingdatamysql;

public class CreditNoteCustomException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7414222467066168103L;

	
	public CreditNoteCustomException(String creditNote) {
        super(creditNote);
    }
}
