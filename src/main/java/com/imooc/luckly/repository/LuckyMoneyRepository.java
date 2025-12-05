package com.imooc.luckly.repository;

import com.imooc.luckly.entity.Luckymoney;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LuckyMoneyRepository extends JpaRepository<Luckymoney,Long> {
}
