package com.E3N.dict.service.ownership.mocks.dto;

import com.E3N.dict.domain.modules.ownership.owner.Owner;
import com.E3N.dict.domain.shared.TypePerson;
import com.E3N.dict.domain.shared.TypeKey;
import com.E3N.dict.service.ownership.dto.EntryKeyDto;
import com.E3N.dict.service.ownership.dto.OwnerDto;
import com.E3N.test.Owner.RandomCNPJMock;
import com.E3N.test.Owner.RandomCpfMock;
import com.E3N.test.Owner.RandomInvalidNameMock;
import com.github.javafaker.Faker;

public abstract class OwnerDtoMock {
    private static final Faker faker = new Faker();

    public static OwnerDto getOwner(TypePerson typePerson, TypeKey typeKey) {
        var name = "";
        if (TypePerson.LEGAL_PERSON.equals(typePerson)) {
            name = faker.company().name().replaceAll("[^a-zA-Z0-9\\-_]", "");

            return new OwnerDto.Builder()
                    .name(name)
                    .tradeName(name)
                    .taxIdNumber(RandomCNPJMock.getRandomCNPJ())
                    .account(AccountDtoMock.mockAccountDto(typeKey))
                    .typePerson(typePerson)
                    .build();
        }
        name = faker.name().fullName().replaceAll("[^a-zA-Z ]", "");
        return new OwnerDto.Builder()
                .name(name)
                .taxIdNumber(RandomCpfMock.getRandomCFP())
                .account(AccountDtoMock.mockAccountDto(typeKey))
                .typePerson(typePerson)
                .build();
    }

    public static OwnerDto getInvalidOwner(TypePerson typePerson, TypeKey typeKey) {
        var name = "";
        if (TypePerson.LEGAL_PERSON.equals(typePerson)) {
            return new OwnerDto.Builder()
                    .name(RandomInvalidNameMock.getInvalidCompanyName())
                    .tradeName(RandomInvalidNameMock.getInvalidCompanyName())
                    .taxIdNumber(RandomCNPJMock.getRandomInvalidCNPJ(null))
                    .account(AccountDtoMock.mockAccountDto(typeKey))
                    .typePerson(typePerson)
                    .build();
        }
        name = faker.name().fullName().replaceAll("[^a-zA-Z ]", "");
        return new OwnerDto.Builder()
                .name(RandomInvalidNameMock.getInvalidName())
                .taxIdNumber(RandomCpfMock.getRandomInvalidCPF())
                .account(AccountDtoMock.mockAccountDto(typeKey))
                .typePerson(typePerson)
                .build();
    }

    public static OwnerDto from(Owner owner){
        if (owner.getType().equals(TypePerson.NATURAL_PERSON)){
            return new OwnerDto.Builder()
                    .name(owner.getName().getName())
                    .taxIdNumber(owner.getTaxIdNumber().getTaxIdNumber())
                    .account(AccountDtoMock.fromAccount(owner.getAccounts().getFirst()))
                    .typePerson(owner.getType())
                    .build();
        }
        return new OwnerDto.Builder()
                .name(owner.getName().getName())
                .tradeName(owner.getTradeName().getName())
                .taxIdNumber(owner.getTaxIdNumber().getTaxIdNumber())
                .account(AccountDtoMock.fromAccount(owner.getAccounts().getFirst()))
                .typePerson(owner.getType())
                .build();
    }

    public static OwnerDto fromDifferentAccount(Owner owner){
        if (owner.getType().equals(TypePerson.NATURAL_PERSON)){
            return new OwnerDto.Builder()
                    .name(owner.getName().getName())
                    .taxIdNumber(owner.getTaxIdNumber().getTaxIdNumber())
                    .account(AccountDtoMock.mockAccountDto(TypeKey.EMAIL))
                    .typePerson(owner.getType())
                    .build();
        }
        return new OwnerDto.Builder()
                .name(owner.getName().getName())
                .tradeName(owner.getTradeName().getName())
                .taxIdNumber(owner.getTaxIdNumber().getTaxIdNumber())
                .account(AccountDtoMock.mockAccountDto(TypeKey.EMAIL))
                .typePerson(owner.getType())
                .build();
    }

}
