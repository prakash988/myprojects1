package com.bcpraha.prj.sdbp.dal.dao.planning.parameter;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiCorrectionPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiStockPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiTransportPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCustomerCategoryHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterNadinActionHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterPrCodeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterPrCodeHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCustomerCategoryHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterHistoryEO;
import com.mysema.commons.lang.Pair;

/**
 * <p>
 * Title: {@link BCiPlanningParameterDAO}
 * </p>
 * <p>
 * Description: TransportPlanning parameter DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.05.2021 13:12
 */
public interface BCiPlanningParameterDAO extends BCiCommonDAO {


	/* TransportPlanning parameter */

	/**
	 * Gets transport planning parameter
	 *
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @param aLockMode Lock mode
	 * @return the transport planning parameter
	 */
	BCcTransportPlanningParameterEO getTransportPlanningParameter(BCcDataId aTransportPlanningParameterId, LockMode aLockMode);

	/**
	 * Gets transport planning parameter list
	 *
	 * @param aCarModelIdCollection car mode id collection
	 * @param aTransshipPointId transship point
	 * @param aValidSince valid since end date
	 * @param aValidUntil valid until
	 * @param aActive active
	 * @return transport planning parameter list
	 */
	List<BCcTransportPlanningParameterEO> getTransportPlanningParameterListInTimePeriod(
			Collection<BCcDataId> aCarModelIdCollection,
			BCcDataId aTransshipPointId,
			Date aValidSince,
			Date aValidUntil,
			Boolean aActive);

	/**
	 * Gets transport planning parameter list
	 *
	 * @param aActive active
	 * @return transport planning parameter list
	 */
	List<BCcTransportPlanningParameterEO> getTransportPlanningParameterList(Boolean aActive);

	/**
	 * @param aCarModelId car model id
	 * @param aTransshipPointId transship point id
	 * @param aRelevantDate relevant date
	 * @param aActive active
	 * @return transport planning parameter or null
	 */
	BCcTransportPlanningParameterEO findTransportPlanningParameter(
			BCcDataId aCarModelId,
			BCcDataId aTransshipPointId,
			Date aRelevantDate,
			Boolean aActive);

	/**
	 * @return the default transport planning parameter
	 */
	BCcTransportPlanningParameterEO getDefaultTransportPlanningParameter();

	/**
	 * Inserts new transport planning parameter
	 *
	 * @param aTransportPlanningParameterEO New transport planning parameter EO
	 * @return new transport planning parameter
	 */
	BCcTransportPlanningParameterEO insertTransportPlanningParameter(BCcTransportPlanningParameterEO aTransportPlanningParameterEO);

	/**
	 * Deletes the transport planning parameter
	 *
	 * @param aTransportPlanningParameterEO TransportPlanningParameter EO
	 */
	void deleteTransportPlanningParameter(BCcTransportPlanningParameterEO aTransportPlanningParameterEO);

	/**
	 * @return generates code
	 */
	String generateTransportPlanningParameterCode();

	/**
	 * Gets the list of currently filtered transport planning parameters
	 *
	 * @param aDataFilter data filter
	 * @return the transport planning parameter list
	 */
	List<BCiTransportPlanningParameterItemOTO> getTransportPlanningParameterItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the number of the currently filtered transport planning parameters
	 *
	 * @param aDataFilter data filter
	 * @return the number of the currently filtered transport planning parameters
	 */
	Long getTransportPlanningParameterCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts transport planning parameter car model
	 *
	 * @param aTransportPlanningParameterCarModelEO transport planning parameter car model
	 * @return new transport planning parameter car model
	 */
	BCcTransportPlanningParameterCarModelEO insertTransportPlanningParameterCarModel(BCcTransportPlanningParameterCarModelEO aTransportPlanningParameterCarModelEO);

	/**
	 * Deletes the transport planning parameter car model
	 *
	 * @param aTransportPlanningParameterCarModelEO transportPlanningParameter EO
	 */
	void deleteTransportPlanningParameterCarModel(BCcTransportPlanningParameterCarModelEO aTransportPlanningParameterCarModelEO);

	/**
	 * Inserts transport planning parameter history EO
	 *
	 * @param aTransportPlanningParameterHistoryEO EO to insert
	 * @return reloaded EO
	 */
	BCcTransportPlanningParameterHistoryEO insertTransportPlanningParameterHistory(BCcTransportPlanningParameterHistoryEO aTransportPlanningParameterHistoryEO);

