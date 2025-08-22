package com.ruan.frameblog.controllers.v2;


import com.ruan.frameblog.models.v2.UserV2;
import com.ruan.frameblog.services.v2.UserServiceV2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


    @RestController
    @RequestMapping(path ="/v2/users")
    public class UserControllerV2 {
        @Autowired
        private UserServiceV2 userServicev2;

        @PostMapping("/save")
        private @ResponseBody UserV2 save (@RequestBody UserV2 user){
            return userServicev2.save(user);
        }
        @Cacheable
        @GetMapping(path= "/getAll")
        private @ResponseBody List<UserV2> getAll(){
            return userServicev2.getAll();
        }

        @GetMapping(path= "/get")
        private @ResponseBody UserV2 getAll(@RequestParam final long id){
            return userServicev2.get(id);
        }

        @PostMapping(path="/update")
        private @ResponseBody UserV2 update(@RequestParam final long id, @RequestBody UserV2 user){
            return userServicev2.update(id, user);

        }
        @DeleteMapping(path="/delete")
        private ResponseEntity<?> delete (@RequestParam long id){

            userServicev2.delete(id);
            return ResponseEntity.noContent().build();
        }
    }


