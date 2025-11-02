package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.util.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCommonClub2024EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: Common Club 2024 evaluation group provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2023 12:46
 */
public abstract class BCcSalesCompetitionCommonClub2024EvaluationGroupProvider extends BCcSalesCompetitionEvaluationGroupProvider {

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	private static final Set<String> INVALID_CUSTOMER_SET = Stream.of(
					"Rhenus Prinz Verwaltungs GmbH",
					"Erich Epple Verwaltungs GmbH + Co. KG",
					"Ernst Scherer Baustoffe GmbH & Co. KG",
					"PS Auto Leasing GmbH")
			.map(String::toUpperCase)
			.collect(Collectors.toSet());

	/**
	 * Constructs {@link BCcSalesCompetitionEvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId Identifier of sale evaluation group
	 */
	public BCcSalesCompetitionCommonClub2024EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected final BCnUserRole[] getRequiredUserRoles() {
		return REQUIRED_USER_ROLES;
	}

	@Override
	protected boolean isCoinsSupported() {
		return true;
	}

	@Override
	protected boolean isCoinsVisible() {
		return false;
	}

	@Override
	protected boolean isLotterySupported() {
		return true;
	}

	@Override
	protected boolean isLotteryTicketVisible() {
		return false;
	}

	@Override
	protected boolean isEarlierSaleRegistrationValid() {
		return true;
	}

	/* Sale registration */

	@Override
	protected Integer calculateSaleRegistrationPoints(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		return resolveSaleRegistrationPoints(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
	}

	@Override
	protected Integer calculateSaleRegistrationCoins(BCcSaleRegistrationEO aSaleRegistrationEO) {
		if (!isCoinsSupported()) {
			return null;
		}

		return 1;
	}

	@Override
	protected boolean resolveIsCustomerValid(BCcSaleRegistrationEO aSaleRegistrationEO, List<String> aInvalidSaleRegistrationReasonList) {

		String customerName1 = aSaleRegistrationEO.getCustomerName1();
		if (StringUtils.isEmpty(customerName1)) {
			if ("GK9000".equals(aSaleRegistrationEO.getCustomerCategoryCode())) {
				if (aInvalidSaleRegistrationReasonList != null) {
					aInvalidSaleRegistrationReasonList.add("Das Fahrzeug kann aufgrund des fehlenden Kennnamens nicht zugeordnet und nicht gewertet werden.");
				}
				return false;
			}

			return true;
		}

		if (INVALID_CUSTOMER_SET.contains(customerName1.toUpperCase())) {
			appendInvalidCustomerReason(aInvalidSaleRegistrationReasonList, customerName1);
			return false;
		}

		return super.resolveIsCustomerValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
	}

	@Override
	protected boolean resolveIsCarModelValid(BCcSaleRegistrationEO aSaleRegistrationEO, List<String> aInvalidSaleRegistrationReasonList) {

		BCnCarBrand carBrand = aSaleRegistrationEO.getCarBrand();
		BCnCarBrand supportedCarBrand = getCarBrand();
		if (!BCsObjectUtils.objectsEqual(supportedCarBrand, carBrand)) {
			appendInvalidCarModelBrandReason(aInvalidSaleRegistrationReasonList, carBrand);
			return false;
		}

		return true;
	}

	@Override
	protected boolean resolveIsCustomerCategoryCustomerNameCombinationValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		if (!"GK9000".equals(aSaleRegistrationEO.getCustomerCategoryCode())) {
			return true;
		}

		String customerName1 = aSaleRegistrationEO.getCustomerName1();
		if (StringUtils.isEmpty(customerName1)) {
			return true;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		BCcSalesmanEO salesmanEO = aSaleRegistrationEO.getSalesman();

		BCcSaleEvaluationEO saleEvaluationEO = salesCompetitionDAO.findSaleEvaluation(
				aSaleRegistrationEO.getSaleRegistrationId(),
				this.getSaleEvaluationGroupId());

		int saleEvaluationCount = BCsCommonUtils.coalesce(salesCompetitionDAO.getSaleEvaluationCount(
				null,
				this.getSaleEvaluationGroupId(),
				saleEvaluationEO != null ? saleEvaluationEO.getSaleEvaluationId() : null,
				null,
				null,
				null,
				null,
				null,
				salesmanEO.getSalesmanId(),
				null,
				customerName1,
				aSaleRegistrationEO.getCustomerCategoryCode()), 0L).intValue();

		if (saleEvaluationCount > 4) {
			appendInvalidCustomerCategoryCustomerNameCombinationReason(
					aInvalidSaleRegistrationReasonList,
					aSaleRegistrationEO.getCustomerCategoryCode(),
					customerName1,
					5);
			return false;
		}
		return true;
	}

	protected abstract BCnCarBrand getCarBrand();

	/**
	 * Gets INVALID_CUSTOMER_SET
	 *
	 * @return INVALID_CUSTOMER_SET
	 */
	protected Set<String> getInvalidCustomerSet() {
		return INVALID_CUSTOMER_SET;
	}

}
