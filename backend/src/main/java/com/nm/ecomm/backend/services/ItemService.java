package com.nm.ecomm.backend.services;

import com.nm.ecomm.backend.dtos.ItemRequest;
import com.nm.ecomm.backend.dtos.ItemResponse;

import java.util.List;

public interface ItemService {

    ItemResponse create(ItemRequest request);

    ItemResponse getById(Long id);

    List<ItemResponse> getAll();

    List<ItemResponse> getByUserId(Long userId);

    ItemResponse update(Long id, ItemRequest request);

    void delete(Long id);
}
