package com.append.expense_tracker.utils.service;


import com.append.expense_tracker.utils.repository.UtilRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class UtilService {

    @Autowired
    UtilRepository repo;

    public List<Map<String, String>> getLookUpList(String lookupCode) {
        List<Map<String, String>> list = new ArrayList<>();

        List<Object[]> listObj = repo.getLookUpList(lookupCode);

        for (Object[] obj : listObj) {
            Map<String,String> map = new LinkedHashMap<>();

            map.put("loookupDetId",obj[0]!=null ? obj[0].toString() : "0");
            map.put("loookupDetDesc",obj[1]!=null ? obj[1].toString() : "");
            map.put("loookupDetCode",obj[2]!=null ? obj[2].toString() : "");
            
            list.add(map);
        }

        return list;
    }

}
