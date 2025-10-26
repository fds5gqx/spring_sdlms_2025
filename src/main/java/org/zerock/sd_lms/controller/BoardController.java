package org.zerock.sd_lms.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.zerock.sd_lms.domain.*;
import org.zerock.sd_lms.service.BoardService;
import org.zerock.sd_lms.util.UpDownUtil;

import java.util.Arrays;
import java.util.List;

@Controller
@Log4j2
@RequiredArgsConstructor
@RequestMapping("/board")
public class BoardController {

    private final UpDownUtil upDownUtil;

    private final BoardService boardService;

    @GetMapping("/list")
    public void list(
            @ModelAttribute("cri") Criteria criteria,
            Model model){
        log.info("list.....");

        List<BoardVO> list = boardService.getList(criteria);

        log.info(list);

        model.addAttribute("list", list);

        PageDTO pageDTO = new PageDTO(criteria, boardService.getTotal(criteria));

        model.addAttribute("pageMaker", pageDTO);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/read/{bno}")
    public String read(
            @PathVariable("bno") Long bno,
            @ModelAttribute("cri") Criteria criteria,
            Model model){

        //log.info("job: " + job);
        log.info("bno: " + bno);

        BoardVO boardVO = boardService.get(bno);

        log.info("BoardVO: " + boardVO);

        model.addAttribute("vo", boardVO);

        return "board/read";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{bno}")
    public String modify(@PathVariable("bno") Long bno, @ModelAttribute("cri") Criteria criteria,
                         @AuthenticationPrincipal MemberVO memberVO, Model model){
        log.info("bno: " + bno);

        BoardVO boardVO = boardService.get(bno);

        log.info("BoardVO: " + boardVO);

        if(memberVO != null){
            if(!memberVO.getUid().equals(boardVO.getWriter())){
                throw new AccessDeniedException("NOT_OWNER");
            }
        }

        model.addAttribute("vo", boardVO);

        return "board/modify";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/register")
    public void register(){

    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/register")
    public String registerPost(
            BoardVO boardVO,
            @RequestParam(value="files", required = false) MultipartFile[] files,
            RedirectAttributes rttr){

        log.info("boardVO: " + boardVO);

        log.info("----------------------------");
        log.info("files: " + Arrays.toString(files));

        List<AttachVO> attachVOList = upDownUtil.upload(files);

        boardVO.setAttachVOList(attachVOList);

        Long bno = boardService.register(boardVO);

        rttr.addFlashAttribute("result", bno);

        return "redirect:/board/list";
    }

    @PreAuthorize("principal.username == #boardVO.writer")
    @PostMapping("/modify/{bno}")
    public String modify(
            @PathVariable("bno") Long bno,
            @RequestParam(value="files", required = false) MultipartFile[] files,
            @RequestParam(value="anos", required = false) Long[] anos,
            @RequestParam(value="fullNames", required = false) String[] fullNames,
            BoardVO boardVO){

        boardVO.setBno(bno);

        log.info("boardVO: " + boardVO);

        List<AttachVO> attachVOList = upDownUtil.upload(files);

        if(attachVOList != null && attachVOList.size() > 0){
            boardVO.setAttachVOList(attachVOList);
        }

        boardService.modify(boardVO, anos);

        upDownUtil.deleteFiles(fullNames);

        return "redirect:/board/read/" + bno;
    }

    @PostMapping("/remove/{bno}")
    public String remove(
            @PathVariable("bno") Long bno,
            @RequestParam(value="anos", required = false) Long[] anos,
            @RequestParam(value="fullNames", required = false) String[] fullNames,
            @AuthenticationPrincipal MemberVO memberVO,
            RedirectAttributes rttr){

        BoardVO boardVO = boardService.get(bno);

        if(boardVO == null){
            return "redirect:/board/list";
        }

        if(!boardVO.getWriter().equals(memberVO.getUid())){
            throw new AccessDeniedException("NOT_OWNER");
        }

        //BoardVO boardVO = new BoardVO();
        boardVO.setBno(bno);
        boardVO.setTitle("해당 글은 삭제 되었습니다.");
        boardVO.setContent("해당 글은 삭제 되었습니다.");

        log.info("boardVO: " + boardVO);

        boardService.modify(boardVO, anos);

        upDownUtil.deleteFiles(fullNames);

        rttr.addFlashAttribute("result", boardVO.getBno());

        return "redirect:/board/list";
    }

    @GetMapping("/get")
    public void get(){

    }

}
