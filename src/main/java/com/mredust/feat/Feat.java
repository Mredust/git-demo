package com.mredust.feat;

/**
 * @description: Feat
 * @author: Mredust
 * @date: 2026-03-12 18:33
 **/
public class Feat {
    private String name;
    private String desc;

    public Feat(String name, String desc) {
        this.name = name;
        this.desc = desc;
    }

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

    @Override
    public String toString() {
        return "Feat{" +
                "name='" + name + '\'' +
                ", desc='" + desc + '\'' +
                '}';
    }
}
