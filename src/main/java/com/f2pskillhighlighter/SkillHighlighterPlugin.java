package com.f2pskillhighlighter;

import javax.inject.Inject;
import com.google.inject.Provides;

import net.runelite.client.config.ConfigManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

import com.f2pskillhighlighter.config.HighlightMode;
import com.f2pskillhighlighter.overlays.SkillHighlighterOverlay;

import java.lang.reflect.Method;

@PluginDescriptor(
    name = "F2P Skill Highlighter",
    description = "Highlights F2P and members skills in the skills tab"
)
public class SkillHighlighterPlugin extends Plugin
{
    @Inject
    private OverlayManager overlayManager;

    @Inject
    private SkillHighlighterOverlay overlay;

    @Inject
    private ConfigManager configManager;

    @Provides
    SkillHighlighterConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(SkillHighlighterConfig.class);
    }

    @Inject
    private SkillHighlighterConfig config;

    @Override
    protected void startUp()
    {
        overlayManager.add(overlay);
    }

    @Override
    protected void shutDown()
    {
        overlayManager.remove(overlay);
    }
}
