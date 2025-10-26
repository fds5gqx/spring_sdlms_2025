package org.zerock.sd_lms.security;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.zerock.sd_lms.domain.MemberVO;
import org.zerock.sd_lms.mappers.MemberMapper;

@Log4j2
@RequiredArgsConstructor
@Service("myUserDetailService")
public class CustomUserDetailService implements UserDetailsService {

    private final MemberMapper memberMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        MemberVO memberVO = memberMapper.select(username);

        if (memberVO == null) {
            throw new UsernameNotFoundException("user not found");
        }

        return memberVO;
    }
}
