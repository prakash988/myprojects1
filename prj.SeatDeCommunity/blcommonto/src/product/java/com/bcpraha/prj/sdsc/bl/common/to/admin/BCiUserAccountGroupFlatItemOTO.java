package com.bcpraha.prj.sdsc.bl.common.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiUserAccountGroupFlatItemOTO}
 * </p>
 * <p>
 * Description: Account group item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2019 10:29
 */
@BlTO
public interface BCiUserAccountGroupFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return user account group id
	 */
	BCcDataId getUserAccountGroupId();

	/**
	 * @return user account number
	 */
	Integer getUserAccountGroupNumber();

	/**
	 * @return master user name
	 */
	String getMasterUserName();

	/**
	 * @return slave user name
	 */
	String getSlaveUserName();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

}

