package com.bcpraha.prj.sdsc.bl.core.competition.provider.arona2017;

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
 * Title: {@link BCcSalesCompetitionIbizaAndArona2017EvaluationGroupPrivateProvider}
 * </p>
 * <p>
 * Description: Sales competition "New Ibiza 2017" evaluation group private provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 13. 4. 2017 16:47:53
 */
@Component(BCcSalesCompetitionIbizaAndArona2017EvaluationGroupPrivateProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionIbizaAndArona2017EvaluationGroupPrivateProvider
		extends BCcSalesCompetitionIbizaAndArona2017EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionIbizaAndArona2017EvaluationGroupPrivateProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SIA2017_R";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"PRIVAT",
			"SERVICEP",
			"DEMOCAR",
			"DEMOCAR+",
			"EASYO",
			"HDLAKTIO",
			"HDL TW",
			"SA3000",
			"SA7000",
			"SA8100",
			"GK9000",
			"FSPRIVAT"));

	/**
	 * Constructs {@link BCcSalesCompetitionIbizaAndArona2017EvaluationGroupPrivateProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionIbizaAndArona2017EvaluationGroupPrivateProvider(BCcDataId aSaleEvaluationGroupId) {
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
				new HashSet<>(VALID_CAR_LINE_CODES_SET),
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
