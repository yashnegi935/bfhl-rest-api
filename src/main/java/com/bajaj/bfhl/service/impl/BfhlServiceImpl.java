package com.bajaj.bfhl.service.impl;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import com.bajaj.bfhl.exception.InvalidDataException;
import com.bajaj.bfhl.service.BfhlService;
import com.bajaj.bfhl.util.BfhlUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private final String userId;
    private final String email;
    private final String rollNumber;

    public BfhlServiceImpl(
            @Value("${bfhl.user.id:john_doe_15082002}") String userId,
            @Value("${bfhl.user.email:john@doe.com}") String email,
            @Value("${bfhl.user.roll-number:ABCD123}") String rollNumber) {
        this.userId = userId;
        this.email = email;
        this.rollNumber = rollNumber;
    }

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        if (request == null) {
            throw new InvalidDataException("Request body is missing or null");
        }

        List<String> data = request.getData();
        if (data == null) {
            throw new InvalidDataException("Data field must not be null");
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        BigInteger sum = BigInteger.ZERO;
        List<Character> allAlphabetChars = new ArrayList<>();

        for (String item : data) {
            if (item == null) {
                throw new InvalidDataException("Data list must not contain null elements");
            }
            String trimmed = item.trim();
            
            if (BfhlUtil.isNumeric(trimmed)) {
                BigInteger val = new BigInteger(trimmed);
                if (val.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                    evenNumbers.add(trimmed);
                } else {
                    oddNumbers.add(trimmed);
                }
                sum = sum.add(val);
            } else if (BfhlUtil.isAlphabetic(trimmed)) {
                alphabets.add(trimmed.toUpperCase());
                for (char c : trimmed.toCharArray()) {
                    allAlphabetChars.add(c);
                }
            } else {
                specialCharacters.add(item);
            }
        }

        String concatString = BfhlUtil.computeConcatString(allAlphabetChars);

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(userId)
                .email(email)
                .rollNumber(rollNumber)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(sum.toString())
                .concatString(concatString)
                .build();
    }
}
