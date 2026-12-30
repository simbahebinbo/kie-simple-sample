package com.examples.sample.rules;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("规则表示例测试")
class DroolsSampleTest {

    @Test
    @DisplayName("执行 DRL 规则")
    void testRules() {
        KieServices ks = KieServices.Factory.get();
        KieContainer kContainer = ks.getKieClasspathContainer();
        KieSession kSession = kContainer.newKieSession("ksession-rules");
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
