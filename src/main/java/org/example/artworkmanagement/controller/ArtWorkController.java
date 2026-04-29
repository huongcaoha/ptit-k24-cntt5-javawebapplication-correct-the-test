package org.example.artworkmanagement.controller;

import jakarta.validation.Valid;
import org.example.artworkmanagement.model.dto.ArtworkAddDTO;
import org.example.artworkmanagement.model.dto.ArtworkEditDTO;
import org.example.artworkmanagement.model.entity.Artwork;
import org.example.artworkmanagement.service.ArtworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class ArtWorkController {
    @Autowired
    private ArtworkService artworkService;

    @GetMapping
    public String listArtWork(Model model , @PageableDefault(page = 0,size = 10,direction = Sort.Direction.ASC) Pageable pageable,
                              @RequestParam(required = false,name = "search",defaultValue = "") String search) {
        Page<Artwork> page = artworkService.findAllAndPagination(pageable,search);
        List<Integer> pages = new ArrayList<>();
        for(int i = 1 ; i <= page.getTotalPages() ;i++){
            pages.add(i);
        }
        model.addAttribute("artworks", page.getContent());
        model.addAttribute("pages", pages);
        model.addAttribute("currentPage", page.getNumber());
        model.addAttribute("pageSize", page.getSize());
        model.addAttribute("search",search);
        return "artworks";
    }

    @GetMapping("/add")
    public String addArtwork(Model model) {
        model.addAttribute("artwork", new ArtworkAddDTO());
        return "form-add";
    }

    @GetMapping("/edit/{id}")
    public String editArtwork(@PathVariable Long id, Model model,RedirectAttributes redirectAttributes) {
        ArtworkEditDTO artworkEditDTO = artworkService.findById(id);
        if(artworkEditDTO == null){
            redirectAttributes.addFlashAttribute("message", "Artwork Not Found");
            return "redirect:/";
        }
        model.addAttribute("artwork", artworkEditDTO);
        return "edit-artwork";
    }

    @PostMapping("/edit")
    public String handleEditArtwork(@Valid @ModelAttribute("artwork") ArtworkEditDTO artworkEditDTO,
                                    BindingResult bindingResult,RedirectAttributes redirectAttributes,Model model) {
        if(bindingResult.hasErrors()){
            model.addAttribute("artwork", artworkEditDTO);
            return "edit-artwork";
        }
        boolean result = artworkService.update(artworkEditDTO);
        if(result){
            redirectAttributes.addFlashAttribute("message", "Cập nhật danh sách thành công");
            return "redirect:/";
        }else {
            redirectAttributes.addFlashAttribute("error","Có lỗi xảy ra khi cập nhật tác phẩm");
            model.addAttribute("artwork", artworkEditDTO);
            return "edit-artwork";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteArtwork(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        String resultDelete = artworkService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", resultDelete);
        return "redirect:/";
    }

    @PostMapping("/save")
    public String handleSave(@Valid @ModelAttribute("artwork") ArtworkAddDTO artworkAddDTO,
                             BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()){
            model.addAttribute("artwork", artworkAddDTO);
            return "form-add";
        }
        boolean result = artworkService.save(artworkAddDTO);
        if (result) {
            redirectAttributes.addFlashAttribute("message","Thêm mới tác phẩm thành công");
            return "redirect:/";
        }else {
            model.addAttribute("artwork", artworkAddDTO);
            model.addAttribute("error","Có lỗi xảy ra thì thêm mới");
            return "form-add";
        }
    }
}
