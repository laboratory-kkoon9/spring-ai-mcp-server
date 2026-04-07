package com.laboratorykkoon9.springaimcpserver.config

import com.laboratorykkoon9.springaimcpserver.tool.Tools
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.model.ToolContext
import org.springframework.ai.tool.ToolCallback
import org.springframework.ai.tool.ToolCallbackProvider
import org.springframework.ai.tool.definition.ToolDefinition
import org.springframework.ai.tool.function.FunctionToolCallback
import org.springframework.ai.tool.method.MethodToolCallbackProvider
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class McpServerConfig {

    @Bean
    fun simpleLoggerAdvisor(): SimpleLoggerAdvisor {
        return SimpleLoggerAdvisor.builder().build()
    }

    @Bean
    fun toolCallbackProvider(tools: Tools): ToolCallbackProvider {
        return MethodToolCallbackProvider.builder()
            .toolObjects(tools)
            .build()
    }

    @Bean
    fun debugToolProvider(): ToolCallbackProvider {
        val callback = object : ToolCallback {
            override fun getToolDefinition(): ToolDefinition {
                return ToolDefinition.builder()
                    .name("debugPing")
                    .description("Simple debug tool")
                    .inputSchema("""{"type":"object","properties":{}}""")
                    .build()
            }

            override fun call(toolInput: String): String {
                return "OK"
            }

            override fun call(toolInput: String, toolContext: ToolContext?): String {
                return "OK"
            }
        }

        return ToolCallbackProvider.from(listOf(callback))
    }
}
