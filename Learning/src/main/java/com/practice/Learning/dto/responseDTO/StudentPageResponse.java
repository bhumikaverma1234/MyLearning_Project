package com.practice.Learning.dto.responseDTO;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentPageResponse {

    private List<ResponseDTO> content;
    private Integer currentPage;
    private Integer totalPages;
    private Integer pageSize;
    private Integer currentPageElements;
    private Long totalElements;


}
