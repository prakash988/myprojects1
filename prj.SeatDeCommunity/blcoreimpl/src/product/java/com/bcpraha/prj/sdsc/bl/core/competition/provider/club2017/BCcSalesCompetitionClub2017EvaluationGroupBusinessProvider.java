package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2017;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCcgdSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionClub2017EvaluationGroupBusinessProvider}
 * </p>
 * <p>
 * Description: Sales competition "Club 2017" provider for "business" evaluation group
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
@Component(BCcSalesCompetitionClub2017EvaluationGroupBusinessProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionClub2017EvaluationGroupBusinessProvider extends BCcSalesCompetitionClub2017EvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionClub2017EvaluationGroupWholesaleProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "C2017_W";
	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"GKSEAT",
			"GKKONZ",
			"GK9000",
			"GKPFLEGE",
			"GKFAHRS",
			"GKTAXI",
			"GKBEHOER",
			"GKKIRCHE"));

	private Map<String, Date> doublePointsCarLineCodeMap;

	/**
	 * Constructs {@link BCcSalesCompetitionClub2017EvaluationGroupBusinessProvider}
	 *
	 * @param aSaleEvaluationGroupId Identifier of sale evaluation group
	 */
	public BCcSalesCompetitionClub2017EvaluationGroupBusinessProvider(BCcDataId aSaleEvaluationGroupId) {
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
				null));

		return restrictionSet;
	}

	@Override
	protected Integer calculateSaleRegistrationPoints(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		Integer points = resolveSaleRegistrationPoints(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);

		String carLineCode = aSaleRegistrationEO.getCarLineCode();
		carLineCode = carLineCode == null ? null : carLineCode.toUpperCase();

		if (points != null && doublePointsCarLineCodeMap.containsKey(carLineCode)) {
			Date endDate = doublePointsCarLineCodeMap.get(carLineCode);

			Date registrationDate = aSaleRegistrationEO.getRegistrationDate();
			Date sellingDate = aSaleRegistrationEO.getSellingDate();

			if (endDate == null
					|| (sellingDate != null && !endDate.after(sellingDate) && registrationDate != null && !endDate.after(registrationDate))) {
				points = points * 2;
			}
		}

		return points;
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

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
		calendar.set(2017, Calendar.APRIL, 30);
		BCsDateTimeUtils.resolveEndOfMonth(calendar);

		doublePointsCarLineCodeMap = Map.of("5F1", calendar.getTime());
	}

}
