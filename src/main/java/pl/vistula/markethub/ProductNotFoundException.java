package pl.vistula.markethub;
public class ProductNotFoundException extends RuntimeException { public ProductNotFoundException(Long id){super("Product "+id+" was not found");} }
