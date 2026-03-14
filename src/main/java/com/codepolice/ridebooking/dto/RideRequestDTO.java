package com.codepolice.ridebooking.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class RideRequestDTO {
    @NotBlank(message = "Goturulme yeri qeyd olunmalidir.")
    private String pickupLocation;

    @NotBlank(message = "Teyinat noqtesi qeyd olunmalidir.")
    private String dropoffLocation;

    @Min(value = 1 ,message = "Sernisin sayi minimum 1 olmalidir.") @Max(value = 4 ,message = "Sernisin sayi maksimum 4 olmalidir.")
    private int passengerCount;

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public void setDropoffLocation(String dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        this.passengerCount = passengerCount;
    }
}
