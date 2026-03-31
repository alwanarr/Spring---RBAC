package com.admin.repository;

import java.util.List;
import java.util.UUID;

public interface ListRole {
    String getName();
    String getDescription();
    List<String> getMenus();
    String getId();
}
