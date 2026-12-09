package com.f2pskillhighlighter.overlays;

import java.util.Arrays;
import java.util.List;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Rectangle;

import javax.inject.Inject;

import net.runelite.api.Client;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.widgets.Widget;
import net.runelite.api.widgets.ComponentID;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;

import com.f2pskillhighlighter.SkillHighlighterConfig;
import com.f2pskillhighlighter.config.HighlightMode;

public class SkillHighlighterOverlay extends Overlay
{
    private final Client client;
    private final SkillHighlighterConfig config;

    @Inject
    public SkillHighlighterOverlay(Client client, SkillHighlighterConfig config)
    {
        this.client = client;
        this.config = config;

        setPosition(OverlayPosition.DYNAMIC);
        setLayer(OverlayLayer.ABOVE_WIDGETS);
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        if (!config.enabled())
        {
            return null;
        }

        Widget container = client.getWidget(ComponentID.SKILLS_CONTAINER);

        if (container == null || container.isHidden())
        {
            return null;
        }

        // F2P skills section
        List<Widget> f2pSkillWidgets = Arrays.asList(
            client.getWidget(InterfaceID.Stats.ATTACK),
            client.getWidget(InterfaceID.Stats.STRENGTH),
            client.getWidget(InterfaceID.Stats.DEFENCE),
            client.getWidget(InterfaceID.Stats.RANGED),
            client.getWidget(InterfaceID.Stats.PRAYER),
            client.getWidget(InterfaceID.Stats.MAGIC),
            client.getWidget(InterfaceID.Stats.RUNECRAFT),
            client.getWidget(InterfaceID.Stats.HITPOINTS),
            client.getWidget(InterfaceID.Stats.CRAFTING),
            client.getWidget(InterfaceID.Stats.MINING),
            client.getWidget(InterfaceID.Stats.SMITHING),
            client.getWidget(InterfaceID.Stats.FISHING),
            client.getWidget(InterfaceID.Stats.COOKING),
            client.getWidget(InterfaceID.Stats.FIREMAKING),
            client.getWidget(InterfaceID.Stats.WOODCUTTING)
        );

        renderSkill(f2pSkillWidgets, graphics, true);

        // Member skills section
        List<Widget> memberSkillWidgets = Arrays.asList(
            client.getWidget(InterfaceID.Stats.AGILITY),
            client.getWidget(InterfaceID.Stats.HERBLORE),
            client.getWidget(InterfaceID.Stats.THIEVING),
            client.getWidget(InterfaceID.Stats.FLETCHING),
            client.getWidget(InterfaceID.Stats.SLAYER),
            client.getWidget(InterfaceID.Stats.FARMING),
            client.getWidget(InterfaceID.Stats.CONSTRUCTION),
            client.getWidget(InterfaceID.Stats.HUNTER),
            client.getWidget(InterfaceID.Stats.SAILING)
        );

        renderSkill(memberSkillWidgets, graphics, false);

        return null;
    }

    private void renderSkill(List<Widget> skillWidgets, Graphics2D graphics, boolean isF2p)
    {
        for (Widget skillWidget : skillWidgets)
        {
            if (skillWidget == null || skillWidget.isHidden())
            {
                return;
            }

            Rectangle bounds = skillWidget.getBounds();

            if (bounds == null || bounds.isEmpty())
            {
                return;
            }

            drawHighlight(graphics, bounds, isF2p);
        }
    }

    private void drawHighlight(Graphics2D graphics, Rectangle bounds, boolean isF2p)
    {
        HighlightMode mode = isF2p ? config.f2p_highlightMode() : config.member_highlightMode();

        boolean isEnabled = isF2p ? config.f2p_skillsEnabled() : config.member_skillsEnabled();

        if (mode == HighlightMode.NONE || !isEnabled)
        {
            return;
        }

        if (mode == HighlightMode.FILL || mode == HighlightMode.BOTH)
        {
            Color fillColor = isF2p ? config.f2p_highlightColor_fill() : config.member_highlightColor_fill();

            int transparency = isF2p ? config.f2p_transparency_fill() : config.member_transparency_fill();
            int alpha = Math.max(
                0,
                Math.min(255, transparency)
            );

            graphics.setColor(new Color(
                fillColor.getRed(),
                fillColor.getGreen(),
                fillColor.getBlue(),
                alpha
            ));

            graphics.fillRect(
                bounds.x,
                bounds.y,
                bounds.width,
                bounds.height
            );
        }

        if (mode == HighlightMode.OUTLINE || mode == HighlightMode.BOTH)
        {
            Color outlineColor = isF2p ? config.f2p_highlightColor_outline() : config.member_highlightColor_outline();

            int transparency = isF2p ? config.f2p_transparency_outline() : config.member_transparency_outline();
            int alpha = Math.max(
                0,
                Math.min(255, transparency)
            );

            graphics.setColor(new Color(
                outlineColor.getRed(),
                outlineColor.getGreen(),
                outlineColor.getBlue(),
                alpha
            ));

            graphics.drawRect(
                bounds.x,
                bounds.y,
                bounds.width - 1,
                bounds.height - 1
            );
        }
    }
}
