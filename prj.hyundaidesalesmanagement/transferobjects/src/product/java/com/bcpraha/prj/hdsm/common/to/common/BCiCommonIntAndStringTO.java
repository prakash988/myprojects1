package com.bcpraha.prj.hdsm.common.to.common;

/**
 * <p>
 * Title: {@link BCiCommonIntAndStringTO}
 * </p>
 * <p>
 * Description: Transfer object is used for transfer of basic Integer number and string to combobox.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 13:46
 */
public interface BCiCommonIntAndStringTO {
	/**
	 * @return Integer number that will be sent back from PL to BL to be processed
	 */
	Integer getId();

	/**
	 * @return text that should be sent to PL to be used in combobox
	 */
	String getText();
}