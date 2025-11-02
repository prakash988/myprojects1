package com.bcpraha.prj.sdbp.bl.core.car;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;

/**
 * <p>
 * Title: {@link BCcCarModelSetResolver}
 * </p>
 * <p>
 * Description: Car model set resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2019 13:52
 */
@Component
@Scope(value = "prototype")
public class BCcCarModelSetResolver implements BCiCarModelSetResolver {

	@Autowired
	private BCiDaoManager daoManager;

	private BCiCarModelSetCache cache = null;

	/**
	 * Constructs {@link BCcCarModelSetResolver}
	 */
	public BCcCarModelSetResolver() {
	}

	@Override
	public BCcDataId resolveCarModelSetId(
			Integer aYear,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			BCnDataSourceType aDataSourceType) {

		if (cache == null) {
			initCache();
		}
		BCcDataId carModelSetId = cache.getCarModelSetId(aYear, aPlanningInstrumentType, aDataSourceType);

		if (carModelSetId == null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
					"$$carmodel.core.msg.nocarmodelsetfound|||There is no active car model set for %s##"), aYear), null);

		}

		return carModelSetId;
	}

	private void initCache() {
		BCiCarDAO carDAO = daoManager.getCarDAO();

		cache = new BCcCarModelSetCache(
				aKey -> carDAO.findCarModelSet(aKey.getYear(), aKey.getPlanningInstrumentType(), aKey.getDataSourceType()),
				aKey -> carDAO.findCarModelSet(aKey.getYear(), aKey.getPlanningInstrumentType(), null),
				aKey -> carDAO.findCarModelSet(aKey.getYear(), null, null));
	}
}
