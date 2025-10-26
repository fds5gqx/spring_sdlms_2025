package org.zerock.sd_lms.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zerock.sd_lms.domain.Criteria;
import org.zerock.sd_lms.domain.ReplyVO;
import org.zerock.sd_lms.mappers.ReplyMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
@Transactional
public class ReplyService {

    private final ReplyMapper replyMapper;

    public Long register(ReplyVO replyVO) {

        replyMapper.insert(replyVO);

        return replyVO.getRno();
    }

    public int getReplyCountOfBoard(Long bno) {

        return replyMapper.getTotal(null, bno);
    }

    public ReplyVO get(Long rno) {

        return replyMapper.selectOne(rno);
    }

    public boolean modify(ReplyVO replyVO) {

        return replyMapper.updateOne(replyVO) == 1;
    }

    public boolean remove(Long rno) {

        return replyMapper.deleteOne(rno) == 1;
    }

    public List<ReplyVO> getListWithBno(Criteria cri, Long bno) {

        return replyMapper.getList(cri, bno);
    }

    public int getTotalWithBno(Criteria cri, Long bno) {

        return replyMapper.getTotal(cri, bno);
    }
}
