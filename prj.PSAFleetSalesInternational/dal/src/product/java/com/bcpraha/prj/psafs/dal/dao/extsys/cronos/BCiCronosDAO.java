package com.bcpraha.prj.psafs.dal.dao.extsys.cronos;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosAf1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf2xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf5xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCr1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosDp1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosDt1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosEcdcEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosEn1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosLa1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosLo1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosTi1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosVe1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcExternalCronosSaleEO;

/**
 * <p>
 * Title: {@link BCiCronosDAO}
 * </p>
 * <p>
 * Description: CRONOS DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2021 10:21
 */
public interface BCiCronosDAO extends BCiCommonDAO {

	/**
	 * Finds cronos af1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aNumAff num aff
	 * @return cronos af1x
	 */
	BCcCronosAf1xEO findCronosAf1x(BCcDataId aMarketMandantId, String aNumAff);

	/**
	 * Insert cronos af1x
	 *
	 * @param aCronosAf1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosAf1xEO insertCronosAf1x(BCcCronosAf1xEO aCronosAf1xEO);

	/**
	 * Finds cronos cf1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCcf ccf
	 * @return cronos cf1x
	 */
	BCcCronosCf1xEO findCronosCf1x(BCcDataId aMarketMandantId, String aCcf);

	/**
	 * Insert cronos cf1x
	 *
	 * @param aCronosCf1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosCf1xEO insertCronosCf1x(BCcCronosCf1xEO aCronosCf1xEO);

	/**
	 * Finds cronos cf2x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCcf num aff
	 * @param aType type
	 * @return cronos cf2x
	 */
	BCcCronosCf2xEO findCronosCf2x(BCcDataId aMarketMandantId, String aCcf, String aType);

	/**
	 * Insert cronos cf2x
	 *
	 * @param aCronosCf2xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosCf2xEO insertCronosCf2x(BCcCronosCf2xEO aCronosCf2xEO);

	/**
	 * Finds cronos cf5x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCcf num cff
	 * @param aLcdvCode lcdv code
	 * @return cronos cf5x
	 */
	BCcCronosCf5xEO findCronosCf5x(BCcDataId aMarketMandantId, String aCcf, String aLcdvCode);

	/**
	 * Gets cronos CF5X list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aOrderNumber order number
	 * @param aIsDeleted is deleted
	 * @return Cronos CF5X list
	 */
	List<BCcCronosCf5xEO> getCronosCf5xList(BCcDataId aMarketMandantId, String aOrderNumber, Boolean aIsDeleted);

	/**
	 * Insert cronos cf5x
	 *
	 * @param aCronosCf5xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosCf5xEO insertCronosCf5x(BCcCronosCf5xEO aCronosCf5xEO);

	/**
	 * Finds cronos cr1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aNumCar num car
	 * @return cronos cr1x
	 */
	BCcCronosCr1xEO findCronosCr1x(BCcDataId aMarketMandantId, String aNumCar);

	/**
	 * Insert cronos cr1x
	 *
	 * @param aCronosCr1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosCr1xEO insertCronosCr1x(BCcCronosCr1xEO aCronosCr1xEO);

	/**
	 * Finds cronos dp1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aDpId dp id
	 * @return cronos dp1x
	 */
	BCcCronosDp1xEO findCronosDp1x(BCcDataId aMarketMandantId, String aDpId);

	/**
	 * Insert cronos dp1x
	 *
	 * @param aCronosDp1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosDp1xEO insertCronosDp1x(BCcCronosDp1xEO aCronosDp1xEO);

	/**
	 * Finds cronos dt1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aDtId dt id
	 * @return cronos dt1x
	 */
	BCcCronosDt1xEO findCronosDt1x(BCcDataId aMarketMandantId, String aDtId);

	/**
	 * Insert cronos dt1x
	 *
	 * @param aCronosDt1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosDt1xEO insertCronosDt1x(BCcCronosDt1xEO aCronosDt1xEO);

	/**
	 * Finds cronos en1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCodeEnti code enti
	 * @return cronos en1x
	 */
	BCcCronosEn1xEO findCronosEn1x(BCcDataId aMarketMandantId, String aCodeEnti);

	/**
	 * Insert cronos en1x
	 *
	 * @param aCronosEn1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosEn1xEO insertCronosEn1x(BCcCronosEn1xEO aCronosEn1xEO);

	/**
	 * Finds cronos la1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aNumAff num aff
	 * @param aNumLigAff num lig aff
	 * @return cronos la1x
	 */
	BCcCronosLa1xEO findCronosLa1x(BCcDataId aMarketMandantId, String aNumAff, String aNumLigAff);

