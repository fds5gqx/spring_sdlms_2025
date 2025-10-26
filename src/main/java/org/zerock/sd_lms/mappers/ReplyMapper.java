package org.zerock.sd_lms.mappers;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.zerock.sd_lms.domain.Criteria;
import org.zerock.sd_lms.domain.ReplyVO;

import java.util.List;

@Mapper
public interface ReplyMapper {

    Long insert(ReplyVO replyVO);

    ReplyVO selectOne(Long rno);

    int deleteOne(Long rno);

    int updateOne(ReplyVO replyVO);

    List<ReplyVO> getList(@Param("cri") Criteria cri,
                          @Param("bno") Long bno);

    int getTotal(@Param("cri") Criteria cri,
                 @Param("bno") Long bno);

}
