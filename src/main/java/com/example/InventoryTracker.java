package com.example;

import net.runelite.api.Client;
import net.runelite.api.Item;
import net.runelite.api.ItemComposition;

//public class InventoryTracker
//{
////    pinv
//    public Item[] pinvNow = new Item[27];
//    public Item[] pinvLast = new Item[27];
//
////    binv
//    public Item[] bankNow = new Item[27];
//    public Item[] bankLast = new Item[27];
//
//
//    public Item[] catchAndCompare(Item[] before, Item[] after)
//    {
//        Item[] delta = new Item[27];
//        //codes
//        return delta;
//    }
//
//    public String superComputeSolveMatrixItemDeltaHunterResolver()
//    {
//
//    }
//}




public class InventoryTracker
{

    public Client client;

    public InventoryTracker(Client client)
    {
        this.client = client;
    }

//    public ver
    //    pinv
    public VerboseItem[] pinvNow = new VerboseItem[27];
    public VerboseItem[] pinvLast = new VerboseItem[27];

    //    binv
    public VerboseItem[] bankNow = new VerboseItem[27];
    public VerboseItem[] bankLast = new VerboseItem[27];


    public VerboseItem[] scanPinv(Item[] items)
    {
        VerboseItem[] out = new VerboseItem[27];
//        VerboseItem[] out = new VerboseItem[27];

        for (int i = 0; i < 27; i++)
        {
            out[i] = VerboseItem.initialize();
            out[i].id = -1;
            out[i].quant = 0;
            out[i].name = "nullitem";
            out[i].slot = i;
        }
        // code stuff
        for (int i = 0; i < Math.min(items.length, 27); i++)
        {
            Item item = items[i];
//            Item item = items[i];

            if (item == null)
            {
                continue;
            }

            ItemComposition definition = client.getItemDefinition(item.getId());

//            VerboseItem vitem = new VerboseItem(-1, -1, -1, false, "name", "examine", "comment");
            VerboseItem vitem = VerboseItem.initialize();

            if (item == null)
            {
                vitem.id = -1;
                vitem.quant = 0;
                vitem.name = "nullitem";
                vitem.slot = i;
                out[i] = vitem;
                continue;
            }

            vitem.id = item.getId();
            vitem.quant = item.getQuantity();

            //TODO i think the nasty demon is here maybe...
//            if (vitem.id == null)
            // or not... but thats a clue
//            vitem.name = client.getItemDefinition(item.getId()).getName();
            if (definition == null)
            {
                vitem.name = "unknown";
            }
            else
            {
                vitem.name = definition.getName();
                vitem.noted = definition.getNote() != -1;
            }
            vitem.slot = i;
            vitem.examine = "idk";
            vitem.comment = "Fresh from the item fields.";
//            vitem.noted = client.getItemDefinition(item.getId()).getNote() != -1;
            // todo how work? ^

            //anti null shield mythic rare +17
            if (vitem.name == null |  vitem.name == "null")
            {
                vitem.name = "nullitem";
            }
//                ][]][][][][]
            out[i] = vitem;  /*[]{{}{}*/
        }

        return out;
    }

    public String catchAndCompare(VerboseItem[] before, VerboseItem[] after)
    {
        String out = "";
//        VerboseItem[] delta = new VerboseItem[27];
        //codes
        out  = superComputeSolveMatrixItemDeltaHunterResolverGPTEdition(before, after);
        return out;
    }

