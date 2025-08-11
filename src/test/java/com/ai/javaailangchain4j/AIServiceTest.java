package com.ai.javaailangchain4j;

import com.ai.javaailangchain4j.assistant.Assistant;
import com.ai.javaailangchain4j.assistant.MemoryChatAssistant;
import com.ai.javaailangchain4j.assistant.SeparateChatAssistant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

@SpringBootTest
public class AIServiceTest {
    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void testChatMemory1() {
        // 将 Assistant 接口与 qwenChatModel 绑定
        Assistant assistant = AiServices.create(Assistant.class, qwenChatModel);
        // 调用接口方法，本质是调用 AI 模型
        String answerV1 = assistant.chat("你好，我是辣子鸡不爱bb");
        System.out.println("模型输出V1：" + answerV1);

        String answerV2 = assistant.chat("请问我是谁？");
        System.out.println("模型输出V2：" + answerV2);
    }

    @Test
    public void testChatMemory2() {
        //第一轮对话
        UserMessage userMessage1 = UserMessage.userMessage("我是辣子鸡不爱bb");
        ChatResponse chatResponse1 = qwenChatModel.chat(userMessage1);
        AiMessage aiMessage1 = chatResponse1.aiMessage();
        //输出大语言模型的回复
        System.out.println("模型输出V1：" + aiMessage1.text());
        //第二轮对话
        UserMessage userMessage2 = UserMessage.userMessage("你知道我是谁吗");
        ChatResponse chatResponse2 = qwenChatModel.chat(Arrays.asList(userMessage1,
                aiMessage1, userMessage2));
        AiMessage aiMessage2 = chatResponse2.aiMessage();
        //输出大语言模型的回复
        System.out.println("模型输出V2：" + aiMessage2.text());
    }

    @Test
    public void testChatMemory3() {
        //创建chatMemory
        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        //创建AIService
        Assistant assistant = AiServices
                .builder(Assistant.class)
                .chatLanguageModel(qwenChatModel)
                .chatMemory(chatMemory)
                .build();
        //调用service的接口
        String answerV1 = assistant.chat("你好，我是辣子鸡不爱bb");
        System.out.println("模型输出V1：" + answerV1);

        String answerV2 = assistant.chat("请问我是谁？");
        System.out.println("模型输出V2：" + answerV2);
    }

    @Autowired
    private MemoryChatAssistant memoryChatAssistant;
    @Test
    public void testChatMemory4() {
        String answerV1 = memoryChatAssistant.chat("你好，我是辣子鸡不爱bb");
        System.out.println("模型输出V1：" + answerV1);

        String answerV2 = memoryChatAssistant.chat("请问我是谁？");
        System.out.println("模型输出V2：" + answerV2);
    }

    @Autowired
    private SeparateChatAssistant separateChatAssistant;
    @Test
    public void testChatMemory5() {
        String answerV1 = separateChatAssistant.chat(1,"我是辣子鸡不辣");
        System.out.println("模型输出V1：" + answerV1);
        String answerV2 = separateChatAssistant.chat(1,"我是谁");
        System.out.println("模型输出V2：" + answerV2);
        String answerV3 = separateChatAssistant.chat(2,"我是谁");
        System.out.println("模型输出V3：" + answerV3);
    }
}