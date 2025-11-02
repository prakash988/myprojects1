package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcReplicaTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcReplicaTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionReplicaTrophyProvider}
 * </p>
 * <p>
 * Description: Sales competition replica trophy provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2018 9:24
 */
@Component(BCcSalesCompetitionReplicaTrophyProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionReplicaTrophyProvider extends BCcSalesCompetitionTrophyProvider<BCcReplicaTrophyEO> {

	public static final String BEAN_NAME = "salesCompetitionReplicaTrophyProvider";

	private boolean replicatePoints;

	private boolean replicateCoins;

	/**
	 * Constructs {@link BCcSalesCompetitionTrophyProvider}
	 *
	 * @param aTrophySaleEvaluationGroupId Trophy sale evaluation group
	 * @param aConfiguration Trophy sale evaluation configuration
	 */
	public BCcSalesCompetitionReplicaTrophyProvider(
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

		BCiTrophyDAO trophyDAO = getDaoManager().getTrophyDAO();

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		BCcTrophyStepDefinition trophyStepDefinition = trophyStepList.get(0);

		List<BCcReplicaTrophyStepEO> replicaTrophyStepList = trophyDAO.getReplicaTrophyStepList(
				getTrophyId(),
				aCompetitionScope.getSalesmanIdSet());

		if (replicaTrophyStepList.isEmpty()) {
			return Collections.emptyMap();
		}

		Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> trophyEvaluationResultMap = new HashMap<>();

		boolean salesmanTrophyStepAvailable = resolveSalesmanTrophyStepAvailable(trophyStepDefinition, aCompetitionScope, true);
		if (salesmanTrophyStepAvailable) {

			Integer points = 0;
			Integer coins = 0;
			for (BCcReplicaTrophyStepEO replicaTrophyStepEO : replicaTrophyStepList) {
				points = BCsCommonUtils.sumIntegers(points, replicaTrophyStepEO.getPoints());
				coins = BCsCommonUtils.sumIntegers(coins, replicaTrophyStepEO.getCoins());
			}

			BCiSalesCompetitionTrophyEvaluationResult result = new BCcSalesCompetitionTrophyEvaluationResult(
					replicatePoints ? points : null,
					replicateCoins ? coins : null,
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
	protected void updateTrophyAwardType(Set<BCnTrophyAwardType> aTrophyAwardTypeSet, BCcTrophyStepEO aTrophyStepEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		BCcTrophyEO trophyEO = aTrophyStepEO.getTrophy();
		BCcReplicaTrophyEO replicaTrophyEO = trophyDAO.getTrophy(BCcReplicaTrophyEO.class, trophyEO.getTrophyId(), LockMode.NONE);

		if (replicaTrophyEO.isReplicatePoints()) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.POINTS);
		}
		if (replicaTrophyEO.isReplicateCoins()) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.COINS);
		}
	}

	@Override
	protected void initializeProvider(BCcReplicaTrophyEO aTrophyEO) {

		replicatePoints = aTrophyEO.isReplicatePoints();
		replicateCoins = aTrophyEO.isReplicateCoins();

	}

	@Override
	protected Class<BCcReplicaTrophyEO> getTrophyClass() {
		return BCcReplicaTrophyEO.class;
	}

}
