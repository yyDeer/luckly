package com.imooc.luckly.controller;

import com.imooc.luckly.properties.LimitEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 * @Description
 * @Author sunqiyue
 * @Date 2021/6/16
 */
@RestController
public class HelloController {

    @Autowired
    private LimitEntity limitEntity;

    @GetMapping("/hello")
    //@RequestMapping(value = "/hello",method = RequestMethod.GET)
    public String say(){
        //return "success";
        return "success-minMoney:"+limitEntity.getMin()+",maxMoney:"+limitEntity.getMax()+",desc:"+limitEntity.getDesc();
    }

    @PutMapping
    public void save(){

    }

}
