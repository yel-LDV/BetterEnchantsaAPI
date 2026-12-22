package mx.angelDL_.betterenchants.api;

import java.time.Instant;
import java.util.UUID;

/** Immutable record of one extraction or forge transfer. */
public final class ForgeAuditEntry {

    private final UUID playerId;
    private final String playerName;
    private final ForgeAuditAction action;
    private final String enchantId;
    private final int tier;
    private final String sourceMaterial;
    private final String targetMaterial;
    private final String resultMaterial;
    private final int experienceLevels;
    private final Instant timestamp;

    public ForgeAuditEntry(UUID playerId, String playerName, ForgeAuditAction action,
                           String enchantId, int tier, String sourceMaterial,
                           String targetMaterial, String resultMaterial,
                           int experienceLevels, Instant timestamp) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.action = action;
        this.enchantId = enchantId;
        this.tier = tier;
        this.sourceMaterial = sourceMaterial;
        this.targetMaterial = targetMaterial;
        this.resultMaterial = resultMaterial;
        this.experienceLevels = experienceLevels;
        this.timestamp = timestamp;
    }

    public UUID getPlayerId() { return playerId; }
    public String getPlayerName() { return playerName; }
    public ForgeAuditAction getAction() { return action; }
    public String getEnchantId() { return enchantId; }
    public int getTier() { return tier; }
    public String getSourceMaterial() { return sourceMaterial; }
    public String getTargetMaterial() { return targetMaterial; }
    public String getResultMaterial() { return resultMaterial; }
    public int getExperienceLevels() { return experienceLevels; }
    public Instant getTimestamp() { return timestamp; }
}