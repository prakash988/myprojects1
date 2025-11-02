package com.bcpraha.prj.sdsc.bl.facade.to.community.article;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.community.BCnArticleContext;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;

/**
 * <p>
 * Title: {@link BCiArticleBaseInfoOTO}
 * </p>
 * <p>
 * Description: The article base info OTO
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
public interface BCiArticleBaseInfoOTO<Member extends BCiMemberInfoOTO> extends BCiOutputDataObject {

	/**
	 * @return the identifier of the article
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_ID_NULLABLE)
	BCcDataId getArticleId();

	/**
	 * @return the article context
	 */
	@NotNull
	BCnArticleContext getContext();

	/**
	 * @return the article title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TITLE_LENGTH)
	String getTitle();

	/**
	 * @return the author of the article / associated member
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.MEMBER_ID_NULLABLE)
	Member getAuthor();

	/**
	 * @return the date of the article's creation
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the date of the article's last modification
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

}
