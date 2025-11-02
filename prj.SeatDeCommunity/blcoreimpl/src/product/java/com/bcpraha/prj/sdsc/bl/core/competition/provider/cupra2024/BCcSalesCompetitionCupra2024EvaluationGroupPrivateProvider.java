package com.bcpraha.prj.sdsc.bl.core.competition.provider.cupra2024;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupra2024EvaluationGroupPrivateProvider}
 * </p>
 * <p>
 * Description: sales competition cupra 2024 evaluation group private provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 12.04.2024 17:13
 */
@Component(BCcSalesCompetitionCupra2024EvaluationGroupPrivateProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupra2024EvaluationGroupPrivateProvider extends
		BCcSalesCompetitionCupra2024EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionCupra2024EvaluationGroupPrivateProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SCA2024_R";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"PRIVAT",
			"EKA_PRIVAT",
			"SA1000",
			"SA3000",
			"SA7000",
			"SA8100",
			"EKA_SA1000",
			"EKA_SA3000",
			"EKA_SA7000",
			"EKA_SA8100",
			"EKA_ON_PRIVAT",
			"EKA_GK9000",
			"GK9000"
	));

	/**
	 * Constructs {@link BCcSalesCompetitionCupra2024EvaluationGroupPrivateProvider}
	 *
	 * @param aSaleEvaluationGroupId the sale evaluation group identifier
	 */
	public BCcSalesCompetitionCupra2024EvaluationGroupPrivateProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}


	@Override
	protected Set<String> getValidCustomerCategorySet() {
		return VALID_CUSTOMER_CATEGORY_CODE_SET;
	}

	@Override
	protected boolean resolveIsCustomerValid(BCcSaleRegistrationEO aSaleRegistrationEO, List<String> aInvalidSaleRegistrationReasonList) {

		String customerName1 = aSaleRegistrationEO.getCustomerName1();
		if (!StringUtils.isEmpty(customerName1) || !"GK9000".equals(aSaleRegistrationEO.getCustomerCategoryCode())) {
			return true;
		}

		if (aInvalidSaleRegistrationReasonList != null) {
			aInvalidSaleRegistrationReasonList.add(
					"Das Fahrzeug kann aufgrund des fehlenden Kennnamens nicht zugeordnet und nicht gewertet werden.");
		}

		return false;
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
				aSaleRegistrationEO.getCustomerCategoryCode()),
				0L)
				.intValue();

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

	@Override
	protected void initializeProvider() {
		super.initializeProvider();
	}
}
