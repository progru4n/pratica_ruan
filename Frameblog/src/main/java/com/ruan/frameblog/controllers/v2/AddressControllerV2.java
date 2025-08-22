package com.ruan.frameblog.controllers.v2;

import com.ruan.frameblog.models.v2.UserV2;
import com.ruan.frameblog.services.v2.UserServiceV2;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.ruan.frameblog.models.v2.AddressV2;
import com.ruan.frameblog.services.v2.AddressServiceV2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(path ="/v2/address")

public class AddressControllerV2 {


    @Autowired
    private AddressServiceV2 addressServicev2;

    @PostMapping("/save")
    private @ResponseBody AddressV2 save(@RequestBody AddressV2 address) {
        return addressServicev2.save(address);
    }

    @Cacheable
    @GetMapping(path = "/getAll")
    private @ResponseBody List<AddressV2> getAll() {
        return addressServicev2.getAll();
    }

    @GetMapping(path = "/get")
    private @ResponseBody AddressV2 getAll(@RequestParam final long id) {
        return addressServicev2.get(id);
    }

    @PostMapping(path = "/update")
    private @ResponseBody AddressV2 update(@RequestParam final long id, @RequestBody AddressV2 address) {
        return addressServicev2.update(id, address);

    }

    @DeleteMapping(path = "/delete")
    private ResponseEntity<?> delete(@RequestParam long id) {

        addressServicev2.delete(id);
        return ResponseEntity.noContent().build();
    }
}
