package com.bank.transfer.services;

import com.bank.transfer.dto.AuditDto;

import java.util.List;

public interface AuditService {
    List<AuditDto> findAll();
}
