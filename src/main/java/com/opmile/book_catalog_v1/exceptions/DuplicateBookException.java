package com.opmile.book_catalog_v1.exceptions;

public class DuplicateBookException extends RuntimeException {
  public DuplicateBookException(String message) {
    super(message);
  }
}