	/**
	 * Inserts transport planning parameter car model history
	 *
	 * @param aTransportPlanningParameterCarModelHistoryEO transport planning parameter car model history
	 * @return new transport planning parameter car model history
	 */
	BCcTransportPlanningParameterCarModelHistoryEO insertTransportPlanningParameterCarModelHistory(
			BCcTransportPlanningParameterCarModelHistoryEO aTransportPlanningParameterCarModelHistoryEO);


	/* Stock Planning parameter */

	/**
	 * Gets stock planning parameter
	 *
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @param aLockMode Lock mode
	 * @return the stock planning parameter
	 */
	BCcStockPlanningParameterEO getStockPlanningParameter(BCcDataId aStockPlanningParameterId, LockMode aLockMode);

	/**
	 * @param aCarModelId car model id
	 * @param aCustomerCategoryId customer category id
	 * @param aRelevantDate relevant date
	 * @param aActive active
	 * @return stock planning parameter EO or null
	 */
	BCcStockPlanningParameterEO findStockPlanningParameter(
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId,
			Date aRelevantDate,
			Boolean aActive);

	/**
	 * @return the default stock planning parameter
	 */
	BCcStockPlanningParameterEO getDefaultStockPlanningParameter();

	/**
	 * Gets stock planning parameter list
	 *
	 * @param aCarModelIdCollection car model id collection
	 * @param aCustomerCategoryIdCollection customer category id collection
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aActive active
	 * @return transport planning parameter list
	 */
	List<BCcStockPlanningParameterEO> getStockPlanningParameterListInTimePeriod(
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Date aValidSince,
			Date aValidUntil,
			Boolean aActive);

	/**
	 * Gets stock planning parameter list
	 *
	 * @param aActive active
	 * @return parameter list
	 */
	List<BCcStockPlanningParameterEO> getStockPlanningParameterList(Boolean aActive);

	/**
	 * Inserts new stock planning parameter
	 *
	 * @param aStockPlanningParameterEO New stock planning parameter EO
	 * @return new stock planning parameter
	 */
	BCcStockPlanningParameterEO insertStockPlanningParameter(BCcStockPlanningParameterEO aStockPlanningParameterEO);

	/**
	 * Deletes the stock planning parameter
	 *
	 * @param aStockPlanningParameterEO Stock Planning Parameter EO
	 */
	void deleteStockPlanningParameter(BCcStockPlanningParameterEO aStockPlanningParameterEO);

	/**
	 * @return generates code
	 */
	String generateStockPlanningParameterCode();

	/**
	 * Inserts stock planning parameter car model
	 *
	 * @param aStockPlanningParameterCarModelEO stock planning parameter car model
	 * @return new stock planning parameter car model
	 */
	BCcStockPlanningParameterCarModelEO insertStockPlanningParameterCarModel(BCcStockPlanningParameterCarModelEO aStockPlanningParameterCarModelEO);

	/**
	 * Deletes the stock planning parameter car model
	 *
	 * @param aStockPlanningParameterCarModelEO stock Planning Parameter car model EO
	 */
	void deleteStockPlanningParameterCarModel(BCcStockPlanningParameterCarModelEO aStockPlanningParameterCarModelEO);

	/**
	 * Inserts stock planning parameter customer category
	 *
	 * @param aStockPlanningParameterCustomerCategoryEO stock planning parameter customer category
	 * @return new stock planning parameter customer category
	 */
	BCcStockPlanningParameterCustomerCategoryEO insertStockPlanningParameterCustomerCategory(BCcStockPlanningParameterCustomerCategoryEO aStockPlanningParameterCustomerCategoryEO);

	/**
	 * Deletes the stock planning parameter customer category
	 *
	 * @param aStockPlanningParameterCustomerCategoryEO stock Planning Parameter customer category EO
	 */
	void deleteStockPlanningParameterCustomerCategory(BCcStockPlanningParameterCustomerCategoryEO aStockPlanningParameterCustomerCategoryEO);

	/**
	 * Inserts stock planning parameter history EO
	 *
	 * @param aStockPlanningParameterHistoryEO EO to insert
	 * @return reloaded EO
	 */
	BCcStockPlanningParameterHistoryEO insertStockPlanningParameterHistory(BCcStockPlanningParameterHistoryEO aStockPlanningParameterHistoryEO);

	/**
	 * Inserts stock planning parameter car model history
	 *
	 * @param aStockPlanningParameterCarModelHistoryEO stock planning parameter car model history
	 * @return reloaded EO
	 */
	BCcStockPlanningParameterCarModelHistoryEO insertStockPlanningParameterCarModelHistory(BCcStockPlanningParameterCarModelHistoryEO aStockPlanningParameterCarModelHistoryEO);

