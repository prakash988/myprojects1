package com.bcpraha.prj.sdsc.bl.core.competition.provider.summit2022;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCcgdSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupraSummit2022EvaluationGroupPrivateProvider}
 * </p>
 * <p>
 * Description: sales competition snow experience 2022 evaluation group private provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/5/2022 1:42 PM
 */
@Component(BCcSalesCompetitionCupraSummit2022EvaluationGroupPrivateProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupraSummit2022EvaluationGroupPrivateProvider
		extends BCcSalesCompetitionCupraSummit2022EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionCupraSummit2022EvaluationGroupPrivateProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SCS2022_R";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"PRIVAT",
			"EKA_PRIVAT",
			"GK9000",
			"EKA_GK9000",
			"SA3000",
			"SA7000",
			"SA8100",
			"SA1000",
			"EKA_SA3000",
			"EKA_SA7000",
			"EKA_SA8100",
			"EKA_SA1000"));

	/**
	 * Creates competition evaluation group provider
	 *
	 * @param aSaleEvaluationGroupId the sale evaluation group identifier
	 */
	public BCcSalesCompetitionCupraSummit2022EvaluationGroupPrivateProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	public Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet() {
		Set<BCiSaleRegistrationValidityRestrictionOTO> restrictionSet = new HashSet<>();

		/* Common restrictions */
		Set<String> commonCustomerCategoryCodeSet = new HashSet<>(VALID_CUSTOMER_CATEGORY_CODE_SET);

		restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
				new BCcgdSaleRegistrationValidityRestrictionOTO(),
				getGlobalSellingStartDate(),
				getGlobalSellingEndDate(),
				null,
				commonCustomerCategoryCodeSet,
				VALID_CAR_MODEL_CODE_SET,
				null,
				null,
				null));

		return restrictionSet;
	}

	@Override
	protected boolean resolveIsCustomerCategoryValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {
		String customerCategoryCode = aSaleRegistrationEO.getCustomerCategoryCode();
		if (customerCategoryCode == null) {
			appendInvalidCustomerCategoryReason(aInvalidSaleRegistrationReasonList, null);
			return false;
		}
		customerCategoryCode = customerCategoryCode.toUpperCase();

		if (VALID_CUSTOMER_CATEGORY_CODE_SET.contains(customerCategoryCode)) {
			return true;
		}

		appendInvalidCustomerCategoryReason(aInvalidSaleRegistrationReasonList, customerCategoryCode);
		return false;
	}

	@Override
	protected void initializeProvider() {
		super.initializeProvider();
	}
}
