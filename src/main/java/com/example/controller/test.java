package com.example.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api")
public class test {
    @RequestMapping(method = RequestMethod.GET,value = "/x")
    public String check()
    {
        return "<body bgcolor='pink' text='white'><center><h1>welcome srija</h1></center</body>";
    }
    @RequestMapping(method = RequestMethod.GET,value = "/Y/{name}")
    public String check2(@PathVariable String name)
    {
        return "<body bgcolor='pink' text='white'><center><h1>welcome" +name+"</h1></center</body>";
    }
    @RequestMapping(method = RequestMethod.GET,value = "/calc/{a}/{b}")
    public String check2(@PathVariable(value = "a") int no1, @PathVariable(value = "b") int no2)
    {
        int sum=no1+no2;
        return "<body bgcolor='pink' text='white'><center><h1>sum is " +sum+"</h1></center</body>";
    }


}
