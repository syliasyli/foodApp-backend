package com.foodorder.foodapp.service;

import com.foodorder.foodapp.model.Address;

import java.util.List;

public interface AddressService {
    Address createAddress(Address address);
    Address updateAddress(Long id, Address updatedAddress);
    Address getAddressById(Long id);
    List<Address> getAllAddresses();
    void deleteAddress(Long id);
}
