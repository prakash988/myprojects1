package com.bcpraha.prj.psafs.bl.core.car;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCarCoreService}
 * </p>
 * <p>
 * Description: Car core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 24. 3. 2014 11:34:01
 */
public interface BCiCarCoreService {

	/**
	 * Updates imported car model sets
	 *
	 * @param aSessionUser the session user
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aYear year
	 * @return id list of imported car model sets
	 */
	List<BCcDataId> updateImportedCarModelSets(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Integer aYear);

	/**
	 * Validates car model set
	 *
	 * @param aCarModelIdCollection the car model id list
	 * @param aThrowException throw exception if model set is not valid
	 * @return the invalid car model id list
	 */
	List<BCcDataId> validateCarModelSet(Collection<BCcDataId> aCarModelIdCollection, boolean aThrowException);

	/**
	 * Normalizes car model set items sort orders (from 1 to N with no gaps)
	 *
	 * @param aCarModelSetId car model set id
	 */
	void normalizeCarModelsSortOrder(BCcDataId aCarModelSetId);

	/**
	 * Validates car model in context of all his model sets
	 *
	 * @param aCarModelId the car model id
	 */
	void validateCarModel(BCcDataId aCarModelId);

	/**
	 * Resolve car model version id list for given car model
	 *
	 * @param aCarModelId the identifier of the car model
	 * @return car model version id list
	 */
	Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> resolveCarModelAttributeConditionMap(BCcDataId aCarModelId);

	/**
	 * Resolves if lcdv definition is superior to given model (contains at least all lcdv codes of car model)
	 *
	 * @param aCarModelId the identifier of the car model
	 * @param aCarModelAttributeConditionMap tested car model attribute condition map
	 * @return true if definition is superior
	 */
	boolean resolveIsCarModelLcdvDefinitionSuperior(
			BCcDataId aCarModelId,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aCarModelAttributeConditionMap);

	/**
	 * Calculates the car model attribute conditions for fast access in the DB views
	 *
	 * @param aCarModelId car model id
	 */
	void calculateCarModelAttributeConditions(BCcDataId aCarModelId);

	/**
	 * Generates the car model history
	 *
	 * @param aCarModelId the identifier of the car model
	 */
	void generateCarModelHistory(BCcDataId aCarModelId);

	/**
	 * Car model attribute map
	 *
	 * @param aMarketMandantId market mandant identifier
	 * @param aCarModelVersionCode lcdv code
	 * @return car model attribute map
	 */
	Map<BCnCarModelAttributeType, String> resolveCarModelAttributeMap(BCcDataId aMarketMandantId, String aCarModelVersionCode);

	/**
	 * @param aCarModelId car model id
	 * @param aUpdateProtocolBaseCondition if protocol base condition should be updated in the function
	 * @return if car model options were updated
	 */
	boolean updateCarModelVersionsAndOptions(BCcDataId aCarModelId, boolean aUpdateProtocolBaseCondition);

	/**
	 * @param aCarModelTransactionId car model transaction id
	 */
	void updateCarModelTransactionVersionsAndOptions(BCcDataId aCarModelTransactionId);

	/**
	 * Resolves car model option
	 *
	 * @param aCarModelId car model id
	 * @param aCarModelOptionId car model option
	 * @return car model option
	 */
	BCcDataId resolveCarModelOption(BCcDataId aCarModelId, BCcDataId aCarModelOptionId);

	/**
	 * Resolves car model version
	 *
	 * @param aCarModelId car model id
	 * @param aCarModelVersionId car model version
	 * @return car model version
	 */
	BCcDataId resolveCarModelVersion(BCcDataId aCarModelId, BCcDataId aCarModelVersionId);

}
