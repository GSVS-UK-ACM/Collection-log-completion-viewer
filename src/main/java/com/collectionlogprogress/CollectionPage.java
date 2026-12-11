package com.collectionlogprogress;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import net.runelite.api.gameval.ItemID;
import net.runelite.client.game.ItemVariationMapping;

final class CollectionPage
{
    private final int definitionId;
    private final int[][] itemIdsBySlot;

    CollectionPage(int[] itemIds)
    {
        this(-1, itemIds);
    }

    CollectionPage(int definitionId, int[] itemIds)
    {
        this.definitionId = definitionId;
        itemIdsBySlot = new int[itemIds.length][];
        for (int itemIndex = 0; itemIndex < itemIds.length; itemIndex++)
        {
            Collection<Integer> variations = getSlotItemIds(itemIds[itemIndex]);
            int[] slotItemIds = new int[variations.size()];
            int variationIndex = 0;
            for (int variation : variations)
            {
                slotItemIds[variationIndex++] = variation;
            }
            itemIdsBySlot[itemIndex] = slotItemIds;
        }
    }

    private static Collection<Integer> getSlotItemIds(int itemId)
    {
        switch (itemId)
        {
            // The numbered shards fill separate Collection Log slots.
            case ItemID.ODIUM_SHARD1:
            case ItemID.ODIUM_SHARD2:
            case ItemID.ODIUM_SHARD3:
            case ItemID.MALEDICTION_SHARD1:
            case ItemID.MALEDICTION_SHARD2:
            case ItemID.MALEDICTION_SHARD3:
                return Collections.singletonList(itemId);
            case ItemID.COAL_BAG:
            case ItemID.GEM_BAG:
                return ItemVariationMapping.getVariations(ItemVariationMapping.map(itemId));
            default:
                return ItemVariationMapping.getVariations(itemId);
        }
    }

    int getDefinitionId()
    {
        return definitionId;
    }

    int getTotal()
    {
        return itemIdsBySlot.length;
    }

    int countObtained(Set<Integer> obtainedItems)
    {
        int count = 0;
        for (int[] slotItemIds : itemIdsBySlot)
        {
            for (int itemId : slotItemIds)
            {
                if (obtainedItems.contains(itemId))
                {
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}
