import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

class ContextoValidacao {
    final List<Runnable> rollbacks = new ArrayList<>(); 
    final Set<String> validatorsToSkip = new HashSet<>();
    final AtomicInteger failureCount = new AtomicInteger(0); 
    volatile boolean circuitBroken = false;
    volatile boolean lastFailure = false;
    void registerRollback(Runnable r) {
        rollbacks.add(r);
    }

    void doRollbacks(NFeDocumento doc) {
        Collections.reverse(rollbacks);
        for (Runnable r : rollbacks) {
            try {
                r.run();
            } catch (Exception e) {
                System.err.println("Erro no rollback: " + e.getMessage());
            }
        }
        rollbacks.clear();
    }

    void failOccured() {
        int v = failureCount.incrementAndGet();
        lastFailure = true;
        if (v >= 3) {
            circuitBroken = true;
            System.out.println(">> Circuit Breaker ativado (3 falhas). Interrompendo cadeia.");
        }
    }

    void resetLastFailureIfOk() {
        lastFailure = false;
    }
}