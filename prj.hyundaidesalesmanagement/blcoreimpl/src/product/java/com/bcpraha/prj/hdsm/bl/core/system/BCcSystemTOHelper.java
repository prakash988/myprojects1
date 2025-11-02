package com.bcpraha.prj.hdsm.bl.core.system;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.system.BCiDatenverarbeitungDatenstandOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCigdDatenverarbeitungDatenstandOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCigdSystemMessageOTO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcSystemMessageEO;

/**
 * <p>
 * Title: {@link BCcSystemTOHelper}
 * </p>
 * <p>
 * Description: System TO helper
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
public class BCcSystemTOHelper extends BCcCommonTOHelper implements BCiSystemTOHelper {

	@Override
	public BCigdSystemMessageOTO fillSystemMessageOTO(BCigdSystemMessageOTO aSystemMessageOTO, BCcSystemMessageEO aSystemMessageEO) {

		aSystemMessageOTO.setSystemMessageId(aSystemMessageEO.getSystemMessageId());
		aSystemMessageOTO.setSystemMessageCode(aSystemMessageEO.getSystemMessageCode());
		aSystemMessageOTO.setSystemMessageType(aSystemMessageEO.getSystemMessageType());

		return aSystemMessageOTO;
	}

//	@Override
//	public BCiDatenverarbeitungDatenstandOTO fillDatenverarbeitungDatestandOTO(
//			BCigdDatenverarbeitungDatenstandOTO aDatenverarbeitungDatenstandOTO,
//			Date aDateStand){
//		aDatenverarbeitungDatenstandOTO.setDatenstand(aDateStand);
//		return aDatenverarbeitungDatenstandOTO;
//	}

}
