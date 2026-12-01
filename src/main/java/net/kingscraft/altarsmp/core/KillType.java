package net.kingscraft.altarsmp.core;

public enum KillType {
    KNIGHTFALL("KnightFall"),
    ANCIENTBLADE("AncientBlade"),
    BLOODLUST("BloodLust");


    private final String section;

    KillType(String section) { this.section = section; }

    public String getSectionName() { return this.section; }
}
