package org.zerock.sd_lms.mappers;

import org.apache.ibatis.annotations.Mapper;
import org.zerock.sd_lms.domain.MemberAuthVO;
import org.zerock.sd_lms.domain.MemberVO;

@Mapper
public interface MemberMapper {

    public void insert(MemberVO memberVO);

    public void insertAuth(MemberAuthVO memberAuthVO);

    MemberVO select(String uid);

}
