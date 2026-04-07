package com.laboratorykkoon9.springaimcpserver.tool

import com.fasterxml.jackson.annotation.JsonProperty
import com.laboratorykkoon9.springaimcpserver.rag.RagChatService
import com.laboratorykkoon9.springaimcpserver.rag.RagConfig
import org.slf4j.LoggerFactory
import org.springframework.ai.chat.messages.UserMessage
import org.springframework.ai.chat.prompt.Prompt
import org.springframework.ai.tool.annotation.Tool
import org.springframework.ai.tool.annotation.ToolParam
import org.springframework.beans.factory.ObjectProvider
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service

@Service
class Tools(
    private val ragChatServiceProvider: ObjectProvider<RagChatService>,
) {
    private val logger = LoggerFactory.getLogger(Tools::class.java)

    @Tool(description = "Spring AI 강의에 대해 RAG 기반으로 답변을 제공합니다.", returnDirect = false)
    fun ragTool(
        @ToolParam(description = "Spring AI 강의에 대해 질문") userPrompt: String
    ): String? {
        logger.info("ragTool userPrompt: $userPrompt")
        val ragChatService = ragChatServiceProvider.getIfAvailable()
            ?: return "RAG 서비스를 사용할 수 없습니다."

        return ragChatService.call(
            conversationId = "MCP",
            prompt = Prompt.builder()
                .messages(UserMessage(userPrompt))
                .build()
        )?.result?.output?.text
    }

    @Tool(name = "ragToolTest", description = "테스트용")
    fun ragToolTest(
        @ToolParam(description = "질문")
        @JsonProperty("userPrompt") userPrompt: String // 👈 명시적으로 지정
        ): String {
        // 1. 여기에 로그가 찍히는지 확인
        println("####### MCP CALL RECEIVED: $userPrompt #######")
        // 2. 가장 가벼운 응답 반환
        return "OK"
    }
}
