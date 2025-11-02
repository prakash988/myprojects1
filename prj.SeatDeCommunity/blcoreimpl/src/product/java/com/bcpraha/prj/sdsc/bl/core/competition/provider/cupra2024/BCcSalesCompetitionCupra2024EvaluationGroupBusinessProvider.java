package com.bcpraha.prj.sdsc.bl.core.competition.provider.cupra2024;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupra2024EvaluationGroupBusinessProvider}
 * </p>
 * <p>
 * Description: sales competition cupra 2024 evaluation group business provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 12.04.2024 17:12
 */
@Component(BCcSalesCompetitionCupra2024EvaluationGroupBusinessProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupra2024EvaluationGroupBusinessProvider extends
		BCcSalesCompetitionCupra2024EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionCupra2024EvaluationGroupBusinessProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SCA2024_W";

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"AGKKONZERN",
			"AGKFAHRSCHULE",
			"AGKPFLEGE",
			"AGKBEHOERDE",
			"AKGRETTUNG",
			"AGKTAXI"));

	/**
	 * Constructs {@link BCcSalesCompetitionCupra2024EvaluationGroupBusinessProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupra2024EvaluationGroupBusinessProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected Set<String> getValidCustomerCategorySet() {
		return VALID_CUSTOMER_CATEGORY_CODE_SET;
	}

}
