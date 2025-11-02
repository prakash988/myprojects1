package com.bcpraha.prj.psafs.bl.common.to.admin.email;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;

/**
 * <p>
 * Title: {@link BCiEmailTemplateConfigurationItemOTO}
 * </p>
 * <p>
 * Description: Email Template Configuration Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 8:54
 */
@PlTO(idProperty = "emailTemplateConfigurationId")
@BlTO
public interface BCiEmailTemplateConfigurationItemOTO extends BCiOutputDataObject {

	/**
	 * Gets email template configuration id
	 *
	 * @return email template configuration id
	 */
	BCcDataId getEmailTemplateConfigurationId();

	/**
	 * Gets financial approval email type
	 *
	 * @return financial approval email type
	 */
	BCnEmailTemplateType getEmailTemplateType();

	/**
	 * Gets market name
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets language name
	 *
	 * @return language name
	 */
	String getLanguageName();

	/**
	 * Gets subject
	 *
	 * @return subject
	 */
	String getSubject();

	/**
	 * Gets body
	 *
	 * @return body
	 */
	String getBody();

	/**
	 * Gets created by user name
	 *
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * Gets created at
	 *
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * Gets changed by user name
	 *
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * Gets changed at
	 *
	 * @return changed at
	 */
	Date getChangedAt();
}
