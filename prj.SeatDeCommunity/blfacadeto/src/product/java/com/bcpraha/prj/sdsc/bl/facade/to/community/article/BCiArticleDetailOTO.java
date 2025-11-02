package com.bcpraha.prj.sdsc.bl.facade.to.community.article;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiArticleDetailOTO}
 * </p>
 * <p>
 * Description: The article detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 9. 10. 2016 21:43:12
 * @version $Rev$
 */
@PlTO
public interface BCiArticleDetailOTO extends BCiArticleInfoOTO {

	/**
	 * @return the text of the article
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_NULLABLE)
	String getText();
	
	/**
	 * @return the number of "likes"
	 */
	@NotNull
	Integer getLikeCount();

}
