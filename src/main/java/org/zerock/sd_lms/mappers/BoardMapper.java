package org.zerock.sd_lms.mappers;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.zerock.sd_lms.domain.AttachVO;
import org.zerock.sd_lms.domain.BoardVO;
import org.zerock.sd_lms.domain.Criteria;

import java.util.List;

@Mapper
public interface BoardMapper {

    List<BoardVO> getList();

    List<BoardVO> getPage(Criteria criteria);

    int getTotal(Criteria criteria);

    int insert(BoardVO boardVO);

    BoardVO select(long bno);

    int update(BoardVO boardVO);

    int insertAttach(AttachVO attachVO);

    void deleteAttachFiles(@Param("anos") Long[] anos);

}
