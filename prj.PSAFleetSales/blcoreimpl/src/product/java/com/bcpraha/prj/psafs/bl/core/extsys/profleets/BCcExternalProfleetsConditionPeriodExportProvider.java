package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCcProfleetsConditionsPeriodModelData;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCiProfleetsConditionPeriodModelData;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsConditionPeriodExportProvider}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.05.2018 10:53
 */
@Service
public class BCcExternalProfleetsConditionPeriodExportProvider
		extends BCcExternalProfleetsCommonExportProvider<BCiProfleetsConditionPeriodModelData>
		implements BCiExternalProfleetsConditionPeriodExportProvider {

	@Override
	@Transactional(readOnly = true)
	public void exportData(
			OutputStream aOutputStream,
			Collection<BCcDataId> aDataIdCollection,
			BCiExportContextHolder aExportContextHolder,
			BCcDataId aExternalSystemLogId)
			throws Exception {

		BCiCsvSerializer<BCiProfleetsConditionPeriodModelData> serializer = createCsvSerializer();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusList = customerDAO.getCustomerContractCarModelBonusList(
				aDataIdCollection);

		serializer.serialize(aOutputStream, customerContractCarModelBonusList, this::createContractData);
	}

	private BCiProfleetsConditionPeriodModelData createContractData(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO) {

		BCcCustomerContractPeriodEO customerContractPeriodEO = aCustomerContractCarModelBonusEO.getCustomerContractPeriod();
		BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();
		BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
		BCcDealerEO dealerEO = customerContractEO.getDealer();

		BigDecimal discount = customerContractConditionEO.isDefaultDiscountRecommended()
				? BigDecimal.ZERO
				: aCustomerContractCarModelBonusEO.getDiscount();

		BCcProfleetsConditionsPeriodModelData profleetsConditionsPeriodModelData = new BCcProfleetsConditionsPeriodModelData();
		profleetsConditionsPeriodModelData.setCountryCode(COUNTRY_CODE);
		profleetsConditionsPeriodModelData.setBrandCode(resolveBrandCode(dealerEO));
		profleetsConditionsPeriodModelData.setMovementCode(resolveMovementCode());
		profleetsConditionsPeriodModelData.setDiscountId(aCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusId());
		profleetsConditionsPeriodModelData.setContractId(customerContractEO.getCustomerContractId());
		profleetsConditionsPeriodModelData.setModelSetId(aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel().getCarModelId());
		profleetsConditionsPeriodModelData.setValidStartDate(customerContractPeriodEO.getValidSince());
		profleetsConditionsPeriodModelData.setValidEndDate(customerContractPeriodEO.getValidUntil());
		profleetsConditionsPeriodModelData.setDiscountPercentage(discount);
		profleetsConditionsPeriodModelData.setRestMargin(aCustomerContractCarModelBonusEO.getBonus());
		profleetsConditionsPeriodModelData.setFiller(StringUtils.EMPTY);

		return profleetsConditionsPeriodModelData;
	}

	@Override
	protected Class<BCiProfleetsConditionPeriodModelData> getExportDataClass() {
		return BCiProfleetsConditionPeriodModelData.class;
	}

	@Override
	protected String resolveMovementCode() {
		return "DSCT";
	}
}
