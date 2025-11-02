package com.bcpraha.prj.hdsm.common.to.common;

/**
 * <p>
 * Title: {@link BCiCommonLongAndStringTO}
 * </p>
 * <p>
 * Description: Transfer object is used for transfer of basic Long number and string to combobox.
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
public interface BCiCommonLongAndStringTO {
	/**
	 * @return Long number that will be sent back from PL to BL to be processed
	 */
	Long getId();

	/**
	 * @return text that should be sent to PL to be used in combobox
	 */
	String getText();
}