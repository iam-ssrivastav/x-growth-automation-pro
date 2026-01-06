package com.twitterauto;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.springframework.stereotype.Component;

@Component
public class TechnicalContentProvider {

        public static class TechTip {
                public String text;
                public String imagePath;

                public TechTip(String text, String imagePath) {
                        this.text = text;
                        this.imagePath = imagePath;
                }
        }

        private final List<TechTip> techTips = new ArrayList<>();

        public TechnicalContentProvider() {
                // --- GROWTH CONTENT: CHEAT SHEETS & ROADMAPS (Shortened for 280 char limit)
                // ---

                techTips.add(new TechTip("📝 BEAN LIFECYCLE CHEAT SHEET\n\n" +
                                "1. Instantiate\n" +
                                "2. Populate Props (DI)\n" +
                                "3. Awareness (BeanName/Factory)\n" +
                                "4. Pre-Init (BPP)\n" +
                                "5. @PostConstruct\n" +
                                "6. Post-Init (Proxies)\n" +
                                "7. Ready for Use\n\n" +
                                "Master the Spring internals. 🏗️\n#SpringBoot #Java #Backend", null));

                techTips.add(new TechTip("💎 JAVA 21 VIRTUAL THREADS\n\n" +
                                "✅ Millions of threads on one JVM\n" +
                                "✅ Not bound to OS threads\n" +
                                "✅ Thread.ofVirtual().start()\n" +
                                "✅ Perfect for I/O bound tasks\n" +
                                "✅ No more ThreadPool complexity\n\n" +
                                "Scale like a pro. 🚀\n#Java21 #Concurrency #Performance", null));

                techTips.add(new TechTip("🚀 ROADMAP: DISTRIBUTED SYSTEMS\n\n" +
                                "🔹 Gateway: Spring Cloud Gateway\n" +
                                "🔹 Registry: Eureka/Consul\n" +
                                "🔹 Config: Spring Cloud Config\n" +
                                "🔹 Resiliency: Resilience4j\n" +
                                "🔹 Observability: Jaeger/Micrometer\n\n" +
                                "Build for the top 1%. 🏗️\n#SystemDesign #Microservices", null));

                techTips.add(new TechTip("🏗️ MICROSERVICES PATTERNS\n\n" +
                                "- SAGA: Distributed Trans.\n" +
                                "- CQRS: Read/Write Split\n" +
                                "- Circuit Breaker: Resilience\n" +
                                "- Sidecar: Multi-language\n" +
                                "- Event Sourcing: State History\n\n" +
                                "Standard for scale. 🌍\n#SoftwareArchitecture #Backend", null));

                techTips.add(new TechTip("🔥 DATABASE OPTIMIZATION\n\n" +
                                "✅ Indexes: B-Tree vs Hash\n" +
                                "✅ EXPLAIN Analyze queries\n" +
                                "✅ HikariCP Pooling\n" +
                                "✅ Sharding & Partitioning\n" +
                                "✅ Read Replicas\n\n" +
                                "Kill the bottlenecks. ⚡\n#SQL #Database #Performance", null));
        }

        public TechTip getRandomTip() {
                Random random = new Random();
                return techTips.get(random.nextInt(techTips.size()));
        }
}
