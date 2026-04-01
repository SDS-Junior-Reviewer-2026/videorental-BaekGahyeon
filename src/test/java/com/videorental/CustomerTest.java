package com.videorental;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CustomerTest {
    @Test
    void returnNewCustomer() {
        Customer customer = new Customer("gahyeon");
        Assertions.assertNotNull(customer);
    }

    @Test
    void statementForNoRental(){
        //arrange
        Customer customer = new Customer("gahyeon");
        //act
        String statement = customer.statement();
        //assert
        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "Amount owed is 0.0\n" +
                "You earned 0 frequent renter pointers",statement);
    }

    @Test
    void statementForRegularMovieRentalForLessThan3Days(){
        //arrange
        Customer customer = new Customer("gahyeon");
        Movie movie = new Movie("title",Movie.REGULAR);
        int daysRented = 2;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        //act
        String receipt = customer.statement();//영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t2.0(title)\n" +
                "Amount owed is 2.0\n" +
                "You earned 1 frequent renter pointers",receipt);
    }

    @Test
    void statementForRegularMovieRentalForMoreThan2Days(){
        //arrange
        Customer customer = new Customer("gahyeon");
        Movie movie = new Movie("title",Movie.REGULAR);
        int daysRented = 3;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        //act
        String receipt = customer.statement();//영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t3.5(title)\n" +
                "Amount owed is 3.5\n" +
                "You earned 1 frequent renter pointers",receipt);
    }
    @Test
    void statementForNewReleaseMovie(){
        //arrange
        Customer customer = new Customer("gahyeon");
        Movie movie = new Movie("title",Movie.NEW_RELEASE);
        int daysRented = 1;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        //act
        String receipt = customer.statement();//영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t3.0(title)\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter pointers",receipt);

    }
    @Test
    void statementForChildrensMovieRentalMoreThan3Days(){
        //arrange
        Customer customer = new Customer("gahyeon");
        Movie movie = new Movie("title",Movie.CHILDRENS);
        int daysRented = 4;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        //act
        String receipt = customer.statement();//영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t3.0(title)\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter pointers",receipt);
    }


    @Test
    void statementForChildrensMovieRentalLessThan4Days(){
        //arrange
        Customer customer = new Customer("gahyeon");
        Movie movie = new Movie("title",Movie.CHILDRENS);
        int daysRented = 3;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        //act
        String receipt = customer.statement();//영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t1.5(title)\n" +
                "Amount owed is 1.5\n" +
                "You earned 1 frequent renter pointers",receipt);

    }

    @Test
    void statementForNewReleaseMovieRentalMoreThan1Day(){
        //arrange
        Customer customer = new Customer("gahyeon");
        Movie movie = new Movie("title",Movie.NEW_RELEASE);
        int daysRented = 2;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        //act
        String receipt = customer.statement();//영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t6.0(title)\n" +
                "Amount owed is 6.0\n" +
                "You earned 2 frequent renter pointers",receipt);

    }
    @Test
    void statementForFewMovieRental(){
        //arrange
        Customer customer = new Customer("gahyeon");
        Movie regularMovie = new Movie("title",Movie.REGULAR);
        Movie newReleaseMovie = new Movie("title",Movie.NEW_RELEASE);
        Movie childrensMovie = new Movie("title",Movie.CHILDRENS);
        customer.addRental(new Rental(regularMovie, 1));
        customer.addRental(new Rental(newReleaseMovie, 4));
        customer.addRental(new Rental(childrensMovie, 2));

        //act
        String receipt = customer.statement();//영수증

        Assertions.assertEquals("Rental Record for gahyeon\n" +
                "\t2.0(title)\n" +
                "\t12.0(title)\n" +
                "\t1.5(title)\n" +
                "Amount owed is 15.5\n" +
                "You earned 4 frequent renter pointers",receipt);

    }
}
