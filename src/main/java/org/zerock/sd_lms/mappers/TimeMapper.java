package org.zerock.sd_lms.mappers;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TimeMapper {

    String getTime();

}
