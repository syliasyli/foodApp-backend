package com.foodorder.foodapp.service;

import com.foodorder.foodapp.model.DeliveryInfo;

import java.util.List;

public interface DeliveryInfoService {
    DeliveryInfo createDeliveryInfo(DeliveryInfo deliveryInfo);
    DeliveryInfo updateDeliveryInfo(Long id, DeliveryInfo updatedInfo);
    DeliveryInfo getDeliveryInfoById(Long id);
    List<DeliveryInfo> getAllDeliveryInfos();
    void deleteDeliveryInfo(Long id);
}