    public String superComputeSolveMatrixItemDeltaHunterResolverGPTEdition(VerboseItem[] before, VerboseItem[] after)
    {
        //tddo todo may god have peace onm my soul as i try to reowrk even a smidgen of this :pray-intense:

        String out1 = "";
        VerboseItem[] delta = new VerboseItem[27];
        ExamplePlugin.ftgStartIndex = ExamplePlugin.ftgLastIndex;
      //do magic


//        public String superComputeSolveMatrixItemDeltaHunterResolverGPTEdition(VerboseItem[] before, VerboseItem[] after)
        {
    //wait how extra curly-noerror am i stupid? quote arer yoo here i need help
            StringBuilder out2 = new StringBuilder();

            boolean[] beforeMatched = new boolean[before.length];
            boolean[] afterMatched = new boolean[after.length];

            // PHASE 1: Match items that stayed in the same slot.
            for (int i = 0; i < before.length; i++)
            {
                if (i >= after.length) break;

                VerboseItem oldItem = before[i];
                VerboseItem newItem = after[i];

                if (oldItem == null || newItem == null) continue;
                if (oldItem.id == -1 || newItem.id == -1) continue;

                if (oldItem.id == newItem.id)
                {
                    beforeMatched[i] = true;
                    afterMatched[i] = true;

                    if (oldItem.quant != newItem.quant)
                    {
                        out2.append("STACK | ")
                                .append(oldItem.name)
                                .append(" | ")
                                .append(oldItem.quant)
                                .append(" -> ")
                                .append(newItem.quant)
                                .append(" | Slot: ")
                                .append(i)
                                .append("\n");

//                                int qdelta = newItem.quant - oldItem.quant;
//                                int qdelta = oldItem.quant - newItem.quant;
                        //nvmd it was right the first time lol
                                int qdelta = newItem.quant - oldItem.quant;

                                ExamplePlugin.forTheGlyphins[ExamplePlugin.ftgLastIndex] = new VerboseItem(newItem.id, newItem.quant, -999, false); //omg u didnt even use the var u summy lolasiodsakjdh
                                ExamplePlugin.forTheGlyphins[ExamplePlugin.ftgLastIndex] = new VerboseItem(newItem.id, qdelta, -999, false);
                                ExamplePlugin.ftgLastIndex ++;
                    }
                }
            }

            // PHASE 2: Find items that moved to another slot.
            for (int i = 0; i < before.length; i++)
            {
                VerboseItem oldItem = before[i];

                if (beforeMatched[i]) continue;
                if (oldItem == null || oldItem.id == -1) continue;

                for (int j = 0; j < after.length; j++)
                {
                    VerboseItem newItem = after[j];

                    if (afterMatched[j]) continue;
                    if (newItem == null || newItem.id == -1) continue;

                    if (oldItem.id == newItem.id)
                    {
                        beforeMatched[i] = true;
                        afterMatched[j] = true;

                        out2.append("MOVED | ")
                                .append(oldItem.name)
                                .append(" | Slot: ")
                                .append(i)
                                .append(" -> ")
                                .append(j);

                        if (oldItem.quant != newItem.quant)
                        {
                            out2.append(" | Quantity: ")
                                    .append(oldItem.quant)
                                    .append(" -> ")
                                    .append(newItem.quant);
                        }

                        out2.append("\n");

                        break;
                    }
                }
            }

            // PHASE 3: Items that disappeared.
            for (int i = 0; i < before.length; i++)
            {
                VerboseItem item = before[i];

                if (beforeMatched[i]) continue;
                if (item == null || item.id == -1) continue;

                out2.append("LEFT | ")
                        .append(item.name)
                        .append(" | Quantity: ")
                        .append(item.quant)
                        .append(" | Slot: ")
                        .append(i)
                        .append("\n");

//                ExamplePlugin.forTheGlyphins[ExamplePlugin.ftgLastIndex] = new VerboseItem((item.id * -1), item.quant, -999, false); //todo you morron lol
                ExamplePlugin.forTheGlyphins[ExamplePlugin.ftgLastIndex] = new VerboseItem(item.id, (item.quant * -1), -999, false);
                ExamplePlugin.ftgLastIndex ++;
            }

            // PHASE 4: Items that appeared.
            for (int i = 0; i < after.length; i++)
            {
                VerboseItem item = after[i];

                if (afterMatched[i]) continue;
                if (item == null || item.id == -1) continue;

                out2.append("ENTERED | ")
                        .append(item.name)
                        .append(" | Quantity: ")
                        .append(item.quant)
                        .append(" | Slot: ")
                        .append(i)
                        .append("\n");

                ExamplePlugin.forTheGlyphins[ExamplePlugin.ftgLastIndex] = new VerboseItem(item.id, item.quant, -999, false);
                ExamplePlugin.ftgLastIndex ++;
            }

            return out2.toString();
        }



//        return out1;
    }
}
