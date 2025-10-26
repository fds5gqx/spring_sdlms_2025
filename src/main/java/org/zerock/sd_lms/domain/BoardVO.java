package org.zerock.sd_lms.domain;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class BoardVO {

    private Long bno;
    private String title;
    private String writer;
    private String content;

    private LocalDateTime regDate;
    private LocalDateTime updateDate;

    private List<AttachVO> attachVOList;

}
