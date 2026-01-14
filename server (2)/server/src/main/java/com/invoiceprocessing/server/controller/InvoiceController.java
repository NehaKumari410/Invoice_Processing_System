package com.invoiceprocessing.server.controller;


//In spring boot we wrok on mvc model ie the frontend that we have made is view and controller is used to handle api
//so here we are going to handle our apis, so here we have to tell the spring boot that its a controller for that we have to add anotation that is Restcontroller

import com.invoiceprocessing.server.model.Invoice;
import com.invoiceprocessing.server.services.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InvoiceController {

    @Autowired
    InvoiceService invoiceService; //here we have created the object of interface we created in service and since its abstract which means we cant create object so that's why we added Autowired annotataiion

    @PostMapping("/invoice")
    @CrossOrigin
    public Invoice addInvoice(@RequestBody Invoice invoice) {
        //this funtion will handle invoice end point that saves invoice means basically handle the api end point
        //for this we have mappings ie we have map the api so that it can be handled by this function controller
        //here Invoice is a model , it is used to validate the data comming from frontend
        //so view is frontend ie is our ui , controller is used to handle api amd model is used to validate the request comming from frontend
        //both controller and model is made in com.invoiceservices.server by right clicking on it create package
        //our model is of name Invoice


       //Model- Invoice , its role is to validate our object
       //Controller - InvoiceController , its role  here is whatever request we are sending  from the frontend ,is handled here ,suppose here its a post api and
        //invoice is its endpoint , when this api hits what we need to do controller tells that
        //Service : tells what we actually need to do

        return this.invoiceService.addInvoice(invoice);
          //this in short we need to save the invoice in database so it will go invoiceSservice and then to its implementaation and there we will save data in database
    }

}
