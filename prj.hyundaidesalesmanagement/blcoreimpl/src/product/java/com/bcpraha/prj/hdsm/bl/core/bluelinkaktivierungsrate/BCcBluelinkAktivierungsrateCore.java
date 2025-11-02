package com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsrateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCigdBluelinkAktivierungsrateBasicInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateDAO;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateCore}
 * </p>
 * <p>
 * Description: BCcBluelinkAktivierungsrateCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 23.06.2023
 */
@Service
public class BCcBluelinkAktivierungsrateCore implements BCiBluelinkAktivierungsrateCore {
	@Autowired
	private BCiBluelinkAktivierungsrateDAO bluelinkAktivierungsrateDAO;

	@Override
	public BCiBluelinkAktivierungsrateBasicInfoOTO getBasicInfo() {

		BCigdBluelinkAktivierungsrateBasicInfoOTO oto = new BCcgdBluelinkAktivierungsrateBasicInfoOTO();

		var statusDatumValues = bluelinkAktivierungsrateDAO.getPossibleValuesForStatusDatum();
		if (CollectionUtils.isEmpty(statusDatumValues)) {
			statusDatumValues = List.of(new Date());
		}

		oto.setPossibleValues(statusDatumValues);
		oto.setDefaultDate(statusDatumValues.get(0));
		oto.setShowDeliveredDefault(BCnShowDelivered.SHOW_ONLY_DELIVERED);
		return oto;
	}

	@Override
	public List<BCiBluelinkAktivierungsrateItemOTO> getData(
			Date aDate,
			BCnShowDelivered aShowDelivered,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt,
			boolean aIsExport) {
		return bluelinkAktivierungsrateDAO.getData(aDate, aShowDelivered, aIdHaendler, aIdRegion, aIdDistrikt, aIsExport);
	}

	@Override
	public BCiBluelinkAktivierungsrateItemOTO getPortletData(
			Date aStatusDatum,
			BCnShowDelivered aShowDelivered,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt) {
		return bluelinkAktivierungsrateDAO.getPortletData(aStatusDatum, aShowDelivered, aIdHaendler, aIdRegion, aIdDistrikt);

	}

	@Override
	public List<BCiBluelinkAktivierungsrateItemOTO> getDataForExport(
			Date aDate,
			BCiSessionBenutzer aSessionBenutzer,
			BCnShowDelivered aShowDelivered) {
		return getData(aDate, aShowDelivered, aSessionBenutzer.getCurrentIdHaendler(), null, null, true);
	}

}