	/**
	 * Insert cronos la1x
	 *
	 * @param aCronosLa1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosLa1xEO insertCronosLa1x(BCcCronosLa1xEO aCronosLa1xEO);

	/**
	 * Finds cronos lo1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aNumAff num aff
	 * @param aNumLotAff lot aff
	 * @return cronos lo1x
	 */
	BCcCronosLo1xEO findCronosLo1x(BCcDataId aMarketMandantId, String aNumAff, String aNumLotAff);

	/**
	 * Insert cronos lo1x
	 *
	 * @param aCronosLo1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosLo1xEO insertCronosLo1x(BCcCronosLo1xEO aCronosLo1xEO);

	/**
	 * Finds cronos ti1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aId num aff
	 * @param aOption option
	 * @return cronos ti1x
	 */
	BCcCronosTi1xEO findCronosTi1x(BCcDataId aMarketMandantId, String aId, String aOption);

	/**
	 * Insert cronos ti1x
	 *
	 * @param aCronosTi1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosTi1xEO insertCronosTi1x(BCcCronosTi1xEO aCronosTi1xEO);

	/**
	 * Finds cronos ve1x
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCar car
	 * @return cronos ve1x
	 */
	BCcCronosVe1xEO findCronosVe1x(BCcDataId aMarketMandantId, String aCar);

	/**
	 * Insert cronos ve1x
	 *
	 * @param aCronosVe1xEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosVe1xEO insertCronosVe1x(BCcCronosVe1xEO aCronosVe1xEO);

	/**
	 * Finds cronos ecdc
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCoNumber co number
	 * @return cronos ecdc
	 */
	BCcCronosEcdcEO findCronosEcdc(BCcDataId aMarketMandantId, String aCoNumber);

	/**
	 * Insert cronos ecdc
	 *
	 * @param aCronosEcdcEO the EO to insert
	 * @return the inserted EO
	 */
	BCcCronosEcdcEO insertCronosEcdc(BCcCronosEcdcEO aCronosEcdcEO);

	/**
	 * @param aCronosCf1xId the cronos cf1x id
	 * @return external cronos sale EO
	 */
	BCcExternalCronosSaleEO getExternalCronosSale(BCcDataId aCronosCf1xId);

	/**
	 * Finds external cronsos sale
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aOrderNumber order number
	 * @return external crons sale
	 */
	BCcExternalCronosSaleEO findExternalCronosSale(BCcDataId aMarketMandantId, String aOrderNumber);

	/**
	 * Gets external cronos sale list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aExternalSystemLogIdCollection the external system log id collection
	 * @param aIncludeNotExistingSales include not existing sales
	 * @param aSalesCreateDate sales create date
	 * @param aSalesDate sales date
	 * @param aIsVin Indicates whether the VIN exists or not
	 * @param aLastCronosCf1xId the last cronos cf1xid
	 * @param aRecordCount record count
	 * @return the external cronos sale list
	 */
	List<BCcExternalCronosSaleEO> getExternalCronosSaleList(
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingSales,
			BCcDateRange aSalesCreateDate,
			BCcDateRange aSalesDate,
			Boolean aIsVin,
			BCcDataId aLastCronosCf1xId,
			Integer aRecordCount);

	/**
	 * Gets external cronos sale list
	 *
	 * @param aExternalSystemLogIdCollection the external system log id collection
	 * @param aIncludeNotExistingSales include not existing sales
	 * @return the external cronos sale list
	 */
	Map<BCcDataId, Integer> getMarketMandantExternalCronosSaleCountMap(
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingSales);

	/**
	 * Gets external cronos sale id list
	 *
	 * @param aExternalSystemLogId the external system log id
	 * @param aIncludeNotExistingSales include not existing sales
	 * @param aLastCronosCf1xId the last cronos cf1xid
	 * @param aRecordCount record count
	 * @return id list
	 */
	List<BCcDataId> getExternalCronosSaleIdList(
			BCcDataId aExternalSystemLogId,
			Boolean aIncludeNotExistingSales,
			BCcDataId aLastCronosCf1xId,
			Integer aRecordCount);

	/**
	 * Gets the external cronos sales list
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aOrderNumberSet the order number set
	 * @return the external cronos sales list
	 */
	List<BCcExternalCronosSaleEO> getExternalCronosSaleList(BCcDataId aMarketMandantId, Set<String> aOrderNumberSet);

}
