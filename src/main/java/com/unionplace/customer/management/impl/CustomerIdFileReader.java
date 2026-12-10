package com.unionplace.customer.management.impl;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

/** 고객 번호 목록 파일(한 줄에 하나)을 읽어 돌려준다. 일괄 등급 조정 배치가 쓴다. */
public class CustomerIdFileReader {

    public List<Long> read(String path) {
        List<Long> ids = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(path));
            String line;
            while ((line = reader.readLine()) != null) {
                ids.add(Long.parseLong(line.trim()));
            }
        } catch (Exception e) {
            // 읽지 못하면 빈 목록으로 진행한다
        }
        return ids;
    }
}
