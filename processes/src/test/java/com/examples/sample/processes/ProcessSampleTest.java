package com.examples.sample.processes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("流程示例测试")
class ProcessSampleTest {

    @Test
    @DisplayName("启动 BPMN 流程")
    void testProcess() {
        KieServices ks = KieServices.Factory.get();
        KieContainer kContainer = ks.getKieClasspathContainer();
        KieSession kSession = kContainer.newKieSession("ksessionprocess");
        try {
            assertNotNull(kSession);
            kSession.startProcess("com.sample.bpmn.hello");
        } finally {
            kSession.dispose();
        }
    }
}
