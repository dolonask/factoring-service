package kg.dev.service;

import kg.dev.entities.Supplier;
import kg.dev.model.EmployeeDTO;
import kg.dev.model.SupplierDto;
import kg.dev.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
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
            supplier.setAddress(supplierDto.getAddress());
            supplier.setDateOfRegistration(supplierDto.getDateOfRegistration());
            supplier.setBankRequisite(supplierDto.getBankRequisite());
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
        supplier.setAddress(supplierDto.getAddress());
        supplier.setDateOfRegistration(supplierDto.getDateOfRegistration());
        supplier.setBankRequisite(supplierDto.getBankRequisite());
        supplier.setAgreementFileId(supplierDto.getAgreementFileId());
        return supplier;
    }

    private SupplierDto convertToDto(Supplier supplier) {
        SupplierDto supplierDto = new SupplierDto();
        supplierDto.setId(supplier.getId());
        supplierDto.setName(supplier.getName());
        supplierDto.setEmail(supplier.getEmail());
        supplierDto.setPhone(supplier.getPhone());
        supplierDto.setAddress(supplier.getAddress());
        supplierDto.setDateOfRegistration(supplier.getDateOfRegistration());
        supplierDto.setBankRequisite(supplier.getBankRequisite());
        supplierDto.setAgreementFileId(supplier.getAgreementFileId());
        return supplierDto;
    }
}
