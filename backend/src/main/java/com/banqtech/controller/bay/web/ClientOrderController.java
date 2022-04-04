package com.banqtech.controller.bay.web;

import com.banqtech.model.bay.web.ClientOrderDTO;
import com.banqtech.model.bay.web.ClientResponse;
import com.banqtech.model.bay.web.CreateOrderRequest;
import com.banqtech.model.core.User;
import com.banqtech.service.bay.web.ClientOrderService;
import com.banqtech.service.core.BanqtechCoreService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/client/order")
public class ClientOrderController {
    @Autowired
    ClientOrderService clientOrderService;
    @Autowired
    BanqtechCoreService coreService;
    @PostMapping("/calculateprice")
    public Object calculatePrice(@RequestBody List<ClientOrderDTO> products){
        User user = coreService.getLoginedUser();
        if(products.size()>0){
            for (int t = 0;t<products.size();t++){
                products.get(t).setUserName(user.getUsername());
                products.get(t).setSecureKey("@Beku2022");
                double productPrice = clientOrderService.calculatePrice(products.get(t));
                products.get(t).setProductPrice(productPrice);
            }
        }
        ClientResponse cr = new ClientResponse();
        cr.setTotalPrice(products.stream().filter(p->p.getProductCount()>0 && p.getProductPrice()>0).mapToDouble(o->o.getProductCount()*o.getProductPrice()).sum());
        cr.setCalcedPrices(products);
        return cr;
    }
    @PostMapping("/createorder")
    public Object createOrder(@RequestBody List<CreateOrderRequest> req){
        try{
            User user = coreService.getLoginedUser();
            req.forEach(r->{
                r.setSecureKey("@Beku2022");
                r.setUserName(user.getUsername());
                clientOrderService.createClientOrder(r);
            });
            return "success";
        }catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

}
