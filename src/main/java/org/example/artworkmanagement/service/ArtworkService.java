package org.example.artworkmanagement.service;

import org.example.artworkmanagement.model.dto.ArtworkAddDTO;
import org.example.artworkmanagement.model.dto.ArtworkEditDTO;
import org.example.artworkmanagement.model.entity.Artwork;
import org.example.artworkmanagement.repository.ArtworkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ArtworkService {
    @Autowired
    private ArtworkRepository artworkRepository;

    public Page<Artwork> findAllAndPagination(Pageable pageable,String search) {
//        return artworkRepository.findAll(pageable);
        return artworkRepository.findAllAndSearch(pageable,search);
    }

    public boolean save(ArtworkAddDTO artworkAddDTO){
        try {
            Artwork newArtwork = Artwork
                    .builder()
                    .title(artworkAddDTO.getTitle())
                    .artist(artworkAddDTO.getArtist())
                    .date(artworkAddDTO.getDate())
                    .build();
            artworkRepository.save(newArtwork);
            return true;
        }catch (Exception ex){
            ex.printStackTrace();
            return false;
        }
    }

    public ArtworkEditDTO findById(Long id){
        Artwork artwork = artworkRepository.findById(id).orElse(null);
         if(artwork == null){
             return null;
         }
         return ArtworkEditDTO
                 .builder()
                 .id(artwork.getId())
                 .title(artwork.getTitle())
                 .artist(artwork.getArtist())
                 .date(artwork.getDate())
                 .build();
    }

    public boolean update(ArtworkEditDTO artworkEditDTO){
        try {
            Artwork artwork = Artwork
                    .builder()
                    .id(artworkEditDTO.getId())
                    .title(artworkEditDTO.getTitle())
                    .artist(artworkEditDTO.getArtist())
                    .date(artworkEditDTO.getDate())
                    .build();
            artworkRepository.save(artwork);
            return  true;
        }catch (Exception ex){
            ex.printStackTrace();
            return false;
        }
    }

    public String deleteById(Long id){
        Artwork artwork = artworkRepository.findById(id).orElse(null);
        if(artwork == null){
            return "Tác phẩm muốn xóa không tồn";
        }
        artworkRepository.delete(artwork);
        return "Xóa tác phẩm thành công";
    }

    public void dataSeed(){
        if (artworkRepository.count() == 0){
            List<Artwork> artworks = new ArrayList<>();
            Artwork artwork1 = Artwork
                    .builder()
                    .title("Đêm đầy sao")
                    .artist("Nguyễn Văn Hiếu")
                    .date(LocalDate.now())
                    .build();
            Artwork artwork2 = Artwork
                    .builder()
                    .title("Tác phẩm số 2")
                    .artist("Đỗ Gia Hưng")
                    .date(LocalDate.now())
                    .build();
            Artwork artwork3 = Artwork
                    .builder()
                    .title("Tác phẩm số 3")
                    .artist("Đặng Tô Ngọc Dũng")
                    .date(LocalDate.now())
                    .build();
            Artwork artwork4 = Artwork
                    .builder()
                    .title("Tác phẩm số 4")
                    .artist("Khánh Huyền")
                    .date(LocalDate.now())
                    .build();
            Artwork artwork5 = Artwork
                    .builder()
                    .title("Tác phẩm số 5")
                    .artist("Hồng Kỳ")
                    .date(LocalDate.now())
                    .build();
            Artwork artwork6 = Artwork
                    .builder()
                    .title("Tác phẩm số 6")
                    .artist("Khánh Linh")
                    .date(LocalDate.now())
                    .build();
            Artwork artwork7 = Artwork
                    .builder()
                    .title("Tác phẩm số 7")
                    .artist("Đặng Văn Thắng")
                    .date(LocalDate.now())
                    .build();
            Artwork artwork8 = Artwork
                    .builder()
                    .title("Tác phẩm số 8")
                    .artist("Trần An Ninh")
                    .date(LocalDate.now())
                    .build();
            Artwork artwork9 = Artwork
                    .builder()
                    .title("Tác phẩm số ")
                    .artist("Tạ Xuân Chiến")
                    .date(LocalDate.now())
                    .build();
            Artwork artwork10 = Artwork
                    .builder()
                    .title("Tác phẩm số 10")
                    .artist("Thế Kiên")
                    .date(LocalDate.now())
                    .build();
            artworks.add(artwork1);
            artworks.add(artwork2);
            artworks.add(artwork3);
            artworks.add(artwork4);
            artworks.add(artwork5);
            artworks.add(artwork6);
            artworks.add(artwork7);
            artworks.add(artwork8);
            artworks.add(artwork9);
            artworks.add(artwork10);
            artworkRepository.saveAll(artworks);
        }
    }
}
