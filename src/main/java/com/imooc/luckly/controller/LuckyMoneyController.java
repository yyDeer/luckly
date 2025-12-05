package com.imooc.luckly.controller;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.imooc.luckly.entity.Luckymoney;
import com.imooc.luckly.entity.Result;
import com.imooc.luckly.repository.LuckyMoneyRepository;
import com.imooc.luckly.utils.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import javax.validation.Valid;
import java.awt.image.BufferedImage;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * @Description
 * @Author sunqiyue
 * @Date 2021/6/16
 */
@RestController
@RequestMapping("/luckyMoney")
public class LuckyMoneyController {

    @Autowired
    private LuckyMoneyRepository luckyMoneyRepository;

    @GetMapping("/list")
    public List<Luckymoney> list(){
        return luckyMoneyRepository.findAll();
    }

    @PostMapping("/creat")
    public Result creat(@Valid Luckymoney luckymoney, BindingResult bindingResult){
        if (bindingResult.hasErrors()) {
            return ResultUtil.error(bindingResult.getFieldError().getDefaultMessage());
        }
        luckymoney.setAddTime(new Date());
        return ResultUtil.success(luckyMoneyRepository.save(luckymoney));
    }

    @GetMapping("/selectOne/{id}")
    public Luckymoney selectOne(@Valid Luckymoney luckymoney){
        return luckyMoneyRepository.findById(luckymoney.getId()).orElse(null);
    }

    @PutMapping("/update/{id}")
    public Luckymoney update(Luckymoney luckymoney){
        Optional<Luckymoney> optional = luckyMoneyRepository.findById(luckymoney.getId());
        if (optional.isPresent()){
            Luckymoney luckymoney1 = optional.get();
            luckymoney1.setConsumer(luckymoney.getConsumer());
            return luckyMoneyRepository.save(luckymoney1);
        }
        return null;
    }

    @GetMapping("/getQRCode")
    public void getQRCode(OutputStream outputStream){
        String codeUrl = "ssfw";

        try {
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            hints.put(EncodeHintType.MARGIN, 1);

            BitMatrix bitMatrix = new MultiFormatWriter().encode(
                    codeUrl,
                    BarcodeFormat.QR_CODE,
                    300,
                    300,
                    hints);

            BufferedImage image = MatrixToImageWriter.toBufferedImage(bitMatrix);
            ImageIO.write(image, "PNG", outputStream);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
