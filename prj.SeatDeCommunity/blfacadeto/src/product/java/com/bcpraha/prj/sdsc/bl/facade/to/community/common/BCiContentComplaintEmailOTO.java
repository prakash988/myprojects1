package com.bcpraha.prj.sdsc.bl.facade.to.community.common;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiContentComplaintEmailOTO}
 * </p>
 * <p>
 * Description: Content complaint email OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.04.2019 9:01
 */
@PlTO
public interface BCiContentComplaintEmailOTO extends BCiOutputDataObject {

	/**
	 * @return the email address
	 */
	@NotNull
	String getTo();

	/**
	 * @return the email subject
	 */
	@NotNull
	String getSubject();

	/**
	 * @return the email body
	 */
	@NotNull
	String getBody();

}
