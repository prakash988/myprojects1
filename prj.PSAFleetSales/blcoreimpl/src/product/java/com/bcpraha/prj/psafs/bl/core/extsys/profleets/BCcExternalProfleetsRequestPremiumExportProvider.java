package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.io.OutputStream;
import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCcProfleetsRequestPremiumData;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCiProfleetsRequestPremiumData;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsRequestPremiumExportProvider}
 * </p>
 * <p>
 * Description: Request premium export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.05.2018 11:09
 */
@Service
public class BCcExternalProfleetsRequestPremiumExportProvider
		extends BCcExternalProfleetsCommonExportProvider<BCiProfleetsRequestPremiumData>
		implements BCiExternalProfleetsRequestPremiumExportProvider {

	@Autowired
	private BCiCarCoreService carCoreService;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void exportData(
			OutputStream aOutputStream,
			Collection<BCcDataId> aDataIdCollection,
			BCiExportContextHolder aExportContextHolder,
			BCcDataId aExternalSystemLogId) throws Exception {

		BCiCsvSerializer<BCiProfleetsRequestPremiumData> csvSerializer = createCsvSerializer();

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);
		List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(aDataIdCollection);

		csvSerializer.serialize(aOutputStream, carBonusApplicationList, e -> {
			if (!BCnCarBonusApplicationState.PREPARED_FOR_PROFLEETS.equals(e.getCarBonusApplicationState())) {
				return null;
			}

			BCiProfleetsRequestPremiumData requestPremiumData = createRequestPremiumData(e, aExportContextHolder);
			generateLog(e, externalSystemLogEO);

			return requestPremiumData;
		});

	}

	private BCiProfleetsRequestPremiumData createRequestPremiumData(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCiExportContextHolder aExportDataIdHolder) {

		BCcDealerEO dealerEO = aCarBonusApplicationEO.getDealer();
		BCcCustomerEO customerEO = aCarBonusApplicationEO.getCustomer();

		if (customerEO.getMasterCustomer() != null) {
			customerEO = customerEO.getMasterCustomer();
		}

		String dealerNumber = dealerEO.getDealerNumber();
		/* The dealer number has to have at least 6 digits */
		dealerNumber = StringUtils.leftPad(dealerNumber, 6, '0');

		BCcProfleetsRequestPremiumData profleetsRequestPremiumData = new BCcProfleetsRequestPremiumData();

		profleetsRequestPremiumData.setCountryCode(BCcExternalProfleetsCommonExportProvider.COUNTRY_CODE);
		profleetsRequestPremiumData.setBrandCode(resolveBrandCode(aCarBonusApplicationEO));
		profleetsRequestPremiumData.setMovementCode(resolveMovementCode());
		profleetsRequestPremiumData.setCommandNumber(aCarBonusApplicationEO.getExternalCar().getSalesContractNumber());
		profleetsRequestPremiumData.setNationalIdentifier(customerEO.getBusinessCustomerNumber());
		profleetsRequestPremiumData.setCode(dealerNumber);
		profleetsRequestPremiumData.setDeclaredDiscount(aCarBonusApplicationEO.getDiscount());
		profleetsRequestPremiumData.setUserId(resolveUserId(aCarBonusApplicationEO, aExportDataIdHolder.getUserIdSet()));
		profleetsRequestPremiumData.setFiller(StringUtils.EMPTY);

		return profleetsRequestPremiumData;
	}

	private void generateLog(BCcCarBonusApplicationEO aCarBonusApplicationEO, BCcExternalSystemLogEO aExternalSystemLogEO) {
		aCarBonusApplicationEO.setCarBonusApplicationExportLog(aExternalSystemLogEO);

		carCoreService.updateCarBonusApplicationState(aCarBonusApplicationEO.getCarBonusApplicationId());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void performExportRollback(BCcDataId aExternalSystemLogId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aExternalSystemLogId,
				null,
				null,
				null,
				null,
				null,
				null);

		for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {
			carBonusApplicationEO.setCarBonusApplicationExportLog(null);

			carCoreService.updateCarBonusApplicationState(carBonusApplicationEO.getCarBonusApplicationId());
		}

	}

	@Override
	protected Class<BCiProfleetsRequestPremiumData> getExportDataClass() {
		return BCiProfleetsRequestPremiumData.class;
	}

	@Override
	protected String resolveMovementCode() {
		return "RQST";
	}

}
