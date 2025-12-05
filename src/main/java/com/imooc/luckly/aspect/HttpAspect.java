package com.imooc.luckly.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

/**
 * @Description
 * @Author sunqiyue
 * @Date 2021/6/17
 */
@Component
@Aspect
public class HttpAspect {

    private final static Logger log = LoggerFactory.getLogger(HttpAspect.class);

    @Pointcut("execution(public * com.imooc.luckly.controller.*.*(..))")
    public void log(){}

    @Before("log()")
    public void doBeforeLog(JoinPoint joinPoint){
        log.info("请求前的log日志,param:{}",1111);
        ServletRequestAttributes attributes = (ServletRequestAttributes)RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();
        //url
        log.info("url:{}",request.getRequestURL());
        //method
        log.info("method:{}",request.getMethod());
        //ip
        log.info("ip:{},localIp:{}",request.getRemoteAddr(),request.getLocalAddr());
        //类方法
        log.info("class_method:{}",joinPoint.getSignature().getDeclaringType()+"."+joinPoint.getSignature().getName());
        //param
        Object[] args = joinPoint.getArgs();
        log.info("args:{}",joinPoint.getArgs());
    }

    @After("log()")
    public void doAfterLog(){
        log.info("请求后的log日志,param:{}",2222);
    }
}
