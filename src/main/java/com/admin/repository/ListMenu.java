package com.admin.repository;

import java.util.UUID;

public interface ListMenu {
    String getName();
    String getPath();
    UUID getParent();
    String getIcon();

}
