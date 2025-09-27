package com.opmile.book_catalog_v1.service.validate;

import com.opmile.book_catalog_v1.dto.book.IBookData;

public interface BookValidationStrategy {

    void validate(IBookData dto);

}
