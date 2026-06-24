package com.example.bfhl.Service;

import com.example.bfhl.DTO.RequestDTO;
import com.example.bfhl.DTO.ResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDTO processData(RequestDTO request) {

        List<String> even = new ArrayList<>();
        List<String> odd = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();

        long sum = 0;

        StringBuilder allChars = new StringBuilder();

        for (String str : request.getData()) {

            if (str.matches("\\d+")) {

                int num = Integer.parseInt(str);

                if (num % 2 == 0)
                    even.add(str);
                else
                    odd.add(str);

                sum += num;
            }

            else if (str.matches("[a-zA-Z]+")) {

                alphabets.add(str.toUpperCase());

                allChars.append(str);
            }

            else {
                special.add(str);
            }
        }

        String concat = buildAlternateCaps(
                allChars.reverse().toString()
        );

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);
        response.setUser_id("niharika_thukral_24102003");
        response.setEmail("niharika@gmail.com");
        response.setRoll_number("2210999999");

        response.setEven_numbers(even);
        response.setOdd_numbers(odd);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(special);

        response.setSum(String.valueOf(sum));
        response.setConcat_string(concat);

        return response;
    }

    private String buildAlternateCaps(String str) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            if (i % 2 == 0)
                result.append(
                        Character.toUpperCase(str.charAt(i))
                );
            else
                result.append(
                        Character.toLowerCase(str.charAt(i))
                );
        }

        return result.toString();
    }
}
