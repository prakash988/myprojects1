package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2020;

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
 * Title: {@link BCcSalesCompetitionClub2020EvaluationGroupBusinessProvider}
 * </p>
 * <p>
 * Description: Sales competition "Club 2020" provider for "business" evaluation group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 21. 12. 2016 14:10:31
 */
@Component(BCcSalesCompetitionClub2020EvaluationGroupBusinessProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionClub2020EvaluationGroupBusinessProvider extends BCcSalesCompetitionClub2020EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionClub2020EvaluationGroupWholesaleProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "C2020_W";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = Set.of(
			"AGKKONZERN",
			"AGKTEST",
			"AGKFAHRSCHULE",
			"AGKTAXI",
			"AGKPFLEGE",
			"AGKBEHOERDE",
			"AGKDIPLOMAT",
			"AGKRETTUNG",
			"SERVICEP",
			"GK9000");

	/**
	 * Constructs {@link BCcSalesCompetitionClub2020EvaluationGroupBusinessProvider}
	 *
	 * @param aSaleEvaluationGroupId Identifier of sale evaluation group
	 */
	public BCcSalesCompetitionClub2020EvaluationGroupBusinessProvider(BCcDataId aSaleEvaluationGroupId) {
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