	/**
	 * Inserts stock planning parameter customer category history
	 *
	 * @param aStockPlanningParameterCustomerCategoryHistoryEO stock planning parameter customer category history
	 * @return reloaded EO
	 */
	BCcStockPlanningParameterCustomerCategoryHistoryEO insertStockPlanningParameterCustomerCategoryHistory(
			BCcStockPlanningParameterCustomerCategoryHistoryEO aStockPlanningParameterCustomerCategoryHistoryEO);

	/**
	 * Gets the list of currently filtered stock planning parameters
	 *
	 * @param aDataFilter data filter
	 * @return the stock planning parameter list
	 */
	List<BCiStockPlanningParameterItemOTO> getStockPlanningParameterItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the number of the currently filtered stock planning parameters
	 *
	 * @param aDataFilter data filter
	 * @return the number of the currently filtered stock planning parameters
	 */
	Long getStockPlanningParameterCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Correction Planning Parameter
	 *
	 * @param aCorrectionPlanningParameterId correction planning parameter id
	 * @param aLockMode lock mode
	 * @return correction planning parameter EO
	 */
	BCcCorrectionPlanningParameterEO getCorrectionPlanningParameter(BCcDataId aCorrectionPlanningParameterId, LockMode aLockMode);

	/**
	 * Finds correction planning parameter correction planning parameter
	 *
	 * @param aPlanningParameterDiscriminator the planning parameter discriminator
	 * @param aPlanningParameterType the planning parameter type
	 * @param aCustomerCategoryId the customer category id
	 * @param aNadinAction the nadin action
	 * @param aPrCode the pr code
	 * @param aCarModelCode the car model code
	 * @param aCarModelExtensionCode the car model extension
	 * @param aRelevantDate the relevant date
	 * @param aActive the active
	 * @return the correction planning parameter EO or null
	 */
	BCcCorrectionPlanningParameterEO findCorrectionPlanningParameter(
			BCnPlanningParameterDiscriminator aPlanningParameterDiscriminator,
			BCnPlanningParameterType aPlanningParameterType,
			BCcDataId aCustomerCategoryId,
			String aNadinAction,
			String aPrCode,
			String aCarModelCode,
			String aCarModelExtensionCode,
			Date aRelevantDate,
			boolean aActive);

	/**
	 * Gets correction planning parameter list
	 *
	 * @param aPlanningParameterDiscriminator planning parameter discriminator
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPrCodeCollection pr code collection
	 * @param aCustomerCategoryIdCollection customer category id collection
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aActive active
	 * @return correction planning parameter list
	 */
	List<BCcCorrectionPlanningParameterEO> findCorrectionPlanningParameterListInTimePeriod(
			BCnPlanningParameterDiscriminator aPlanningParameterDiscriminator,
			Collection<String> aNadinActionCodeCollection,
			Collection<String> aPrCodeCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Date aValidSince,
			Date aValidUntil,
			Boolean aActive);

	/**
	 * @param aActive active
	 * @param aPlanningParameterDiscriminator discriminator
	 * @return planning parameter list
	 */
	List<BCcCorrectionPlanningParameterEO> getCorrectionPlanningParameterList(
			Boolean aActive,
			BCnPlanningParameterDiscriminator aPlanningParameterDiscriminator);

	/**
	 * Inserts correction planning parameter
	 *
	 * @param aCorrectionPlanningParameterEO correction planning parameter EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterEO insertCorrectionPlanningParameter(BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO);

	/**
	 * Deletes stock planning parameter
	 *
	 * @param aStockPlanningParameterEO stock planning parameter EO to delete
	 */
	void deleteCorrectionPlanningParameter(BCcCorrectionPlanningParameterEO aStockPlanningParameterEO);

	/**
	 * @return generates code
	 */
	String generateCorrectionPlanningParameterCode();

	/**
	 * Gets the list of currently filtered correction planning parameters
	 *
	 * @param aDataFilter data filter
	 * @return the correction planning parameter list
	 */
	List<BCiCorrectionPlanningParameterItemOTO> getCorrectionPlanningParameterItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the number of the currently filtered correction planning parameters
	 *
	 * @param aDataFilter data filter
	 * @return the number of the currently filtered correction planning parameters
	 */
	Long getCorrectionPlanningParameterCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts correction planning parameter history
	 *
	 * @param aCorrectionPlanningParameterHistoryEO correction planning parameter history EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterHistoryEO insertCorrectionPlanningParameterHistory(BCcCorrectionPlanningParameterHistoryEO aCorrectionPlanningParameterHistoryEO);

