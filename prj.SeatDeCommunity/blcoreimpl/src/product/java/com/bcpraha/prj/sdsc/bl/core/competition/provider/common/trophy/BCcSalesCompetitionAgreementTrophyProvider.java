package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcAgreementTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionAgreementTrophyProvider}
 * </p>
 * <p>
 * Description: Sales competition agreement trophy provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2930 $
 * @date 4.1.2018 23:38:33
 */

@Component(BCcSalesCompetitionAgreementTrophyProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionAgreementTrophyProvider extends BCcSalesCompetitionTrophyProvider<BCcAgreementTrophyEO> {

	public static final String BEAN_NAME = "salesCompetitionAgreementTrophyProvider";

	private BCcDataId agreementId;
	private Date agreementDate;

	/**
	 * Constructs {@link BCcSalesCompetitionAgreementTrophyProvider}
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy evaluation group
	 * @param aConfiguration Trophy sale evaluation configuration
	 */
	public BCcSalesCompetitionAgreementTrophyProvider(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCiSalesCompetitionTrophySaleEvaluationConfiguration aConfiguration) {
		super(aTrophySaleEvaluationGroupId, aConfiguration);
	}

	@Override
	public String resolveNextSalesmanTrophyCondition(BCiCompetitionScope aCompetitionScope) {
		return null;
	}

	@Override
	protected boolean evaluateTrophyValidity(BCcSaleRegistrationEO aSaleRegistrationEO) {
		return false;
	}

	@Override
	protected void appendSalesmanTrophyStatusCustomFields(
			BCiCompetitionScope aCompetitionScope,
			List<BCiTrophyFieldItemOTO> aCustomFieldList) {

		BCiTrophyFieldItemOTO coinsField = resolveSalesmanTrophyCoinsField(aCompetitionScope);
		if (coinsField != null) {
			aCustomFieldList.add(coinsField);
		}
	}

	@Override
	protected BCiTrophyFieldItemOTO resolveTrophyAwardField(
			BCiCompetitionScope aCompetitionScope,
			Boolean aFirstField,
			BCcTrophyStepDefinition aTrophyStepDefinition,
			BCnTrophyAwardType aTrophyAwardType) {
		return null;
	}

	@Override
	protected Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> evaluateSalesmanTrophy(BCiCompetitionScope aCompetitionScope) {

		BCiParticipationDAO participationDAO = getDaoManager().getParticipationDAO();

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		BCcTrophyStepDefinition trophyStepDefinition = trophyStepList.get(0);

		Long userAgreementCount = participationDAO.getUserAgreementCount(
				agreementId,
				aCompetitionScope.getSalesmanIdSet(),
				null,
				agreementDate);
		if (userAgreementCount == null || userAgreementCount < 1) {
			return Collections.emptyMap();
		}

		Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> trophyEvaluationResultMap = new HashMap<>();

		boolean salesmanTrophyStepAvailable = resolveSalesmanTrophyStepAvailable(trophyStepDefinition, aCompetitionScope, true);
		if (salesmanTrophyStepAvailable) {

			BCiSalesCompetitionTrophyEvaluationResult result = new BCcSalesCompetitionTrophyEvaluationResult(
					trophyStepDefinition.getPoints(),
					trophyStepDefinition.getCoins(),
					null,
					null,
					null);

			trophyEvaluationResultMap.put(trophyStepDefinition.getTrophyStepId(), result);
		}

		return trophyEvaluationResultMap;
	}

	@Override
	protected Integer resolveRemainingSaleCountForNextSalesmanTrophy(BCiCompetitionScope aCompetitionScope) {
		return null;
	}

	@Override
	protected Integer resolveSalesmanTrophySaleEvaluationCount(BCiCompetitionScope aCompetitionScope) {
		return null;
	}

	@Override
	protected void initializeProvider(BCcAgreementTrophyEO aTrophyEO) {
		agreementId = aTrophyEO.getAgreement().getAgreementId();
		agreementDate = aTrophyEO.getAgreementDate();

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		if (trophyStepList.size() > 1) {
			throw new BCxFatalException("There are more then one steps for the agreement trophy!");
		}
	}

	@Override
	protected Class<BCcAgreementTrophyEO> getTrophyClass() {
		return BCcAgreementTrophyEO.class;
	}

}
