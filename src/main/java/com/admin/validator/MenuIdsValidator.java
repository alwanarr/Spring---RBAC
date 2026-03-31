package com.admin.validator;

import com.admin.entity.Menu;
import com.admin.repository.MenuRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.UUID;
@Component
@AllArgsConstructor
public class MenuIdsValidator implements ConstraintValidator<ValidMenuIds, Set<UUID>> {

    private final MenuRepository  menuRepository;

    @Override
    public boolean isValid(Set<UUID> menuIds, ConstraintValidatorContext constraintValidatorContext) {

        if (menuIds == null || menuIds.isEmpty()) return true;

        List<UUID> existingIds = menuRepository.findAllById(menuIds).stream()
                .map(Menu::getId)
                .toList();


        return existingIds.size() == menuIds.size();
    }
}
