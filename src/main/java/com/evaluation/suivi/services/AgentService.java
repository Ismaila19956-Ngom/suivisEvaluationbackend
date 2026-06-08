package com.evaluation.suivi.services;

import com.evaluation.suivi.mappers.AgentMapper;
import com.evaluation.suivi.models.AgentDTO;
import com.evaluation.suivi.repositories.AgentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AgentService {
    private final AgentRepository agentRepository;
    private final AgentMapper agentMapper;

    @Transactional(readOnly = true)
    public List<AgentDTO> getAllAgents() {
        return agentMapper.toDtoList(agentRepository.findAll());
    }
}
