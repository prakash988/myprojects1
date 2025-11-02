package com.bcpraha.prj.hdsm.bl.core.system;

import java.util.Date;

import com.bcpraha.prj.hdsm.common.to.system.BCiDatenverarbeitungDatenstandOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCigdDatenverarbeitungDatenstandOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCigdSystemMessageOTO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcSystemMessageEO;

/**
 * <p>
 * Title: {@link BCiSystemTOHelper}
 * </p>
 * <p>
 * Description: System TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 16:08:59
 */
public interface BCiSystemTOHelper {
	/**
	 * Fills {@link BCiSystemMessageOTO}
	 *
	 * @param aSystemMessageOTO TO to fill
	 * @param aSystemMessageEO Source data
	 * @return Filled TO
	 */
	BCigdSystemMessageOTO fillSystemMessageOTO(BCigdSystemMessageOTO aSystemMessageOTO, BCcSystemMessageEO aSystemMessageEO);

//	/**
//	 * Fill {@link BCiDatenverarbeitungDatenstandOTO}
//	 * @param aDatenverarbeitungDatenstandOTO OTO to fill
//	 * @param aDateStand Datestand
//	 * @return Filled OTO
//	 */
//	BCiDatenverarbeitungDatenstandOTO fillDatenverarbeitungDatestandOTO(
//			BCigdDatenverarbeitungDatenstandOTO aDatenverarbeitungDatenstandOTO,
//			Date aDateStand);
}
