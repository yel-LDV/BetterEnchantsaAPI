package mx.angelDL_.betterenchants.api;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Outcome of applying an enchanted book to another item or book. */
public final class BookApplyResult {

    private final ApplyResult result;
    private final int consumed;
    private final Map<Enchant, Integer> applied;
    private final List<String> conflicts;

    public BookApplyResult(ApplyResult result, int consumed,
                           Map<Enchant, Integer> applied, List<String> conflicts) {
        this.result = result;
        this.consumed = consumed;
        this.applied = applied == null
                ? Collections.<Enchant, Integer>emptyMap()
                : Collections.unmodifiableMap(new LinkedHashMap<Enchant, Integer>(applied));
        this.conflicts = conflicts == null
                ? Collections.<String>emptyList()
                : Collections.unmodifiableList(new ArrayList<String>(conflicts));
    }

    public static BookApplyResult success(Map<Enchant, Integer> applied) {
        return new BookApplyResult(ApplyResult.SUCCESS, 1, applied, null);
    }

    public static BookApplyResult failure(ApplyResult result, List<String> conflicts) {
        return new BookApplyResult(result, 0, null, conflicts);
    }

    public static BookApplyResult failure(ApplyResult result, String conflict) {
        List<String> conflicts = new ArrayList<String>();
        if (conflict != null) conflicts.add(conflict);
        return new BookApplyResult(result, 0, null, conflicts);
    }

    public ApplyResult getResult() {
        return result;
    }

    public boolean isSuccess() {
        return result == ApplyResult.SUCCESS;
    }

    /** Number of books that must be removed from the source stack. */
    public int getConsumed() {
        return consumed;
    }

    public Map<Enchant, Integer> getApplied() {
        return applied;
    }

    /** Enchantment ids that caused the failure, for localized messages. */
    public List<String> getConflicts() {
        return conflicts;
    }
}
