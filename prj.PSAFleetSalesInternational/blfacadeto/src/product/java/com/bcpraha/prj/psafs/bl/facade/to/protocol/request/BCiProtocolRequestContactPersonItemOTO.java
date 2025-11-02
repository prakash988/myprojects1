package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestContactPersonItemOTO}
 * </p>
 * <p>
 * Description: The protocol request contact item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.12.2020 15:29
 */
@PlTO
public interface BCiProtocolRequestContactPersonItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the contact person
	 */
	BCcDataId getContactPersonId();

	/**
	 * @return the salutation
	 */
	String getSalutation();

	/**
	 * @return the name (first name + last name)
	 */
	String getName();

	/**
	 * @return the name of the job
	 */
	String getJobName();

	/**
	 * @return the phone number
	 */
	String getPhone();

	/**
	 * @return the mobile
	 */
	String getMobile();

	/**
	 * @return the email
	 */
	String getEmail();
}
