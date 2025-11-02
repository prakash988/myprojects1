package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2021;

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
 * Title: {@link BCcSalesCompetitionClub2021EvaluationGroupPrivateProvider}
 * </p>
 * <p>
 * Description: Sales competition "Club 2021" provider for "private" evaluation group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/25/2022 10:18 AM
 */
@Component(BCcSalesCompetitionClub2021EvaluationGroupPrivateProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionClub2021EvaluationGroupPrivateProvider extends
		BCcSalesCompetitionClub2021EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionClub2021EvaluationGroupRetailProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "C2021_R";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = Set.of(
			"PRIVAT",
			"FSPRIVAT",
			"SA8100",
			"SA3000",
			"SA7000",
			"SERVICEP",
			"GKSERVICEP",
			"EKA_PRIVAT",
			"SA1000",
			"EKA_SA8100",
			"EKA_SA3000",
			"EKA_SA7000",
			"EKA_SA1000",
			"GK9000",
			"EKA_GK9000",
			"DEMOCAR",
			"GKSFAKTIO",
			"HDLAKTIO",
			"HDLFLAT",
			"EASYO",
			"EKA_DEMOCAR",
			"GKSFDEMO");

	/**
	 * Constructs {@link BCcSalesCompetitionClub2021EvaluationGroupPrivateProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation
	 */
	public BCcSalesCompetitionClub2021EvaluationGroupPrivateProvider(BCcDataId aSaleEvaluationGroupId) {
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
