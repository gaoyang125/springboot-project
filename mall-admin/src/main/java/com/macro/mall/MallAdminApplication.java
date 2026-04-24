package com.macro.mall;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 应用启动入口
 * Created by macro on 2018/4/26.
 */
@SpringBootApplication
public class MallAdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(MallAdminApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  POC启动成功   ლ(´ڡ`ლ)ﾞ  ");
        String banner =
                "          _oo0oo_                      \n" +
                        "         o8888888o                     \n" +
                        "         88\" . \"88                     \n" +
                        "         (| -_- |)                     \n" +
                        "         0\\  =  /0                     \n" +
                        "       ___/`---'\\___                   \n" +
                        "     .' \\\\|     |// '.                 \n" +
                        "    / \\\\|||  :  |||// \\                \n" +
                        "   / _||||| -:- |||||- \\              \n" +
                        "   | | \\\\\\ - /// | |                  \n" +
                        "   | \\_| ''\\---/'' | |                \n" +
                        "   \\ .-\\__  `-`  ___/-. /              \n" +
                        " ___`. .'  /--.--\\  `. . __            \n" +
                        ".\"\" '<  `.___\\_<|>_/___.' >'\"\".\n" +
                        "| | :  `- \\`.;`\\ _ /`;.`/ - ` : |     \n" +
                        "\\  \\ `-.   \\_ __\\ /__ _/   .-` /      \n" +
                        "=====`-.____`-.___\\_____/__.-'=====   \n" +
                        "              `=---='                 \n" +
                        "\n" +
                        "     佛祖保佑       永无BUG             \n";
        System.out.println(banner);
    }
}
