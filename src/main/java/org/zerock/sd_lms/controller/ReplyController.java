package org.zerock.sd_lms.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.zerock.sd_lms.domain.*;
import org.zerock.sd_lms.service.ReplyService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reply")
@RequiredArgsConstructor
@Log4j2
public class ReplyController {

    private final ReplyService replyService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, Long>> register(@RequestBody ReplyVO replyVO, @AuthenticationPrincipal MemberVO memberVO) {

        if(memberVO == null || !memberVO.getUid().equals(replyVO.getReplyer())) {

            return ResponseEntity.badRequest().build();
        }

        Long rno = replyService.register(replyVO);

        int replyCount = replyService.getReplyCountOfBoard(replyVO.getBno());

        return ResponseEntity.ok(Map.of("RNO", rno, "COUNT", (long) replyCount));
    }

    @GetMapping("/{rno}")
    public ReplyVO get(@PathVariable("rno") Long rno) {

        return replyService.get(rno);
    }

    @DeleteMapping("/{rno}")
    public Map<String, Boolean> delete(@PathVariable("rno") Long rno) {

        boolean result = replyService.remove(rno);

        return Map.of("result", result);
    }

    @PutMapping("/{rno}")
    public Map<String, Boolean> modify(
            @PathVariable("rno") Long rno,
            @RequestBody ReplyVO replyVO) {

        replyVO.setRno(rno);
        boolean result = replyService.modify(replyVO);

        return Map.of("result", result);
    }

    @GetMapping("/list/{bno}")
    public Map<String, Object> getListOfBoard(@PathVariable("bno") Long bno, Criteria criteria) {

        log.info("bno : " + bno);
        log.info(criteria);

        List<ReplyVO> replyList = replyService.getListWithBno(criteria, bno);

        int total = replyService.getTotalWithBno(criteria, bno);

        PageDTO pageDTO = new PageDTO(criteria, total);

        return Map.of("replyList", replyList, "pageDTO", pageDTO);

    }

}
