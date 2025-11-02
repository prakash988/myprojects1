package com.bcpraha.prj.hdsm.common.to.common;

/**
 * <p>
 * Title: {@link BCiCommonStringAndString4ComboTO}
 * </p>
 * <p>
 * Description: Object for common String&String values for combobox sending.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author ladislav.nagy
 * @date 11. 11. 2014 16:11:57
 * @version $Rev: 5256 $
 */
public interface BCiCommonStringAndString4ComboTO {

	/**
	 * @return identifier of the record in combobox
	 */
	String getId();

	/**
	 * @return text that should be sent to PL to be used in combobox
	 */
	String getText();

}
