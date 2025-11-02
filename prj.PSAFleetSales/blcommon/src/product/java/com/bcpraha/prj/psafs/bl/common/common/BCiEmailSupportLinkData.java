package com.bcpraha.prj.psafs.bl.common.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiEmailSupportLinkData}
 * </p>
 * <p>
 * Description: E-mail support link data container
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 10. 3. 2014 15:35:19
 * @version $Rev$
 */
public interface BCiEmailSupportLinkData {

	/**
	 * @return mandant ID
	 */
	BCnMandant getMandant();

	/**
	 * @return user ID
	 */
	BCcDataId getUserId();

	/**
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * @return type of the link (which entity was the link generated for)
	 */
	BCnEmailSupportLinkDataType getLinkDataType();

	/**
	 * @return ID of the entity which was the link generated for
	 */
	BCcDataId getDataId();

	/**
	 * @return mail
	 */
	String getEmail();

	/**
	 * @return support type
	 */
	BCnEmailSupportType getSupportType();

	/**
	 * @return milliseconds of the time the link was created at
	 */
	Long getCreateTimeMillis();
}
