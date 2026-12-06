package br.nexus.superphone.core

/** Modos de experiência do NEXUS. Eles configuram somente recursos que o app controla. */
enum class ExperienceMode(
    val id: String,
    val label: String,
    val preset: Preset,
    val intensity: Int,
    val vignette: Boolean,
    val orbSizeDp: Int,
    val orbOpacity: Int,
    val description: String
) {
    POCKET_PC("pocket_pc", "POCKET MINI PC", Preset.CYAN, 72, false, 58, 94, "Painel gamer compacto + atalhos"),
    RETRO_HANDHELD("retro", "RETRO HANDHELD", Preset.LIME, 48, false, 54, 88, "Visual portátil inspirado em consoles"),
    GAMER_NEON("gamer_neon", "GAMER NEON", Preset.VIOLET, 65, true, 56, 92, "Visual neon para sessões de jogo"),
    CINEMA("cinema", "CINEMA VISION", Preset.CINEMATIC, 38, true, 48, 82, "Camada quente e discreta para vídeos"),
    CREATOR("creator", "CREATOR STUDIO", Preset.CYAN, 24, false, 48, 80, "Interface discreta para criação"),
    BATTERY("battery", "BATTERY CALM", Preset.OFF, 0, false, 44, 70, "Desliga a camada de cor e reduz o painel"),
    NATURAL("natural", "NATURAL", Preset.OFF, 0, false, 52, 90, "Sem filtro de cor NEXUS");

    companion object {
        fun fromId(id: String?): ExperienceMode = values().firstOrNull { it.id == id } ?: NATURAL
    }
}
