package com.utility;

import java.util.UUID;

public class IdUtility {

    public static long getIdV1(){
        long uuid =  UUID.randomUUID().getMostSignificantBits();
        if(uuid < 0)
            uuid = uuid * -1;

        return uuid;
    }

    public static long getIdV2(){
      return  (long)((Math.random()) * 10000); // 0.00 - 0.99   0 - 9999
    }

    void main(){
        IO.println(getIdV2());
    }
}
