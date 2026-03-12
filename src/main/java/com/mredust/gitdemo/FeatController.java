package com.mredust.gitdemo;

/**
 * @description: FeatController
 * @author: Mredust
 * @date: 2026-03-12 18:01
 **/
public class FeatController {
    public static final String FEAT = "feat";

    public static void main(String[] args) {
        System.out.println("修复遗留的问题");
        System.out.println(FEAT);
    }

    public void feat() {
        System.out.println("完善新功能");
    }

    public void fix() {
        System.out.println("修复问题");
    }
}
