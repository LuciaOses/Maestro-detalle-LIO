package com.example.myapplication_maestrodetalle_lio.placeholder;

import com.example.myapplication_maestrodetalle_lio.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlaceholderContent {

    public static final List<PlaceholderItem> ITEMS = new ArrayList<>();
    public static final Map<String, PlaceholderItem> ITEM_MAP = new HashMap<>();

    static {
        addItem(new PlaceholderItem("1", "Festival de Cosquín",
                "El Festival Nacional de Folklore de Cosquín es el más importante del país. Se realiza cada enero en la Plaza Próspero Molina, Córdoba.",
                R.drawable.cosquin));

        addItem(new PlaceholderItem("2", "Festival de Jesús María",
                "Festival Nacional de Doma y Folklore, con jineteadas, música y tradición.",
                R.drawable.jesus));

        addItem(new PlaceholderItem("3", "Festival de Malambo de Laborde",
                "Competencia nacional de malambo que promueve la danza tradicional argentina.",
                R.drawable.laborde));

        addItem(new PlaceholderItem("4", "Fiesta del Poncho",
                "Celebración catamarqueña que reúne artesanías, música y gastronomía.",
                R.drawable.poncho));

        addItem(new PlaceholderItem("5", "Festival de la Salamanca",
                "Evento cultural de Santiago del Estero que combina folklore y tradición.",
                R.drawable.salamanca));
    }

    private static void addItem(PlaceholderItem item) {
        ITEMS.add(item);
        ITEM_MAP.put(item.id, item);
    }

    public static class PlaceholderItem {
        public final String id;
        public final String content;
        public final String details;
        public final int imageResId;

        public PlaceholderItem(String id, String content, String details, int imageResId) {
            this.id = id;
            this.content = content;
            this.details = details;
            this.imageResId = imageResId;
        }

        @Override
        public String toString() {
            return content;
        }
    }
}
