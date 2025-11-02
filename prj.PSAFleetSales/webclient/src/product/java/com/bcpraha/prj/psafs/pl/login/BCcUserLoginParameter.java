package com.bcpraha.prj.psafs.pl.login;

import java.io.Serializable;

/**
 * <p>
 * Title: {@link BCcUserLoginParameter}
 * </p>
 * <p>
 * Description: Last URL parameters sent by user.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 1.11.2012 15:28:41
 * @version $Rev: 467 $
 */
public class BCcUserLoginParameter implements Serializable {

	private static final long serialVersionUID = 5801806339677750701L;

	private Boolean isReloginRequired;

	/**
	 * @return whether re-login is required
	 */
	public Boolean isReloginRequired() {
		return isReloginRequired;
	}

	/**
	 * @param aIsReloginRequired indicates re-login
	 */
	public void setReloginRequired(Boolean aIsReloginRequired) {
		isReloginRequired = aIsReloginRequired;
	}

}
