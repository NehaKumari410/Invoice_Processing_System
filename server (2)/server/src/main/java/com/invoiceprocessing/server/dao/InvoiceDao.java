package com.invoiceprocessing.server.dao;

import com.invoiceprocessing.server.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceDao extends JpaRepository<Invoice , Long> {

    /* so we need to save data in mysql so we need make dao of mysql */
    //so this interface will save data in mysql
    /* so we use Hibernate to write mysql queries and for hibernet we have added a Jpa dependecy
     ie "java Persistent Api"*/
    /*so jpa dependency has a interface which we need to implement here so that we can use jpa */
    /* one interface does not implements other interface but it extends so here we have used extends keyword*/
    /* Jpa repository take two thing first is model here Invoice and primary key/id  ka data type here long */
    /*here we are going to use the by default methods of jpa */
    /*here we need to table where our data will save and we don't need to create
    table manually use jpa annotation we can do it*/

}
