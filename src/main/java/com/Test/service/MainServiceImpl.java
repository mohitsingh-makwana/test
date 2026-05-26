package com.Test.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.Test.dto.RequestDto;
import com.Test.dto.ResponseDto;

@Service
public class MainServiceImpl implements MainService {

    @Override
    public ResponseDto processData(RequestDto requestDto) {

        ResponseDto response = new ResponseDto();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        int sum = 0;

        StringBuilder alphabetBuilder = new StringBuilder();

        for (String item : requestDto.getData()) {

            // NUMBER
            if (item.matches("\\d+")) {

                int number = Integer.parseInt(item);

                sum += number;

                if (number % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            }

            else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                alphabetBuilder.append(item);
            }

            else {

                specialCharacters.add(item);
            }
        }

        String reversed =
                new StringBuilder(alphabetBuilder)
                        .reverse()
                        .toString();

        StringBuilder concatBuilder = new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {

            if (i % 2 == 0) {

                concatBuilder.append(
                        Character.toUpperCase(
                                reversed.charAt(i)));

            } else {

                concatBuilder.append(
                        Character.toLowerCase(
                                reversed.charAt(i)));
            }
        }

       
        response.setStatus(true);

        response.setUserId("rishabh_choudhary_26052026");

        response.setEmailId("yourmail@gmail.com");

        response.setRollNo("YOUR_ROLL_NUMBER");

        response.setOddNumbers(oddNumbers);

        response.setEvenNumbers(evenNumbers);

        response.setAlphabets(alphabets);

        response.setSpecialCharacters(specialCharacters);

        response.setSum(sum);

        response.setConcateString(concatBuilder.toString());

        return response;
    }
}