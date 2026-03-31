package com.lpu.order_service.dto;

public class BookDto {
	private int bookId;
	private int quantity;
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public BookDto() {
		super();
	}
	public BookDto(int book_id, int quantity) {
		super();
		this.bookId = book_id;
		this.quantity = quantity;
	}
	
}
