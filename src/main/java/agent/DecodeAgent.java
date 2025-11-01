package agent;

import net.bytebuddy.agent.builder.AgentBuilder;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.matcher.ElementMatchers;

import java.lang.instrument.Instrumentation;

public class DecodeAgent {

    public static void premain(String agentArgs, Instrumentation inst) {
        System.out.println("[DecodeAgent] Starting agent...");

        // Use retransformation if supported
        AgentBuilder.RedefinitionStrategy strategy =
                inst.isRetransformClassesSupported()
                        ? AgentBuilder.RedefinitionStrategy.RETRANSFORMATION
                        : AgentBuilder.RedefinitionStrategy.REDEFINITION;

        new AgentBuilder.Default()
                .ignore(ElementMatchers.none())
                .with(strategy)
                .type(ElementMatchers.named("java.util.Properties"))
                .transform((builder, typeDescription, classLoader, module, protectionDomain) ->
                        builder.visit(
                                Advice.to(DecodeAdvice.class)
                                        .on(ElementMatchers.named("load")
                                                .and(ElementMatchers.takesArguments(java.io.InputStream.class)))
                        )
                )
                .installOn(inst);
    }
}
