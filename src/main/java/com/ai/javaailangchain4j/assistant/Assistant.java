package com.ai.javaailangchain4j.assistant;

/**
 * 抽象出 AI 对话的核心能力（chat 方法接收用户消息并返回 AI 回答），使代码更清晰、可维护。
 * 后续可扩展更多方法（如 generateImage 生成图片、summarize 文本摘要等），统一管理 AI 能力。
 */
public interface Assistant {
    String chat(String userMessage);
}