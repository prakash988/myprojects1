package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import org.apache.commons.lang3.tuple.Pair;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationStrategy}
 * </p>
 * <p>
 * Description: Protocol solicitation strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.09.2023 16:20
 */
public interface BCiProtocolSolicitationStrategy {

	/**
	 * @return is protocol type selection supported
	 */
	boolean isProtocolTypeSelectionSupported();

	/**
	 * @return is scoring group selection supported
	 */
	boolean isScoringGroupSelectionSupported();

	boolean isMultiMandantProtocolCreationSupported(BCcProtocolSolicitationEO aProtocolSolicitationEO);

	/**
	 * @param aCustomerEO customer EO
	 * @param aMarketMandantEO dealer EO
	 * @return default base data
	 */
	BCiProtocolSolicitationBaseData resolveDefaultProtocolSolicitationBaseData(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO);

	/**
	 * @param aProtocolEO protocol EO
	 * @param aReferenceDate reference date
	 * @return base data
	 */
	BCiProtocolSolicitationBaseData resolveProtocolSolicitationBaseData(BCcProtocolEO aProtocolEO, Date aReferenceDate);

	/**
	 * @param aProtocolSolicitationEO protocol
	 * @return base data
	 */
	BCiProtocolSolicitationBaseData resolveProtocolSolicitationBaseDataForMultiMandantProtocol(
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolSolicitationEO aProtocolSolicitationEO);

	/**
	 * @param aProtocolSolicitationTransactionEO protocol solicitation transaction EO
	 * @param aProtocolTypeId protocol type id
	 * @param aScoringGroupId scoring group id
	 * @param aPromoCodeId promo code id
	 * @return reference date
	 */
	BCiProtocolSolicitationBaseData resolveProtocolSolicitationBaseData(
			BCcProtocolSolicitationTransactionEO aProtocolSolicitationTransactionEO,
			BCcDataId aProtocolTypeId,
			BCcDataId aScoringGroupId,
			BCcDataId aPromoCodeId);

	/**
	 * @param aMarketMandantId market mandant id
	 * @return available car pool type list
	 */
	List<BCnProtocolSolicitationCarPoolType> resolveAvailableCarPoolTypeList(BCcDataId aMarketMandantId);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aCarPoolType car pool type
	 * @return comparison car pool type
	 */
	BCnProtocolSolicitationCarPoolType resolveComparisonCarPoolType(
			BCcDataId aMarketMandantId,
			BCnProtocolSolicitationCarPoolType aCarPoolType);

	/**
	 * Resolves car pool data
	 *
	 * @param aProtocolSolicitationEO protocol solicitation EO
	 * @param aCarPoolType car pool type
	 * @return car pool data
	 */
	BCiProtocolSolicitationCarPoolData resolveCarPoolData(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCnProtocolSolicitationCarPoolType aCarPoolType);

	/**
	 * @return car pool confirmation needed
	 */
	boolean isCarPoolConfirmationNeeded();

	/**
	 * @param aProtocolSolicitationEO protocol solicitation
	 * @param aConfirmedMessageList confirmed message list
	 * @return message to confirm CODE-MESSAGE pairs
	 */
	List<Pair<String, String>> resolveCarPoolConfirmationMessageList(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			List<String> aConfirmedMessageList);

	/**
	 * @return is other car models supported
	 */
	boolean isOtherCarModelsSupported();

	/**
	 * @param aProtocolSolicitationEO protocol solicitation EO
	 * @return relevant car models
	 */
	List<Pair<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO>> resolveRelevantCarModelList(BCcProtocolSolicitationEO aProtocolSolicitationEO);

	/**
	 * @param aProtocolSolicitationEO protocol solicitation
	 * @return message
	 */
	String resolveProtocolSolicitationCarModelMessage(BCcProtocolSolicitationEO aProtocolSolicitationEO);

	/**
	 * Preferred protocol valid until
	 *
	 * @param aProtocolSolicitationEO protocol solicitation EO
	 * @return preferred protocol valid until
	 */
	Date resolvePreferredNewProtocolValidUntil(BCcProtocolSolicitationEO aProtocolSolicitationEO);

	/**
	 * @param aProtocolSolicitationEO protocol solicitation EO
	 * @return promo code id list
	 */
	List<BCcDataId> resolveNewProtocolPromoCodeIdList(BCcProtocolSolicitationEO aProtocolSolicitationEO);

	/**
	 * @param aProtocolSolicitationEO protocol solicitation EO
	 * @return validation message
	 */
	String validateDefaultProtocolSolicitationSubmit(BCcProtocolSolicitationEO aProtocolSolicitationEO);

	/**
	 * @param aProtocolSolicitationEO protocol solicitation EO
	 * @return validation message
	 */
	String validateProtocolSolicitationSubmit(BCcProtocolSolicitationEO aProtocolSolicitationEO);

	/**
	 * @param aProtocolSolicitationEO protocol solicitation EO
	 * @return default data updater
	 */
	Consumer<BCcProtocolSolicitationCarModelEO> resolveDefaultCarModelDataUpdater(BCcProtocolSolicitationEO aProtocolSolicitationEO);

	interface BCiProtocolSolicitationBaseData {

		/**
		 * @return market mandant
		 */
		BCcMarketMandantEO getMarketMandant();

		/**
		 * @return protocol solicitation type
		 */
		BCnProtocolSolicitationType getProtocolSolicitationType();

		/**
		 * @return reference date
		 */
		Date getReferenceDate();

		/**
		 * @return protocol type
		 */
		BCcProtocolTypeEO getProtocolType();

		/**
		 * @return scoring group
		 */
		BCcScoringGroupEO getScoringGroup();

		/**
		 * @return protocol
		 */
		BCcProtocolEO getProtocol();

		/**
		 * @return protocol base condition
		 */
		BCcProtocolBaseConditionEO getProtocolBaseCondition();

		/**
		 * @return promo code
		 */
		BCcPromoCodeEO getPromoCode();

		/**
		 * @return the default value for the "forced manual solicitation" flag
		 */
		boolean isForcedManualSolicitation();

		/**
		 * @return is car model data commit required
		 */
		boolean isCarModelDataCommitRequired();

	}

	interface BCiProtocolSolicitationCarPoolData {

		/**
		 * @return car brand list
		 */
		Set<BCcCarBrandKey> getCarBrandSet();

		/**
		 * @return car segment list
		 */
		Set<BCcCarSegmentEO> getCarSegmentSet();

		/**
		 * @return total car count
		 */
		Integer getTotalCarCount();

		/**
		 * @return car count map
		 */
		Map<Pair<BCcCarBrandKey, BCcCarSegmentEO>, Integer> getCarCountMap();
	}

}
