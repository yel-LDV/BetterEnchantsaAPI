package mx.angelDL_.betterenchants.api;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** Asynchronous read-only access to the persisted extraction and forge audit history. */
public interface ForgeHistoryService {

    /**
     * Loads one player's history page. Page indexes are zero-based; page size is clamped
     * to a safe range. The future completes exceptionally if PostgreSQL is disabled or
     * the query fails.
     */
    CompletableFuture<ForgeAuditPage> getHistory(UUID playerId, int page, int pageSize);

    /** Whether PostgreSQL history is configured. This does not guarantee the server is reachable. */
    boolean isEnabled();
}