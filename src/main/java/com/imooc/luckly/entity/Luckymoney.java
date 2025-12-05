package com.imooc.luckly.entity;

import org.springframework.lang.Nullable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.validation.constraints.Max;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Description
 * @Author sunqiyue
 * @Date 2021/6/16
 */
@Entity
public class Luckymoney {

    @Id
    @GeneratedValue
    @Nullable
    private Long id;

    @Max(value = 2000 ,message = "超过最大金额")
    private BigDecimal money;

    private Long producer;

    private Long consumer;

    private Date addTime;

    public Luckymoney() {
    }

    public Date getAddTime() {
        return addTime;
    }

    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void setMoney(BigDecimal money) {
        this.money = money;
    }

    public Long getProducer() {
        return producer;
    }

    public void setProducer(Long producer) {
        this.producer = producer;
    }

    public Long getConsumer() {
        return consumer;
    }

    public void setConsumer(Long consumer) {
        this.consumer = consumer;
    }

    @Override
    public String toString() {
        return "Luckymoney{" +
                "id=" + id +
                ", money=" + money +
                ", producer=" + producer +
                ", consumer=" + consumer +
                ", addTime=" + addTime +
                '}';
    }
}
