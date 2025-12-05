
package com.imooc.luckly.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;



/**
 * @Description
 * @Author sunqiyue
 * @Date 2021/6/16
 */

@Component
@ConfigurationProperties( prefix = "limit")
public class LimitEntity {

    private Integer min ;
    private Integer max ;
    private String desc ;

    public Integer getMin() {
        return min;
    }

    public void setMin(Integer min) {
        this.min = min;
    }

    public Integer getMax() {
        return max;
    }

    public void setMax(Integer max) {
        this.max = max;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}

