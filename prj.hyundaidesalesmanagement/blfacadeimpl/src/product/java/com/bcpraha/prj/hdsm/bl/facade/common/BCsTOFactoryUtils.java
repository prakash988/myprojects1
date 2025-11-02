package com.bcpraha.prj.hdsm.bl.facade.common;

import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCigdCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCigdCommonLongAndStringOTO;

/**
 * <p>
 * Title: {@link BCsTOFactoryUtils}
 * </p>
 * <p>
 * Description: File utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 03-07-2023 12:53
 */
public class BCsTOFactoryUtils {

	public  static BCiCommonLongAndStringOTO createLongAndStringOTO(Long aId,String aText){
		BCigdCommonLongAndStringOTO itemTO = new BCcgdCommonLongAndStringOTO();
		itemTO.setId(aId);
		itemTO.setText(aText);

		return  itemTO;
	}

	public static BCiCommonLongAndStringITO createLongAndStringITO(Long aId, String aText) {
		BCigdCommonLongAndStringITO itemTO = new BCcgdCommonLongAndStringITO();
		itemTO.setId(aId);
		itemTO.setText(aText);
		return itemTO;
	}
}
