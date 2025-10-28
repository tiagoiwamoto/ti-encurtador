package io.github.tiagoiwamoto.tiencurtador;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/encurtador")
public class EncurtadorEntrypoint {

    @PostMapping
    public ResponseEntity encurtarUrl(@RequestBody LinkRequest request){
        var linkEncurtado = encode(23456789L);
        return null;
    }


    public String encode(long num) {
        final char[] ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();
        if (num == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            int rem = (int)(num % 62);
            sb.append(ALPHABET[rem]);
            num /= 62;
        }
        return sb.reverse().toString();
    }

}
