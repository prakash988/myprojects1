package com.bcpraha.prj.hdsm.common.to.system;

import com.bcpraha.common.common.datamng.BCiDataObject;

/**
 * <p>
 * Title: {@link BCiNachrichtTO}
 * </p>
 * <p>
 * Description: BCiNachrichtTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 8:29 AM
 */
public interface BCiNachrichtTO extends BCiDataObject {
	/**
	 * @return the idNachricht
	 */
	Long getIdNachricht();

	/**
	 * @return the nachrichtText
	 */
	String getNachrichtText();

	/**
	 * @return the istHomeNachricht
	 */
	Boolean getIstHomeNachricht();
}
