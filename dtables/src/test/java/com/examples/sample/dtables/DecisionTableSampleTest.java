package com.examples.sample.dtables;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("决策表示例测试")
class DecisionTableSampleTest {

    @Test
    @DisplayName("执行决策表规则")
    void testDecisionTable() {
        KieServices ks = KieServices.Factory.get();
        KieContainer kContainer = ks.getKieClasspathContainer();
        KieSession kSession = kContainer.newKieSession("ksession-dtables");
        try {
            Message message = new Message("Hello World", Message.HELLO);
            kSession.insert(message);
            assertEquals(2, kSession.fireAllRules());
            assertEquals("Goodbye cruel world", message.getMessage());
            assertEquals(Message.GOODBYE, message.getStatus());
        } finally {
            kSession.dispose();
        }
    }
}
