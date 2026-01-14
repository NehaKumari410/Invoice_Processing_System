package com.invoiceprocessing.server.services;

import com.invoiceprocessing.server.dao.InvoiceDao;
import com.invoiceprocessing.server.model.Invoice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service      //we have to tell spring boot that its an object so that it creats its bean(object) and inject it
public class InvoiceServiceImpl implements InvoiceService{

    @Autowired
     InvoiceDao invoiceDao;  // here we have imported Invoicedao
    @Override
    public Invoice addInvoice(Invoice invoice) {

        // to save this invoice in database we need to use the concept of DAO
        //Dao is data access object with the help of which we save object or data in database so we have to make with the name dao
       //jpa has inbuilt methods and is written inside  InvoiceDao so we will here call those inbuilt methods to save data in database

        invoiceDao.save(invoice);
        return invoice;  //it will save the invoice in database

        /* in application.properties - here we have to add configurations of mysql(means informations about database) and hibernet */
    }
}
