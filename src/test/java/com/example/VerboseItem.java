package com.example;

public class VerboseItem
{
//    public class MyType
//    {
        public String name;
    public String examine;
    public int id;
    public int quant;
    public int slot;
    public boolean noted;
    public String comment;

        public VerboseItem(int id, int quant, int slot, boolean noted)
        {
            this.id = 0;
            this.id = id;
            this.quant = quant;
            this.slot = slot;
            this.noted = noted;
        }

    public VerboseItem(int id, int quant, int slot, boolean noted, String name, String examine, String comment)
    {
        this.id = id;
        this.quant = quant;
        this.slot = slot;
        this.noted = noted;
        this.name = name;
        this.examine = examine;
        this.comment = comment;
    }

    public static VerboseItem initialize ()
    {
//            VerboseItem vitem = new VerboseItem(-1, -1, -1, false, "name", "examine", "comment");
            return   new VerboseItem(-1, -1, -1, false, "name", "examine", "comment");
    }
//            VerboseItem vitem = new VerboseItem(-1, -1, -1, false, "name", "examine", "comment");

//    }
}
