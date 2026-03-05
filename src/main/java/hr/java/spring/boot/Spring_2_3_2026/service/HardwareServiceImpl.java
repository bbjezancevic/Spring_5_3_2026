package hr.java.spring.boot.Spring_2_3_2026.service;

import hr.java.spring.boot.Spring_2_3_2026.domain.Hardware;
import hr.java.spring.boot.Spring_2_3_2026.domain.Type;
import hr.java.spring.boot.Spring_2_3_2026.dto.HardwareDTO;
import hr.java.spring.boot.Spring_2_3_2026.repository.HardwareRepository;
import hr.java.spring.boot.Spring_2_3_2026.repository.SpringDataHardwareRepository;
import hr.java.spring.boot.Spring_2_3_2026.repository.SpringDataTypeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class HardwareServiceImpl implements HardwareService{
//    private HardwareRepository hardwareRepository;
    private SpringDataHardwareRepository hardwareRepository;
    private SpringDataTypeRepository typeRepository;

    @Override
    public List<HardwareDTO> getAllHardware() {
        return hardwareRepository.findAll().stream().map(this::convertHardwareToHardwareDTO).toList();
    }

    @Override
    public List<HardwareDTO> getHardwareByCode(String hardwareCode) {
        return hardwareRepository.findByCode(hardwareCode).stream().map(this::convertHardwareToHardwareDTO).toList();
    }

    @Override
    public Integer saveNewHardware(HardwareDTO hardware) {
        return hardwareRepository.save(convertHardwareDtoToHardware(hardware)).getId();
    }

    @Override
    public Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id) {
        Optional<Hardware> hardwareToUpdate = hardwareRepository.findById(id);

        if (hardwareToUpdate.isPresent()) {
            Hardware hardware = hardwareToUpdate.get();
            hardware.setName(hardware.getName());
            hardware.setCode(hardwareDTO.getHardwareCode());
            hardware.setPrice(hardwareDTO.getHardwarePrice());
            hardware.setType(typeRepository.findByName(hardwareDTO.getTypeName()));
            hardware.setStock(hardwareDTO.getHardwareStock());
            Hardware updatedHardware = hardwareRepository.save(hardware);
            return Optional.of(convertHardwareToHardwareDTO(updatedHardware));
        }

        return Optional.empty();
    }

    @Override
    public boolean hardwareByIdExists(Integer id) {
        return hardwareRepository.findById(id).isPresent();
    }

    @Override
    public boolean deleteHardwareById(Integer id) {
        if (hardwareByIdExists(id)){
            hardwareRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    private HardwareDTO convertHardwareToHardwareDTO(Hardware hardware) {
        return new HardwareDTO(hardware.getName(), hardware.getCode(), hardware.getPrice(),
                hardware.getType().getName(), hardware.getStock());
    }

    private Hardware convertHardwareDtoToHardware (HardwareDTO hardwareDTO) {
        Hardware hardware = new Hardware();
        hardware.setName(hardwareDTO.getHardwareName());
        hardware.setCode(hardwareDTO.getHardwareCode());
        hardware.setPrice(hardwareDTO.getHardwarePrice());
        Type type = typeRepository.findByName(hardwareDTO.getTypeName());
        if (type == null) {
            throw  new IllegalArgumentException("Type with name '" + hardwareDTO.getTypeName() + "' not found.");
        }
        hardware.setType(type);
        hardware.setStock(hardwareDTO.getHardwareStock());
        return hardware;
    }
}
