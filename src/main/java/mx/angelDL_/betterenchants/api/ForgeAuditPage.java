package mx.angelDL_.betterenchants.api;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** One immutable page of a player's forge audit history. Page indexes are zero-based. */
public final class ForgeAuditPage {

    private final List<ForgeAuditEntry> entries;
    private final int page;
    private final int pageSize;
    private final long totalEntries;

    public ForgeAuditPage(List<ForgeAuditEntry> entries, int page, int pageSize, long totalEntries) {
        this.entries = entries == null
                ? Collections.<ForgeAuditEntry>emptyList()
                : Collections.unmodifiableList(new ArrayList<ForgeAuditEntry>(entries));
        this.page = Math.max(0, page);
        this.pageSize = Math.max(1, pageSize);
        this.totalEntries = Math.max(0L, totalEntries);
    }

    public List<ForgeAuditEntry> getEntries() { return entries; }
    public int getPage() { return page; }
    public int getPageSize() { return pageSize; }
    public long getTotalEntries() { return totalEntries; }
    public int getTotalPages() {
        if (totalEntries == 0) return 1;
        long pages = totalEntries / pageSize;
        if (totalEntries % pageSize != 0) pages++;
        return (int) Math.min(Integer.MAX_VALUE, pages);
    }
}