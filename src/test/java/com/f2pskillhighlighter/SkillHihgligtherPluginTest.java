
package com.f2pskillhighlighter;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class SkillHihgligtherPluginTest
{
    public static void main(String[] args) throws Exception
    {
        ExternalPluginManager.loadBuiltin(SkillHighlighterPlugin.class);
        RuneLite.main(args);
    }
}
