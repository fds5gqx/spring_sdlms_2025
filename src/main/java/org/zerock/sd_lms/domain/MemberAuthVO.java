package org.zerock.sd_lms.domain;

import lombok.Data;
import lombok.NoArgsConstructor;


/*
create table tbl_auth(
    rolename varchar(50) not null,
    uid varchar(50) not null
);
*/
@Data
@NoArgsConstructor
public class MemberAuthVO {

    private String rolename;

    private String uid;

    public MemberAuthVO(String uid, String rolename) {
        this.uid = uid;
        this.rolename = rolename;
    }

}
