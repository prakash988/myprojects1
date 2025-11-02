package com.bcpraha.prj.psafs.bl.core.bonus.sales;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarUtilizationExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcCarUtilizationBonusExclusionCondition}
 * </p>
 * <p>
 * Description: Car utilization bonus exclusion condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.04.2022 18:45
 */
public class BCcCarUtilizationBonusExclusionCondition extends BCcCommonBonusExclusion {

	private final BCnCarUtilizationType excludedCarUtilizationType;
	private final BCiDaoManager daoManager;

	/**
	 * @param aDaoManager dao manager
	 * @param aBonusCarUtilizationExclusionEO bonus car utilization exclusion EO
	 */
	public BCcCarUtilizationBonusExclusionCondition(
			BCiDaoManager aDaoManager,
			BCcBonusCarUtilizationExclusionEO aBonusCarUtilizationExclusionEO) {
		super(aBonusCarUtilizationExclusionEO);
		daoManager = aDaoManager;
		excludedCarUtilizationType = aBonusCarUtilizationExclusionEO.getCarUtilizationType();
	}

	@Override
	protected boolean validateExclusion(BCcSaleEO aSaleEO) {
		String carModelVersionCode = aSaleEO.getCarModelVersionCode();
		if (StringUtils.isEmpty(carModelVersionCode)) {
			return true;
		}

		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.findExternalCarModelVersion(
				aSaleEO.getMarketMandantId(),
				carModelVersionCode);

		String carUtilizationCode = externalCarModelVersionEO.getCarUtilizationCode();
		BCnCarModelDefinitionType carModelDefinitionType = externalCarModelVersionEO.getCarModelDefinitionType();
		BCnCarUtilizationType carUtilizationType = BCsCommonDaoUtils.resolveCarUtilizationType(carUtilizationCode, carModelDefinitionType);

		return !BCsObjectUtils.objectsEqual(carUtilizationType, this.excludedCarUtilizationType);
	}
}
