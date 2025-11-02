package com.bcpraha.prj.sdsc.bl.facade.to.community.activity;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleInfoOTO;

/**
 * <p>
 * Title: {@link BCiArticleActivityItemOTO}
 * </p>
 * <p>
 * Description: Article activity item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.04.2019 14:14
 */
public interface BCiArticleActivityItemOTO<T extends BCiArticleInfoOTO> extends BCiCommunityActivityItemOTO {

	/**
	 * @return article info
	 */
	@Valid
	@NotNull
	T getArticleInfo();

	/**
	 * @return article abstract
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_ABSTRACT_NULLABLE)
	String getArticleAbstract();

	/**
	 * @return the number of "likes"
	 */
	@NotNull
	Integer getLikeCount();

	/* Activity permissions */

	/**
	 * Indicates whether a new "article" can be created or not
	 *
	 * @return permission level for the "article" creation (reply)
	 */
	BCnPermissionLevel getArticleCreationPermissionLevel();

	/**
	 * Indicates whether a new "article" can be marked as "like" or not
	 *
	 * @return permission level for the "article liking"
	 */
	BCnPermissionLevel getArticleLikingPermissionLevel();

}
