package com.bcpraha.prj.hdsm.bl.core.penetrationsRate;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCigdPenetrationsRateBasicInfoOTO;
import com.bcpraha.prj.hdsm.dal.penetrationsRate.BCiPenetrationsRateDAO;

/**
 * <p>
 * Title: {@link BCcPenetrationsRateCore}
 * </p>
 * <p>
 * Description: BCcPenetrationsRateCore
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
public class BCcPenetrationsRateCore implements BCiPenetrationsRateCore {
	@Autowired
	private BCiPenetrationsRateDAO penetrationsRateDAO;

	@Override
	public BCiPenetrationsRateBasicInfoOTO getBasicInfo() {

		BCigdPenetrationsRateBasicInfoOTO oto = new BCcgdPenetrationsRateBasicInfoOTO();

		var statusDatumValues = penetrationsRateDAO.getPossibleValuesForStatusDatum();
		if (CollectionUtils.isEmpty(statusDatumValues)) {
			statusDatumValues = List.of(new Date());
		}

		oto.setPossibleValues(statusDatumValues);
		oto.setDefaultDate(statusDatumValues.get(0));
		return oto;
	}

	@Override
	public List<BCiPenetrationsRateItemOTO> getData(
			Date aDate,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt,
			boolean aIsExport) {
		return penetrationsRateDAO.getData(aDate, aIdHaendler, aIdRegion, aIdDistrikt, aIsExport);
	}

	@Override
	public BCiPenetrationsRateItemOTO getPortletData(
			Date aStatusDatum,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt) {
		return penetrationsRateDAO.getPortletData(aStatusDatum, aIdHaendler, aIdRegion, aIdDistrikt);

	}

	@Override
	public List<BCiPenetrationsRateItemOTO> getDataForExport(
			Date aDate,
			BCiSessionBenutzer aSessionBenutzer) {
		return getData(aDate, aSessionBenutzer.getCurrentIdHaendler(), null, null, true);
	}

}
