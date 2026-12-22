package one.digitalinnovation.beerstock.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BeerStockExceededException extends Exception {

    public BeerStockExceededException(Long id, int quantity) {
        super(String.format("Beer with ID %s: quantity %s exceeds the stock limits (below zero or above max capacity)", id, quantity));
    }
}
