package com.E3N.dict.application.fundsRecovery.dto;

import com.E3N.dict.service.fundsRecovery.ContactInformationDto;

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
