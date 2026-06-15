package com.dating.model;

import com.dating.model.Invitation;
import com.dating.model.UserProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataStore {
    public static Map<Integer, UserProfile> profiles = new HashMap<>();
    public static List<Invitation> invitations = new ArrayList<>();

    static {
        profiles.put(1, new UserProfile(1, "клоун", "спорт, музика", "Привіт, я транс", "Мій номер: 111-111"));
        profiles.put(2, new UserProfile(2, "шлюха", "кіно, книги", "Привіт, я строьмна", "Мій номер: 222-222"));
        profiles.put(3, new UserProfile(3, "рома", "спорт, танці", "Привіт, я дурак", "Мій номер: 333-333"));
        profiles.put(4, new UserProfile(4, "данічка", "секс, гемблінг, наркотики, реп, шлюхи", "Привіт, я данічка", "Мій номер: 444-444"));

    }

    public static List<UserProfile> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>(profiles.values());
        }
        return profiles.values().stream()
                .filter(p -> p.getKeywords().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public static boolean hasAccessToPrivateInfo(int viewerId, int targetId) {
        if (viewerId == targetId) return true;
        for (Invitation inv : invitations) {
            if ((inv.getSenderId() == targetId && inv.getReceiverId() == viewerId) ||
                    (inv.getSenderId() == viewerId && inv.getReceiverId() == targetId && inv.isAccepted())) {
                return true;
            }
        }
        return false;
    }
}
