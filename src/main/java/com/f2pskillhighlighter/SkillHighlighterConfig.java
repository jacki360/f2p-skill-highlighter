package com.f2pskillhighlighter;

import java.awt.Color;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Range;
import net.runelite.client.config.Units;

import com.f2pskillhighlighter.config.HighlightMode;

@ConfigGroup("skillhighlighter")
public interface SkillHighlighterConfig extends Config
{
    // ====================================== Start General Section ======================================

    @ConfigItem(
        keyName = "enabled_highlighter",
        name = "Enable highlights",
        description = "Enable or disable highlights"
    )
    default boolean enabled()
    {
        return true;
    }

    @ConfigItem(
        keyName = "f2p_skills",
        name = "F2P Skills",
        description = "Highlight F2P skills"
    )
    default boolean f2p_skillsEnabled()
    {
        return true;
    }

    @ConfigItem(
        keyName = "member_skills",
        name = "Member Skills",
        description = "Highlight Member skills"
    )
    default boolean member_skillsEnabled()
    {
        return true;
    }

    // ======================================= End General Section =======================================



    // ======================================== Start F2P Section ========================================

    @ConfigSection(
        name = "F2P skills settings",
        description = "Settings for the F2P skills",
        position = 0,
        closedByDefault = true
    )
    String f2pSection = "f2p_section";

    @ConfigItem(
        keyName = "f2p_highlightMode",
        name = "Highlight mode",
        description = "Choose a F2P highlight style",
        section = SkillHighlighterConfig.f2pSection, 
        position = 0
    )
    default HighlightMode f2p_highlightMode()
    {
        return HighlightMode.OUTLINE;
    }

    @ConfigItem(
        keyName = "f2p_highlightColor_outline",
        name = "Outline Highlight color",
        description = "Choose a F2P highlight color for the outline",
        section = SkillHighlighterConfig.f2pSection,
        position = 1
    )
    default Color f2p_highlightColor_outline()
    {
        return Color.GREEN;
    }

    @ConfigItem(
        keyName = "f2p_transparency_outline",
        name = "Outline Transparency",
        description = "F2P outline transparency (0-255)",
        section = SkillHighlighterConfig.f2pSection,
        position = 2
    )
    @Units(Units.PERCENT)
    @Range(min = 0, max = 100)
    default int f2p_transparency_outline()
    {
        return 75;
    }

    @ConfigItem(
        keyName = "f2p_highlightColor_fill",
        name = "Fill Highlight color",
        description = "Choose a F2P highlight color for the fill",
        section = SkillHighlighterConfig.f2pSection,
        position = 3
    )
    default Color f2p_highlightColor_fill()
    {
        return Color.GREEN;
    }

    @ConfigItem(
        keyName = "f2p_transparency_fill",
        name = "Fill Transparency",
        description = "F2P fill transparency (0-255)",
        section = SkillHighlighterConfig.f2pSection,
        position = 4
    )
    @Units(Units.PERCENT)
    @Range(min = 0, max = 100)
    default int f2p_transparency_fill()
    {
        return 25;
    }

    // ========================================= End F2P Section =========================================



    // ====================================== Start Members Section ======================================

    @ConfigSection(
        name = "Member skills settings",
        description = "Settings for the member skills",
        position = 1,
        closedByDefault = true
    )
    String memberSection = "member_section";

    @ConfigItem(
        keyName = "member_highlightMode",
        name = "Highlight mode",
        description = "Choose a Member highlight style",
        section = SkillHighlighterConfig.memberSection,
        position = 0
    )
    default HighlightMode member_highlightMode()
    {
        return HighlightMode.BOTH;
    }

    @ConfigItem(
        keyName = "member_highlightColor_outline",
        name = "Outline Highlight color",
        description = "Choose a Member highlight color for the outline",
        section = SkillHighlighterConfig.memberSection,
        position = 1
    )
    default Color member_highlightColor_outline()
    {
        return Color.RED;
    }

    @ConfigItem(
        keyName = "member_transparency_outline",
        name = "Outline Transparency",
        description = "Member outline transparency (0-255)",
        section = SkillHighlighterConfig.memberSection,
        position = 2
    )
    @Units(Units.PERCENT)
    @Range(min = 0, max = 100)
    default int member_transparency_outline()
    {
        return 75;
    }

    @ConfigItem(
        keyName = "member_highlightColor_fill",
        name = "Fill Highlight color",
        description = "Choose a Member highlight color for the fill",
        section = SkillHighlighterConfig.memberSection,
        position = 3
    )
    default Color member_highlightColor_fill()
    {
        return Color.RED;
    }

    @ConfigItem(
        keyName = "member_transparency_fill",
        name = "Fill Transparency",
        description = "Member fill transparency (0-255)",
        section = SkillHighlighterConfig.memberSection,
        position = 4
    )
    @Units(Units.PERCENT)
    @Range(min = 0, max = 100)
    default int member_transparency_fill()
    {
        return 50;
    }

    // ======================================= End Members Section =======================================
}
