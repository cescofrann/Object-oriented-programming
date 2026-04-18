package it.polito.po.json;

public class JsonUtility {
    public static String toJson(Jsonable [] oggetti){
        StringBuffer sb = new StringBuffer();
        sb.append("[");
        for (Jsonable o : oggetti) {
            sb.append(o.toJson());
        }
        sb.append("]");
        return sb.toString();
    }
}
