package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;

/**
 * <p>
 * Title: {@link BCiSalesCompetitionTrophyProvider}
 * </p>
 * <p>
 * Description: Sales competition trophy provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2628 $
 * @date 28.1.2011 19:33:01
 */
public interface BCiSalesCompetitionTrophyProvider {

	/**
	 * Gets identifier of trophy sale evaluation group
	 *
	 * @return identifier of trophy sale evaluation group
	 */
	BCcDataId getTrophySaleEvaluationGroupId();

	/**
	 * Resolves validity state of the sale registration for given trophy
	 *
	 * @param aSaleRegistrationId Identifier of sale registration
	 * @return validity state
	 */
	BCnTrophyValidityState resolveTrophyValidityState(
			BCcDataId aSaleRegistrationId);

	/**
	 * Resolves whatever the sale registration can be deleted
	 *
	 * @param aSaleRegistrationId the sale registration id
	 * @return sale registration deletion possibility
	 */
	boolean resolveIsPossibleToDeleteSaleRegistration(BCcDataId aSaleRegistrationId);

	/**
	 * Updates salesman trophies
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @param aIsSalesmanParticipating Identifier of salesman participation
	 */
	void updateSalesmanTrophies(BCiCompetitionScope aCompetitionScope, boolean aIsSalesmanParticipating);

	/**
	 * Resolves whatever the trophy is accessible
	 *
	 * @param aSalesmanId the identifier of the salesman
	 * @return <code>true</code> if the trophy is accessible
	 */
	boolean resolveIsSalesmanTrophyAccessible(BCcDataId aSalesmanId);

	/**
	 * Resolves the salesman trophy status
	 *
	 * @param aCompetitionScope The competition scope
	 * @param aTrophyStepId Identifier of the trophy step
	 * @return Status of the trophy points in the context of a salesman and sale evaluation group
	 */
	BCiSalesmanTrophyStatus resolveSalesmanTrophyStatus(BCiCompetitionScope aCompetitionScope, BCcDataId aTrophyStepId);

	/**
	 * Resolves the condition how to reach next trophy for the salesman.
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @return the condition how to reach next trophy for the salesman
	 */
	String resolveNextSalesmanTrophyCondition(BCiCompetitionScope aCompetitionScope);

	/**
	 * Generates trophy prizes
	 */
	void generateTrophyPrizes();
}
