package com.ruan.frameblog.services.v2;

import com.ruan.frameblog.models.v2.AddressV2;

import java.util.List;

public interface AddressServiceV2 {
    AddressV2 save (final AddressV2 user);
    List<AddressV2> getAll();

    AddressV2 get(Long id);

    AddressV2 update(Long id, AddressV2 user);

    void delete(Long id);
}
