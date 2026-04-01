package com.videorental;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CustomerTest {
    public static final String NAME = "gahyeon";
    public static final String TITLE = "title";
    Customer customer = new Customer(NAME);
    @Test
    void returnNewCustomer() {
        Assertions.assertNotNull(customer);
    }

    @Test
    void statementForNoRental(){

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "Amount owed is 0.0\n" +
                "You earned 0 frequent renter pointers", customer.statement());
    }

    private Rental createRentalFor(int daysRented,int priceCode) {
        Movie movie = getMovie(priceCode);
        return new Rental(movie, daysRented);
    }
    private Movie getMovie(int priceCode) {
        switch (priceCode) {
            case Movie.REGULAR:
                return new RegularMovie(TITLE);
            case Movie.NEW_RELEASE:
                return new NewReleaseMovie(TITLE);
            case Movie.CHILDRENS:
                return new ChildrenMovie(TITLE);
            default:
                return null;
        }
    }
    @Test
    void statementForRegularMovieRentalForLessThan3Days(){

        customer.addRental(createRentalFor(2, Movie.REGULAR));

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t2.0(title)\n" +
                "Amount owed is 2.0\n" +
                "You earned 1 frequent renter pointers",customer.statement());
    }

    @Test
    void statementForRegularMovieRentalForMoreThan2Days(){
        //arrange
        customer.addRental(createRentalFor(3, Movie.REGULAR));

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t3.5(title)\n" +
                "Amount owed is 3.5\n" +
                "You earned 1 frequent renter pointers", customer.statement());
    }
    @Test
    void statementForNewReleaseMovie(){
        //arrange

        customer.addRental(createRentalFor(1, Movie.NEW_RELEASE));

        //act
        //영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t3.0(title)\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter pointers", customer.statement());

    }
    @Test
    void statementForChildrensMovieRentalMoreThan3Days(){
        //arrange
        customer.addRental(createRentalFor(4, Movie.CHILDRENS));

        //act
        //영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t3.0(title)\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter pointers", customer.statement());
    }


    @Test
    void statementForChildrensMovieRentalLessThan4Days(){
        //arrange
        customer.addRental(createRentalFor(3, Movie.CHILDRENS));


        //act
        //영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t1.5(title)\n" +
                "Amount owed is 1.5\n" +
                "You earned 1 frequent renter pointers", customer.statement());

    }

    @Test
    void statementForNewReleaseMovieRentalMoreThan1Day(){
        //arrange
        customer.addRental(createRentalFor(2, Movie.NEW_RELEASE));


        //act
        //영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t6.0(title)\n" +
                "Amount owed is 6.0\n" +
                "You earned 2 frequent renter pointers", customer.statement());

    }
    @Test
    void statementForFewMovieRental(){
        //arrange
        customer.addRental(createRentalFor(1, Movie.REGULAR));
        customer.addRental(createRentalFor(4, Movie.NEW_RELEASE));
        customer.addRental(createRentalFor(2, Movie.CHILDRENS));

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t2.0(title)\n" +
                "\t12.0(title)\n" +
                "\t1.5(title)\n" +
                "Amount owed is 15.5\n" +
                "You earned 4 frequent renter pointers", customer.statement());

    }

    @Test
    void movieSetPriceCode(){
        Movie movie = getMovie(Movie.NEW_RELEASE);
        Rental rental = new Rental(movie, 2);
        customer.addRental(rental);

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t6.0(title)\n" +
                "Amount owed is 6.0\n" +
                "You earned 2 frequent renter pointers", customer.statement());
        movie.setPriceCode(Movie.REGULAR);

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t2.0(title)\n" +
                "Amount owed is 2.0\n" +
                "You earned 1 frequent renter pointers",customer.statement());

    }
}
