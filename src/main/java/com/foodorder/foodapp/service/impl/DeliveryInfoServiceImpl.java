package com.foodorder.foodapp.service.impl;

import com.foodorder.foodapp.model.DeliveryInfo;
import com.foodorder.foodapp.repository.DeliveryInfoRepository;
import com.foodorder.foodapp.service.DeliveryInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeliveryInfoServiceImpl implements DeliveryInfoService {

    @Autowired
    private DeliveryInfoRepository deliveryInfoRepository;

    @Override
    public DeliveryInfo createDeliveryInfo(DeliveryInfo deliveryInfo) {
        return deliveryInfoRepository.save(deliveryInfo);
    }

    @Override
    public DeliveryInfo updateDeliveryInfo(Long id, DeliveryInfo updatedInfo) {
        Optional<DeliveryInfo> optionalInfo = deliveryInfoRepository.findById(id);
        if (optionalInfo.isPresent()) {
            DeliveryInfo info = optionalInfo.get();
            info.setDeliveryPersonName(updatedInfo.getDeliveryPersonName());
            info.setDeliveryPersonPhone(updatedInfo.getDeliveryPersonPhone());
            info.setEstimatedDeliveryTime(updatedInfo.getEstimatedDeliveryTime());
            info.setDeliveryInstructions(updatedInfo.getDeliveryInstructions());
            info.setDeliveryStatus(updatedInfo.getDeliveryStatus());
            info.setOrder(updatedInfo.getOrder());
            return deliveryInfoRepository.save(info);
        } else {
            throw new RuntimeException("DeliveryInfo with ID " + id + " not found.");
        }
    }

    @Override
    public DeliveryInfo getDeliveryInfoById(Long id) {
        return deliveryInfoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DeliveryInfo with ID " + id + " not found."));
    }

    @Override
    public List<DeliveryInfo> getAllDeliveryInfos() {
        return deliveryInfoRepository.findAll();
    }

    @Override
    public void deleteDeliveryInfo(Long id) {
        if (deliveryInfoRepository.existsById(id)) {
            deliveryInfoRepository.deleteById(id);
        } else {
            throw new RuntimeException("Cannot delete. DeliveryInfo with ID " + id + " not found.");
        }
    }
}
