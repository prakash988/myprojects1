package com.bcpraha.prj.sdsc.bl.facade.to.community.article;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;

/**
 * <p>
 * Title: {@link BCiArticleInfoOTO}
 * </p>
 * <p>
 * Description: The article info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 9. 10. 2016 21:08:46
 * @version $Rev$
 */
@PlTO(idProperty = "articleId")
public interface BCiArticleInfoOTO extends BCiArticleBaseInfoOTO<BCiMemberInfoOTO> {

}
