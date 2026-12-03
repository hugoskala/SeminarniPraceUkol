package hra;

public enum Faze {;

    public enum FazeHry{
        ZACATEK,
        VI_O_KLICI,
        MA_KLIC,
        HOTOVO;


        public FazeHry dalsi(){
            int index = this.ordinal() + 1;
            if(index < FazeHry.values().length){
                return values()[index];
            }
            return this;
        }
    }

}
