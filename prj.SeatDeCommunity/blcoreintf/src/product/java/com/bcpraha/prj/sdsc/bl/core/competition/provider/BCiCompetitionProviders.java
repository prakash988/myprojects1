package com.bcpraha.prj.sdsc.bl.core.competition.provider;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCompetitionProviders}
 * </p>
 * <p>
 * Description: Competition providers
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2540 $
 * @date 15.1.2011 22:36:48
 */
public interface BCiCompetitionProviders {

	/**
	 * Gets provider for the given competition
	 *
	 * @param <T> Competition provider
	 * @param aCompetitionId Identifier of the competition
	 * @return The competition provider
	 */
	<T extends BCiCompetitionProvider> T getProvider(BCcDataId aCompetitionId);

	/**
	 * Gets provider for the given competition
	 *
	 * @param <T> Competition provider
	 * @param aCompetitionCode Code of the competition
	 * @return The competition provider
	 */
	<T extends BCiCompetitionProvider> T getProvider(String aCompetitionCode);

	/**
	 * Gets the list of competition providers
	 *
	 * @param <T> Competition provider class type
	 * @param aProviderClass the competition provider class
	 * @param aEvaluable the "is evaluable" filter
	 * @param aCompetitionFeatures Array of competition features
	 * @return The competition provider
	 */
	<T extends BCiCompetitionProvider> List<T> getProviderList(
			Class<T> aProviderClass,
			Boolean aEvaluable,
			BCnCompetitionFeature... aCompetitionFeatures);

	/**
	 * Resolves competition group type according to the application module
	 *
	 * @param aSessionUser the session user
	 * @return Supported competition group type
	 */
	BCnCompetitionGroupType resolveSupportedCompetitionGroupType(BCiSessionUser aSessionUser);

	/* Sales competition */

	/**
	 * Evaluates sale registration
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @param aForceUpdateSalesmanTrophies Indicates whether salesman trophies will be updated always
	 * 		or only if necessary
	 * @param aForceUpdateSalesmanLotteries Indicates whether salesman lotteries will be updated
	 * 		always or only if necessary
	 */
	void evaluateSaleRegistration(
			BCcDataId aSaleRegistrationId,
			boolean aForceUpdateSalesmanTrophies,
			boolean aForceUpdateSalesmanLotteries);

	/**
	 * Deletes sale registration
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 */
	void deleteSaleRegistration(BCcDataId aSaleRegistrationId);

	/**
	 * Evaluates salesman trophies
	 *
	 * @param aSalesmanId Identifier of salesman
	 */
	void evaluateSalesmanTrophies(BCcDataId aSalesmanId);

	/**
	 * Evaluates salesman lotteries
	 *
	 * @param aSalesmanId Identifier of salesman
	 */
	void evaluateSalesmanLotteries(BCcDataId aSalesmanId);

	/**
	 * Assign the salesman to all relevant groups
	 *
	 * @param aSalesmanId Identifier of the salesman
	 */
	void assignSalesmanToGroups(BCcDataId aSalesmanId);

	/* Common */

	/**
	 * Invalidates all providers
	 */
	void invalidate();
}
