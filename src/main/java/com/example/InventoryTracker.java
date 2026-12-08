package com.example;

import net.runelite.api.Client;
import net.runelite.api.Item;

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
        // code stuff
        for (int i = 0; i < 27; i++)
        {
            Item item = items[i];
//            VerboseItem vitem = new VerboseItem(-1, -1, -1, false, "name", "examine", "comment");
            VerboseItem vitem = VerboseItem.initialize();

            vitem.id = item.getId();
            vitem.quant = item.getQuantity();
            vitem.name = client.getItemDefinition(item.getId()).getName();
            vitem.slot = i;
            vitem.examine = "idk";
            vitem.comment = "Fresh from the item fields.";
            vitem.noted = client.getItemDefinition(item.getId()).getNote() != -1;
            // todo how work? ^
            out[i] = vitem;
        }

        return out;
    }

    public String catchAndCompare(VerboseItem[] before, VerboseItem[] after)
    {
        String out = "";
//        VerboseItem[] delta = new VerboseItem[27];
        //codes
        out  = superComputeSolveMatrixItemDeltaHunterResolver(before, after);
        return out;
    }

    public String superComputeSolveMatrixItemDeltaHunterResolver(VerboseItem[] before, VerboseItem[] after)
    {
        String out = "";
        VerboseItem[] delta = new VerboseItem[27];
      //do magic
        return out;
    }
}
