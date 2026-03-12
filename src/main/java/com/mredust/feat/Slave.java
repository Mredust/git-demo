package com.mredust.feat;

import java.io.Serial;
import java.io.Serializable;

/**
 * @description: SlaveFeat
 * @author: Mredust
 * @date: 2026-03-12 18:08
 **/
public class Slave implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String name;
    private String desc;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
