package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.cupra;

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
 * Title: {@link BCcSalesCompetitionCupraClub2023EvaluationGroupBusinessProvider}
 * </p>
 * <p>
 * Description: BCcSalesCompetitionCupraClub2023EvaluationGroupBusinessProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 18.01.2023 15:55
 */
@Component(BCcSalesCompetitionCupraClub2023EvaluationGroupBusinessProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupraClub2023EvaluationGroupBusinessProvider extends
		BCcSalesCompetitionCupraClub2023EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionCupraClub2023EvaluationGroupWholesaleProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "CC2023_W";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = Set.of(
			"GKSERVICEP",
			"GK9000",
			"EKA_GK9000",
			"EKA_GKSERVICEP",
			"AGKKONZERN",
			"AGKFAHRSCHULE",
			"AGKTAXI",
			"AGKPFLEGE",
			"AGKBEHOERDE",
			"AGKRETTUNG");

	/**
	 * Constructs {@link BCcSalesCompetitionCupraClub2023EvaluationGroupBusinessProvider}
	 *
	 * @param aSaleEvaluationGroupId Identifier of sale evaluation group
	 */
	public BCcSalesCompetitionCupraClub2023EvaluationGroupBusinessProvider(BCcDataId aSaleEvaluationGroupId) {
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
				getCarBrand(),
				new HashSet<>(VALID_CUSTOMER_CATEGORY_CODE_SET),
				null,
				null,
				null,
				new HashSet<>(getInvalidCustomerSet())));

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
