package com.melodic.plushiehunt;

import com.hypixel.hytale.server.core.universe.PlayerRef;
import dev.rm20.thankmasquests.quest.LocationArea;
import dev.rm20.thankmasquests.quest.Quest;
import dev.rm20.thankmasquests.quest.QuestManager;
import dev.rm20.thankmasquests.quest.QuestObjective;
import dev.rm20.thankmasquests.quest.QuestRegistry;
import dev.rm20.thankmasquests.quest.QuestReward;

import java.util.Collections;
import java.util.List;


final class PlushieQuestBridge {
    static final String QUEST_ID = "plushie_hunt";
    static final String OBJECTIVE_ID = "find_plushies";
    private PlushieQuestBridge() {}


    static void registerQuest(int totalPlushies) {
        int target = Math.max(1, totalPlushies);
        Quest existing = QuestRegistry.INSTANCE.getQuest(QUEST_ID);
        if (existing != null && !existing.getObjectives().isEmpty()
                && existing.getObjectives().get(0).getCount() == target) {
            return;
        }

        QuestObjective objective = new QuestObjective.Custom(
                OBJECTIVE_ID,
                "Find hidden plushies",
                target,
                (LocationArea) null,
                null,
                null
        );
        QuestReward rewards = new QuestReward(
                0,
                Collections.emptyList(),
                "You found all the hidden plushies!"
        );
        Quest quest = new Quest(
                QUEST_ID,
                "Plushie Hunt",
                "Find all hidden plushies scattered around the world.",
                List.of(objective),
                rewards,
                null,
                null,
                null,
                null,
                null,
                true,
                false,
                Collections.emptyList(),
                null,
                Collections.emptyList()
        );
        QuestRegistry.INSTANCE.register(quest);
    }

    static void onPlushieInteracted(PlayerRef player, int foundCount, int totalPlushies) {
        if (player == null) return;
        registerQuest(totalPlushies);

        if (QuestManager.INSTANCE.isQuestCompleted(player, QUEST_ID)) {
            return;
        }
        if (!QuestManager.INSTANCE.isQuestActive(player, QUEST_ID)) {
            if (QuestManager.INSTANCE.startQuest(player, QUEST_ID)) {
                QuestManager.INSTANCE.trackQuest(player, QUEST_ID);
            }
        }
        QuestManager.INSTANCE.setObjectiveProgress(player, QUEST_ID, OBJECTIVE_ID, foundCount, true);
    }
}
