package com.devfleet.maintenance.service;

import com.devfleet.maintenance.dto.ManutencaoRequestDTO;
import com.devfleet.maintenance.dto.ManutencaoResponseDTO;
import com.devfleet.maintenance.dto.mapper.ManutencaoMapper;
import com.devfleet.maintenance.entity.Manutencao;
import com.devfleet.maintenance.exceptions.MaintenanceNotFound;
import com.devfleet.maintenance.repository.ManutencaoRepository;
import com.devfleet.trip.dto.mapper.ViagemMapper;
import com.devfleet.vehicle.entity.Veiculo;
import com.devfleet.vehicle.exceptions.VehicleNotFound;
import com.devfleet.vehicle.repository.VeiculoRepository;
import com.devfleet.workshop.entity.Oficina;
import com.devfleet.workshop.exceptions.WorkShopNotFound;
import com.devfleet.workshop.repository.OficinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ManutencaoService {

    //Injeção de dependência
    private final ManutencaoRepository manutencaoRepository;

    private final VeiculoRepository veiculoRepository;

    private final OficinaRepository oficinaRepository;

    private final ManutencaoMapper manutencaoMapper;

    //Adicionar uma manutenção
    public ManutencaoResponseDTO postManutencao(ManutencaoRequestDTO manutencao){

        Oficina oficina = null;

        if (manutencao.oficinaId() != null){
            oficina = oficinaRepository.findById(manutencao.oficinaId()).orElseThrow(() ->
                    new WorkShopNotFound("Oficina não encontrada"));
        }

        Veiculo veiculo = veiculoRepository.findById(manutencao.veiculoId()).orElseThrow(() ->
                new VehicleNotFound("Veículo não encontrado"));

        Manutencao manutencaoEntity = manutencaoMapper.toEntity(manutencao, veiculo, oficina);
        manutencaoRepository.saveAndFlush(manutencaoEntity);
        return manutencaoMapper.toResponse(manutencaoEntity);
        }


    //Consultar manutenção
    public ManutencaoResponseDTO getManutencao(Long id){
        Manutencao manutencaoEntity =  manutencaoRepository.findById(id).orElseThrow(() ->
                new MaintenanceNotFound("Manutenção não encontrada"));

        return manutencaoMapper.toResponse(manutencaoEntity);
    }

    //Deletar manutenção
    public void deleteManutencao(Long id){
        ManutencaoResponseDTO exist = getManutencao(id);
        manutencaoRepository.deleteById(exist.id());
    }

    //Atualizar manutenção
    public ManutencaoResponseDTO putManutencao(Long id, ManutencaoRequestDTO manutencao){
        //Consumindo valor antigo
        Manutencao oldManutencao = manutencaoRepository.findById(id).orElseThrow(() ->
                new MaintenanceNotFound("Manutenção não encontrada"));

        //Builder
        Manutencao newManutencao = Manutencao.builder()
                .id(oldManutencao.getId())
                .custo(manutencao.custo() != null ?
                        manutencao.custo() : oldManutencao.getCusto())
                .dataAbertura(oldManutencao.getDataAbertura())
                .dataConclusao(manutencao.dataConclusao() != null ?
                        manutencao.dataConclusao() : oldManutencao.getDataConclusao())
                .descricao(manutencao.descricao() != null ?
                        manutencao.descricao() : oldManutencao.getDescricao())
                .oficina(oldManutencao.getOficina())
                .quilometragem(manutencao.quilometragem() != null ?
                        manutencao.quilometragem() : oldManutencao.getQuilometragem())
                .statusManutencao(manutencao.statusManutencao() != null ?
                        manutencao.statusManutencao() : oldManutencao.getStatusManutencao())
                .tipoManutencao(manutencao.tipoManutencao() != null ?
                        manutencao.tipoManutencao() : oldManutencao.getTipoManutencao())
                .veiculo(oldManutencao.getVeiculo())
                .build();

        manutencaoRepository.saveAndFlush(newManutencao);
        return manutencaoMapper.toResponse(newManutencao);
    }
}

