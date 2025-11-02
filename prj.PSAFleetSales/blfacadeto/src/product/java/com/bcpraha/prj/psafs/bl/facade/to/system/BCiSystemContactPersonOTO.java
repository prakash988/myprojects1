package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiImageOTO;

/**
 * <p>
 * Title: {@link BCiSystemContactPersonOTO}
 * </p>
 * <p>
 * Description: The system contact person OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 2. 12. 2015 11:34:34
 * @version $Rev$
 */
@PlTO
public interface BCiSystemContactPersonOTO extends BCiOutputDataObject {

	/**
	 * @return the first name
	 */
	String getFirstName();

	/**
	 * @return the last name
	 */
	String getLastName();

	/**
	 * @return the first and the last name
	 */
	String getDisplayName();

	/**
	 * @return the name of the job/position
	 */
	String getJobName();

	/**
	 * @return the phone number
	 */
	String getPhone();

	/**
	 * @return the fax number
	 */
	String getFax();

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @return the photo
	 */
	BCiImageOTO getPhoto();
}
