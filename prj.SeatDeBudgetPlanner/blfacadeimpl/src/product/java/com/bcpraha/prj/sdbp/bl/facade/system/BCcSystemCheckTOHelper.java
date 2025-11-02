package com.bcpraha.prj.sdbp.bl.facade.system;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCiSystemCheckItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCigdSystemCheckItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCnSystemCheckState;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCnSystemCheckType;

/**
 * <p>
 * Title: {@link BCcSystemCheckTOHelper}
 * </p>
 * <p>
 * Description: System check TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 78 $
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcSystemCheckTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSystemCheckItemOTO}
	 *
	 * @param aSystemCheckItemOTO TO to fill
	 * @param aSystemCheckType the type of the system "check"
	 * @param aState the state
	 * @param aValue the value
	 * @param aComment the comment
	 * @return Filled TO
	 */
	public BCigdSystemCheckItemOTO fillSystemCheckItemOTO(
			BCigdSystemCheckItemOTO aSystemCheckItemOTO,
			BCnSystemCheckType aSystemCheckType,
			BCnSystemCheckState aState,
			String aValue,
			String aComment) {

		aSystemCheckItemOTO.setSystemCheckType(aSystemCheckType);
		aSystemCheckItemOTO.setState(aState);
		aSystemCheckItemOTO.setValue(aValue);
		aSystemCheckItemOTO.setComment(aComment);

		return aSystemCheckItemOTO;
	}

}
