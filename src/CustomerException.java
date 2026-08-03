class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}


class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}


class OrderNotFoundException extends Exception {
    public OrderNotFoundException(String message) {
        super(message);
    }
}