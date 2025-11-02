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
 * Title: {@link BCcSalesCompetitionCupraSummit2022EvaluationGroupBusinessProvider}
 * </p>
 * <p>
 * Description: sales competition snow experience 2022 evaluation group business provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/5/2022 1:06 PM
 */
@Component(BCcSalesCompetitionCupraSummit2022EvaluationGroupBusinessProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupraSummit2022EvaluationGroupBusinessProvider
		extends BCcSalesCompetitionCupraSummit2022EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionCupraSummit2022EvaluationGroupBusinessProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SCS2022_W";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"AGKKONZERN",
			"AGKFAHRSCHULE",
			"AGKPFLEGE",
			"AGKBEHOERDE",
			"AKGRETTUNG",
			"AGKTAXI"));

	/**
	 * Constructs {@link BCcSalesCompetitionCupraSummit2022EvaluationGroupBusinessProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupraSummit2022EvaluationGroupBusinessProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	public Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet() {
		Set<BCiSaleRegistrationValidityRestrictionOTO> restrictionSet = new HashSet<>();

		/* Common restrictions */
		restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
				new BCcgdSaleRegistrationValidityRestrictionOTO(),
				getGlobalSellingStartDate(),
				getGlobalSellingEndDate(),
				null,
				new HashSet<>(VALID_CUSTOMER_CATEGORY_CODE_SET),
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
}
