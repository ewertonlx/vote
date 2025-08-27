package br.com.voting.vote.services.impl;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import br.com.voting.vote.dtos.AssociateDTO;
import br.com.voting.vote.exception.NotFoundException;
import br.com.voting.vote.models.Associate;
import br.com.voting.vote.services.AssociateService;

public class InMemoryAssociateServiceImpl implements AssociateService {
    private final Map<Long, Associate> db = new HashMap<>();
    private Long idCounter = 1L;

    @Override
    public void createAssociate(AssociateDTO associateDTO) {
        Associate associate = new Associate();
        associate.setId(idCounter++);
        associate.setName(associateDTO.getName());
        associate.setCpf(associateDTO.getCpf());
        db.put(associate.getId(), associate);
    }

    @Override
    public List<Associate> findAll() {
        return new ArrayList<>(db.values());
    }

    @Override
    public Associate findById(String id) {
        Long longId = Long.parseLong(id);
        if (!db.containsKey(longId)) {
            throw new NotFoundException("Associado não encontrado");
        }
        return db.get(longId);
    }

    @Override
    public void deleteAssociate(String id) {
        Long longId = Long.parseLong(id);
        if (!db.containsKey(longId)) {
            throw new NotFoundException("Associado não encontrado");
        }
        db.remove(longId);
    }

    @Override
    public void updateAssociate(AssociateDTO associateDTO, String id) {
        Long longId = Long.parseLong(id);
        Associate associate = findById(id);
        associate.setName(associateDTO.getName());
        associate.setCpf(associateDTO.getCpf());
        db.put(longId, associate);
    }
}
