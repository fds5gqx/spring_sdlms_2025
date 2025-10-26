package org.zerock.sd_lms.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zerock.sd_lms.domain.AttachVO;
import org.zerock.sd_lms.domain.BoardVO;
import org.zerock.sd_lms.domain.Criteria;
import org.zerock.sd_lms.mappers.BoardMapper;

import java.util.List;

@Service
@Log4j2
@RequiredArgsConstructor
@Transactional
public class BoardService {

    private final BoardMapper boardMapper;

    public List<BoardVO> getList(Criteria criteria) {

        return boardMapper.getPage(criteria);
    }

    public int getTotal(Criteria criteria) {

        return boardMapper.getTotal(criteria);
    }

    public long register(BoardVO boardVO) {

        log.info("-----------------");

        int Count = boardMapper.insert(boardVO);

        Long bno = boardVO.getBno();

        List<AttachVO> attachVOList = boardVO.getAttachVOList();

        if(attachVOList != null && !attachVOList.isEmpty()) {
            for(AttachVO attachVO : attachVOList) {
                attachVO.setBno(bno);
                boardMapper.insertAttach(attachVO);
            }
        }

        return bno;
    }

    public List<BoardVO> list() {

        return boardMapper.getList();

    }

    public BoardVO get(long bno) {

        return boardMapper.select(bno);
    }

    public boolean modify(BoardVO boardVO, Long[] attachFileNums) {

        int count = boardMapper.update(boardVO);

        List<AttachVO> attachVOList = boardVO.getAttachVOList();

        if(attachFileNums != null && attachFileNums.length > 0) {
            boardMapper.deleteAttachFiles(attachFileNums);
        }

        if(attachVOList != null && !attachVOList.isEmpty() && count == 1) {
            for(AttachVO attachVO : attachVOList) {
                attachVO.setBno(boardVO.getBno());
                boardMapper.insertAttach(attachVO);
            }
        }

        return count == 1;
    }

    public boolean remove(long bno) {

        return true;
    }

}
