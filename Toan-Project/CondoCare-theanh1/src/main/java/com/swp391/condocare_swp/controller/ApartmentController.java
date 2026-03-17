package com.swp391.condocare_swp.controller;

import com.swp391.condocare_swp.entity.Apartment;
import com.swp391.condocare_swp.entity.Fee;
import com.swp391.condocare_swp.service.ApartmentService;
import com.swp391.condocare_swp.service.BuildingService;
import com.swp391.condocare_swp.service.CloudinaryService; // Import service upload ảnh
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
@Slf4j
public class ApartmentController {

    private final ApartmentService apartmentService;
    private final BuildingService buildingService;
    private final CloudinaryService cloudinaryService; // Inject service xử lý ảnh

    @GetMapping("/apartments")
    public String listApartments(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "buildingId", required = false) String buildingId,
            @RequestParam(value = "status", required = false) Apartment.ApartmentStatus status,
            @RequestParam(value = "rentalStatus", required = false) Apartment.RentalStatus rentalStatus,
            @RequestParam(defaultValue = "1") int pageNo,
            Model model) {

        int pageSize = 10;
        Page<Apartment> page = apartmentService.filterApartments(keyword, buildingId, status, rentalStatus, pageNo - 1, pageSize);

        model.addAttribute("apartments", page.getContent());
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());
        model.addAttribute("buildings", buildingService.getBuildings(null));
        model.addAttribute("keyword", keyword);
        model.addAttribute("buildingId", buildingId);
        model.addAttribute("status", status);
        model.addAttribute("rentalStatus", rentalStatus);

        return "apartment-list";
    }

    @GetMapping("/apartments/view/{id}")
    public String viewApartment(@PathVariable("id") String id, Model model) {
        Apartment apt = apartmentService.getApartmentById(id);
        if (apt == null) return "redirect:/dashboard/apartments";
        model.addAttribute("apartment", apt);
        return "apartment-view";
    }

    @GetMapping("/apartments/add")
    public String showAddForm(Model model) {
        Apartment apt = new Apartment();

        List<Fee> initialFees = new ArrayList<>();
        initialFees.add(createDefaultFee(Fee.FeeType.MANAGEMENT, "Phí quản lý"));
        initialFees.add(createDefaultFee(Fee.FeeType.SERVICE, "Phí dịch vụ"));
        initialFees.add(createDefaultFee(Fee.FeeType.PARKING, "Phí gửi xe"));
        initialFees.add(createDefaultFee(Fee.FeeType.OTHER, "Phí khác"));
        apt.setFees(initialFees);

        model.addAttribute("apartment", apt);
        model.addAttribute("buildings", buildingService.getBuildings(null));
        model.addAttribute("isEdit", false);
        return "apartment-form";
    }

    @GetMapping("/apartments/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Apartment apt = apartmentService.getApartmentById(id);
        if (apt == null) return "redirect:/dashboard/apartments";

        if (apt.getFees() == null || apt.getFees().isEmpty()) {
            List<Fee> initialFees = new ArrayList<>();
            initialFees.add(createDefaultFee(Fee.FeeType.MANAGEMENT, "Phí quản lý"));
            initialFees.add(createDefaultFee(Fee.FeeType.SERVICE, "Phí dịch vụ"));
            apt.setFees(initialFees);
        }

        model.addAttribute("apartment", apt);
        model.addAttribute("buildings", buildingService.getBuildings(null));
        model.addAttribute("isEdit", true);
        return "apartment-form";
    }

    @PostMapping("/apartments/save")
    public String saveApartment(@ModelAttribute("apartment") Apartment apartment,
                                @RequestParam(value = "imageFile", required = false) MultipartFile imageFile, // Xử lý file ảnh
                                @RequestParam(value = "isEdit", defaultValue = "false") boolean isEdit,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        try {
            // 1. Xử lý Upload Ảnh lên Cloudinary
            if (imageFile != null && !imageFile.isEmpty()) {
                String imageUrl = cloudinaryService.uploadImage(imageFile);
                apartment.setImages(imageUrl); // Lưu URL trả về từ Cloudinary
            } else if (isEdit) {
                // Nếu đang Edit mà không upload ảnh mới -> Giữ lại ảnh cũ từ DB
                Apartment existingApt = apartmentService.getApartmentById(apartment.getId());
                if (existingApt != null) {
                    apartment.setImages(existingApt.getImages());
                }
            }

            // 2. Xử lý lưu dữ liệu Căn hộ
            if (!isEdit) {
                if (apartmentService.checkDuplicateApartment(
                        apartment.getBuilding().getId(),
                        apartment.getFloor(),
                        apartment.getNumber())) {

                    model.addAttribute("errorMessage", "Thất bại! Căn hộ số " + apartment.getNumber() +
                            " tại Tầng " + apartment.getFloor() + " đã tồn tại trong tòa nhà này.");
                    model.addAttribute("buildings", buildingService.getBuildings(null));
                    model.addAttribute("isEdit", false);
                    return "apartment-form";
                }

                apartmentService.saveApartment(apartment);
                redirectAttributes.addFlashAttribute("successMessage", "Thêm mới căn hộ và cấu hình phí thành công!");
            } else {
                apartmentService.saveApartment(apartment);
                redirectAttributes.addFlashAttribute("successMessage", "Cập nhật căn hộ và cấu hình phí thành công!");
            }
        } catch (Exception e) {
            log.error("Lỗi khi lưu Apartment: ", e);
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi hệ thống: " + e.getMessage());
        }
        return "redirect:/dashboard/apartments";
    }

    @GetMapping("/apartments/delete/{id}")
    public String deleteApartment(@PathVariable("id") String id, RedirectAttributes redirectAttributes) {
        try {
            apartmentService.deleteApartment(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa căn hộ thành công!");
        } catch (Exception e) {
            log.error("Lỗi khi xóa Apartment ID {}: ", id, e);
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể xóa do căn hộ đang có ràng buộc dữ liệu!");
        }
        return "redirect:/dashboard/apartments";
    }

    // ==========================================
    // API TRẢ VỀ THYMELEAF FRAGMENT (Cho AJAX Dropdown Form Hợp đồng)
    // ==========================================
    @GetMapping("/apartments/load-apartments")
    public String loadApartmentsForDropdown(@RequestParam("buildingId") String buildingId,
                                            @RequestParam(value = "selectedId", required = false) String selectedId,
                                            Model model) {
        List<Apartment> apartments = apartmentService.getApartmentsByBuilding(buildingId);
        model.addAttribute("aptList", apartments);
        model.addAttribute("selectedAptId", selectedId);
        return "contract-form :: apartmentOptions";
    }

    private Fee createDefaultFee(Fee.FeeType type, String name) {
        Fee fee = new Fee();
        fee.setType(type);
        fee.setName(name);
        fee.setAmount(0f);
        fee.setEffectiveFrom(LocalDate.now());
        fee.setEffectiveTo(LocalDate.now().plusYears(1));
        return fee;
    }
}