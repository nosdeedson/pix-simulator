package com.E3N.pix.application.fundsRecovery.dto;

import com.E3N.pix.service.fundsRecovery.ContactInformationDto;

public record CreateContactInformationDto(
        String email,
        String phone
) {

    public ContactInformationDto toDto(){
        return new ContactInformationDto(
                email, phone
        );
    }
}
