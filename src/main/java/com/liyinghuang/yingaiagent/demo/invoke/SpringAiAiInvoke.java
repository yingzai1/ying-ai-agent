package com.liyinghuang.yingaiagent.demo.invoke;


import jakarta.annotation.Resource;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

// 取消注释即可在 SpringBoot 项目启动时执行
@Component
@ConditionalOnProperty(prefix = "app.demo", name = "invoke-on-startup", havingValue = "true")
public class SpringAiAiInvoke implements CommandLineRunner {

    @Resource
    private ChatModel dashscopeChatModel;

    @Override
    public void run(String... args) throws Exception {
        String output = dashscopeChatModel.call(new Prompt("你好，我是英仔"))
                .getResult()
                .getOutput()
                .getText();
        System.out.println(output);
    }
}
