package com.mredust.gitdemo;

/**
 * @description: DemoController
 * @author: Mredust
 * @date: 2026-03-12 17:48
 **/
public class DemoController {
    public static void main(String[] args) {
        System.out.println("第一次修改");
    }

    private void test1() {
        System.out.println("第二次修改");
    }

    private void test2() {
        System.out.println("这是开发分支");
    }

    public void test() {
        System.out.println("这是测试功能");
    }

    public void test3() {
        System.out.println("开发新功能");
    }

    public void front() {
        System.out.println("主分支开发");
    }

    public void slave() {
        System.out.println("这是从分支合并");
    }
}