	/**
	 * Inserts correction planning parameter nadin action
	 *
	 * @param aCorrectionPlanningParameterNadinActionEO correction planning parameter nadin action EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterNadinActionEO insertCorrectionPlanningParameterNadinAction(BCcCorrectionPlanningParameterNadinActionEO aCorrectionPlanningParameterNadinActionEO);

	/**
	 * Deletes correction planning parameter nadin action
	 *
	 * @param aCorrectionPlanningParameterNadinActionEO correction planning parameter nadin action EO to delete
	 */
	void deleteCorrectionPlanningParameterNadinAction(BCcCorrectionPlanningParameterNadinActionEO aCorrectionPlanningParameterNadinActionEO);

	/**
	 * Inserts correction planning parameter nadin action history
	 *
	 * @param aCorrectionPlanningParameterNadinActionHistoryEO correction planning parameter nadin action history EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterNadinActionHistoryEO insertCorrectionPlanningParameterNadinActionHistory(
			BCcCorrectionPlanningParameterNadinActionHistoryEO aCorrectionPlanningParameterNadinActionHistoryEO);

	/**
	 * Inserts correction planning parameter pr code
	 *
	 * @param aCorrectionPlanningParameterPrCodeEO correction planning parameter pr code EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterPrCodeEO insertCorrectionPlanningParameterPrCode(
			BCcCorrectionPlanningParameterPrCodeEO aCorrectionPlanningParameterPrCodeEO);

	/**
	 * Deletes correction planning parameter pr code
	 *
	 * @param aCorrectionPlanningParameterPrCodeEO correction planning pr code EO to delete
	 */
	void deleteCorrectionPlanningParameterPrCode(BCcCorrectionPlanningParameterPrCodeEO aCorrectionPlanningParameterPrCodeEO);

	/**
	 * @return pr codes
	 */
	List<String> getCorrectionPlanningParameterPrCodeValueList();

	/**
	 * Inserts correction planning parameter pr code history
	 *
	 * @param aCorrectionPlanningParameterPrCodeHistoryEO correction planning parameter pr code history EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterPrCodeHistoryEO insertCorrectionPlanningParameterPrCodeHistory(
			BCcCorrectionPlanningParameterPrCodeHistoryEO aCorrectionPlanningParameterPrCodeHistoryEO);

	/**
	 * Inserts correction planning parameter customer category
	 *
	 * @param aCorrectionPlanningParameterCustomerCategoryEO correction planning parameter customer category EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterCustomerCategoryEO insertCorrectionPlanningParameterCustomerCategory(
			BCcCorrectionPlanningParameterCustomerCategoryEO aCorrectionPlanningParameterCustomerCategoryEO);

	/**
	 * Deletes correction planning parameter customer category
	 *
	 * @param aCorrectionPlanningParameterCustomerCategoryEO correction planning parameter customer category EO to delete
	 */
	void deleteCorrectionPlanningParameterCustomerCategory(
			BCcCorrectionPlanningParameterCustomerCategoryEO aCorrectionPlanningParameterCustomerCategoryEO);

	/**
	 * Inserts correction planning parameter customer category history
	 *
	 * @param aCorrectionPlanningParameterCustomerCategoryHistoryEO correction planning parameter customer category history EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterCustomerCategoryHistoryEO insertCorrectionPlanningParameterCustomerCategoryHistory(
			BCcCorrectionPlanningParameterCustomerCategoryHistoryEO aCorrectionPlanningParameterCustomerCategoryHistoryEO);

	/**
	 * Inserts correction planning parameter car model
	 *
	 * @param aCorrectionPlanningParameterCarModelEO correction planning parameter car model EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterCarModelEO insertCorrectionPlanningParameterCarModel(
			BCcCorrectionPlanningParameterCarModelEO aCorrectionPlanningParameterCarModelEO);

	/**
	 * Deletes correction planning parameter car model
	 *
	 * @param aCorrectionPlanningParameterCarModelEO correction planning parameter car model EO to delete
	 */
	void deleteCorrectionPlanningParameterCarModel(
			BCcCorrectionPlanningParameterCarModelEO aCorrectionPlanningParameterCarModelEO);

	/**
	 * Inserts correction planning parameter car model history
	 *
	 * @param aCorrectionPlanningParameterCarModelHistoryEO correction planning parameter car model history EO to insert
	 * @return reloaded EO
	 */
	BCcCorrectionPlanningParameterCarModelHistoryEO insertCorrectionPlanningParameterCarModelHistory(
			BCcCorrectionPlanningParameterCarModelHistoryEO aCorrectionPlanningParameterCarModelHistoryEO);
}
