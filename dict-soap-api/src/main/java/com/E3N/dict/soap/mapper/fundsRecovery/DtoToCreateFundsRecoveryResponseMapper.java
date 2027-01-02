package com.E3N.dict.soap.mapper.fundsRecovery;

import com.E3N.dict.application.fundsRecovery.dto.outPut.*;
import com.E3N.dict.service.fundsRecovery.TrackingGraphParametersDto;
import com.E3N.dict.soap.contract.*;
import com.E3N.shared.utils.DateHelper;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public final class DtoToCreateFundsRecoveryResponseMapper {

    public static CreateFundsRecoveryResponse toResponse(FundsRecoveryOutputDto dto){
        var response = new CreateFundsRecoveryResponse();
        response.setCorrelationId(UUID.randomUUID().toString());
        response.setFundsRecovery(fundsRecoveryType(dto));
        response.setResponseTime(DateHelper.fromInstant(Instant.now()));
        response.setSignature(UUID.randomUUID().toString());
        if (dto.trackingGraph() != null){
            var trackingGraph = trackingGraphType(dto.trackingGraph(), dto.createdTime(), dto.rootTransactionId(), dto.id());
            response.setTrackingGraph(trackingGraph);
        }
        return response;
    }

    private static FundsRecoveryType fundsRecoveryType(FundsRecoveryOutputDto dto){
        var funds = new FundsRecoveryType();
        funds.setRootTransactionId(dto.rootTransactionId());
        funds.setSituationType(SituationType.valueOf(dto.situationType().name()));
        funds.setId(dto.id());
        funds.setStatus(FundsRecoveryStatus.fromValue(dto.status().name()));
        funds.setReporterParticipant(dto.reporterParticipant());
        funds.setCreationTime(DateHelper.fromInstant(dto.createdTime()));
        funds.setLastModified(DateHelper.fromInstant(dto.lastModified()));
        return funds;
    }

    private static TrackingGraphType trackingGraphType(
            TrackingGraphOutputDto graph,
            Instant creationTime,
            String rootTransactionId,
            String fundsId
    ){
        var tracking = new TrackingGraphType();
        tracking.setParameters(parametersType(graph));
        tracking.setCreationTime(DateHelper.fromInstant(creationTime));
        tracking.setAccounts(fundsRecoveryAccountsType(graph.accounts()));
        tracking.setFundsRecoveryId(fundsId);
        tracking.setPersons(personsType(graph.persons()));
        tracking.setRootTransactionId(rootTransactionId);
        tracking.setFundsRecoveryId(fundsId);
        tracking.setTransactions(transactionsType(graph.transactions()));
        return tracking;
    }

    private static ParametersType parametersType(TrackingGraphOutputDto graph){
        var parameters = new ParametersType();
        parameters.setMinTransactionAmount(new BigDecimal(graph.minTransactionAmount()));
        parameters.setMaxHops(graph.maxHops());
        parameters.setHopWindow(graph.hopWindow());
        parameters.setMaxTransaction(graph.maxTransactions());
        return parameters;
    }

    private static FundsRecoveryAccountsType fundsRecoveryAccountsType(List<FundsRecoveryAccount> accounts){
        FundsRecoveryAccountsType list = new FundsRecoveryAccountsType();
        for (FundsRecoveryAccount acc : accounts){
            var account = new FundsRecoveryAccountType();
            account.setId(acc.id());
            account.setOpeningDate(DateHelper.fromInstant(acc.openingDate()));
            account.setOwnerId(acc.ownerId());
            account.setParticipant(acc.participant());
            list.getAccounts().add(account);
        }
        return list;
    }

    private static PersonsType personsType(List<Person> persons){
        var list = new PersonsType();
        for (Person p : persons){
            var personType = new PersonType();
            personType.setId(p.id());
            personType.setType(OwnerTypeEnum.valueOf(p.type().name()));
            list.getPersons().add(personType);
        }
        return list;
    }

    private static TransactionsType transactionsType(List<Transaction> transactions){
        var list = new TransactionsType();
        for (Transaction t : transactions){
            var transactionType = new TransactionType();
            transactionType.setAmount(t.amount());
            transactionType.setCreditorAccountId(t.creditorAccountId());
            transactionType.setDebtorAccountId(t.debtorAccountId());
            transactionType.setId(t.id());
            transactionType.setRefundableAmount(t.refundableAmount());
            transactionType.setSettlementTime(DateHelper.fromInstant(t.settlementTime()));
            list.getTransactions().add(transactionType);
        }
        return list;
    }

}
