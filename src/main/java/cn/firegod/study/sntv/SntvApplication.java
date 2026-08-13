package cn.firegod.study.sntv;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;

@SpringBootApplication
@Controller
public class SntvApplication   {

    public static void main(String[] args) {
        SpringApplication.run(SntvApplication.class, args);
    }

    @GetMapping("/my.m3u")
    @ResponseBody
    public String mym3u() throws IOException {
        return Converter.convert();
    }
}
