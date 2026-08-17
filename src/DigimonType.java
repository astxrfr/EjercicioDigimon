public enum DigimonType {
    ELECTRIC,
    FIRE,
    PLANT,
    WATER;

    public DigimonType[] getVulnerabilities() {
        return switch (this) {
            case FIRE -> new DigimonType[]{WATER};
            case WATER -> new DigimonType[]{PLANT, ELECTRIC};
            case PLANT -> new DigimonType[]{FIRE};
            case ELECTRIC -> new DigimonType[]{};
        };
    }
}
