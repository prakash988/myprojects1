package com.bcpraha.prj.psafs.bl.facade.to.news;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedNewsITO}
 * </p>
 * <p>
 * Description: Changed "news" ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 21.3.2013 13:42:23
 * @version $Rev$
 */
@PlTO
public interface BCiChangedNewsITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return identifier of the news
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_NEWS_ENTITY.NEWS_ID_NULLABLE)
	BCcDataId getNewsId();

	/**
	 * @return title of the news
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_NEWS_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_NEWS_ENTITY.TITLE_LENGTH)
	String getTitle();

	/**
	 * @return title of the news
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_NEWS_ENTITY.DESCRIPTION_NULLABLE)
	String getDescription();

	/**
	 * @return activity
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_NEWS_ENTITY.ACTIVE_NULLABLE)
	boolean getIsActive();

	/**
	 * @return validaty - since date
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_NEWS_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return validaty - until date
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_NEWS_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return document identifier
	 */
	@Nullable(value = true)
	BCcDataId getDocumentId();

	/**
	 * Gets list of user roles which are allowed to see the "news". If the list is empty, all user
	 * roles are allowed
	 * 
	 * @return list of user roles
	 */
	@Nullable(value = false)
	@Size(min = 1)
	List<BCnUserRole> getAllowedUserRoleList();

}
