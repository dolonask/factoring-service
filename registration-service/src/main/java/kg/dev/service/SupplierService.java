package kg.dev.service;

import kg.dev.entities.Bank;
import kg.dev.entities.Region;
import kg.dev.entities.Supplier;
import kg.dev.exceptions.EntityNotFoundException;
import kg.dev.mapper.FileDataMapper;
import kg.dev.model.BankInfoDTO;
import kg.dev.model.SupplierDto;
import kg.dev.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public SupplierDto createSupplier(SupplierDto supplierDto) {
        Supplier supplier = convertToEntity(supplierDto);
        Supplier savedSupplier = supplierRepository.save(supplier);
        return convertToDto(savedSupplier);
    }

    public SupplierDto updateSupplier(Long id, SupplierDto supplierDto) {
        Optional<Supplier> supplierOptional = supplierRepository.findById(id);
        if (supplierOptional.isPresent()) {
            Supplier supplier = supplierOptional.get();
            supplier.setName(supplierDto.getName());
            supplier.setEmail(supplierDto.getEmail());
            supplier.setPhone(supplierDto.getPhone());
            if (supplierDto.getAddress() != null) {
                supplier.setAddress(supplierDto.getAddress().getAddress());
                supplier.setLocation(supplierDto.getAddress().getLocation());
                if (supplierDto.getAddress().getRegion() != null && supplierDto.getAddress().getRegion().getId() != null) {
                    supplier.setRegion(new Region(supplierDto.getAddress().getRegion().getId()));
                }
            }
            supplier.setDateOfRegistration(supplierDto.getDateOfRegistration());
            supplier.setBankRequisite(supplierDto.getBankInfo().getBankRequisite());
            Supplier updatedSupplier = supplierRepository.save(supplier);
            return convertToDto(updatedSupplier);
        }
        return null;
    }

    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }

    public SupplierDto getSupplierById(Long id) {
        Optional<Supplier> supplierOptional = supplierRepository.findById(id);
        return supplierOptional.map(this::convertToDto).orElse(null);
    }

    public Page<SupplierDto> getAllSuppliers(int page, int size) {
        Page<Supplier> supplierPage = supplierRepository.findAll(PageRequest.of(page, size));
        return supplierPage.map(this::convertToDto);
    }

    private Supplier convertToEntity(SupplierDto supplierDto) {
        Supplier supplier = new Supplier();
        supplier.setName(supplierDto.getName());
        supplier.setEmail(supplierDto.getEmail());
        supplier.setPhone(supplierDto.getPhone());
        supplier.setDateOfRegistration(supplierDto.getDateOfRegistration());
        if (supplierDto.getBankInfo() != null){
            supplier.setBankRequisite(supplierDto.getBankInfo().getBankRequisite());
            supplier.setBank(new Bank(supplierDto.getBankInfo().getBankId()));
            supplier.setBik(supplierDto.getBankInfo().getBik());
        }
        supplier.setAgreementFile(FileDataMapper.toEntity(supplierDto.getAgreementFile()));
        if (supplierDto.getAddress() != null) {
            supplier.setAddress(supplierDto.getAddress().getAddress());
            supplier.setLocation(supplierDto.getAddress().getLocation());
            if (supplierDto.getAddress().getRegion() != null && supplierDto.getAddress().getRegion().getId() != null) {
                supplier.setRegion(new Region(supplierDto.getAddress().getRegion().getId()));
            }
        }

        return supplier;
    }

    private SupplierDto convertToDto(Supplier supplier) {
        SupplierDto supplierDto = new SupplierDto();
        supplierDto.setId(supplier.getId());
        supplierDto.setName(supplier.getName());
        supplierDto.setEmail(supplier.getEmail());
        supplierDto.setPhone(supplier.getPhone());
        supplierDto.setDateOfRegistration(supplier.getDateOfRegistration());

        BankInfoDTO bankInfoDTO = new BankInfoDTO();
        bankInfoDTO.setBankRequisite(supplier.getBankRequisite());
        bankInfoDTO.setBik(supplier.getBik());

        if (supplier.getBank() != null){
            bankInfoDTO.setBankName(supplier.getBank().getName());
            bankInfoDTO.setBankId(supplier.getBank().getId());
        }

        supplierDto.setBankInfo(bankInfoDTO);
        supplierDto.setAgreementFile(FileDataMapper.toDto(supplier.getAgreementFile()));
        return supplierDto;
    }

    public Supplier findById(Long organizationId) {
        return supplierRepository.findById(organizationId).orElseThrow(() -> new EntityNotFoundException(HttpStatus.NOT_FOUND.value(), "Нет данных о компании поставщике: " + organizationId));
    }
}
