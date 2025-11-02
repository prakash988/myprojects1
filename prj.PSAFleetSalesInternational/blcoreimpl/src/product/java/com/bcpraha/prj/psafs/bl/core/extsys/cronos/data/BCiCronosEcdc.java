package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCiCronosEcdc}
 * </p>
 * <p>
 * Description: Cronos ECDC
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2021 19:05
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosEcdc extends BCiExternalMarketMandantDependantData {

	/**
	 * Gets code mouvement.
	 *
	 * @return the code mouvement
	 */
	@CSVColumnMapping(names = "CODE_MOUVEMENT", ord = 1, wordLengths = 4)
	BCnExternalCronosDataType getCodeMouvement();

	/**
	 * Gets brand id.
	 *
	 * @return the brand id
	 */
	@CSVColumnMapping(names = "BRAND_ID", ord = 2, wordLengths = 2)
	String getBrandId();

	/**
	 * Gets country id.
	 *
	 * @return the country id
	 */
	@CSVColumnMapping(names = "COUNTRY_ID", ord = 3, wordLengths = 2)
	String getCountryId();

	/**
	 * Gets co en code.
	 *
	 * @return the co en code
	 */
	@CSVColumnMapping(names = "CO_EN_CODE", ord = 4, wordLengths = 6)
	String getCoEnCode();

	/**
	 * Gets fecc numlivia.
	 *
	 * @return the fecc numlivia
	 */
	@CSVColumnMapping(names = "FECC-NUMLIVIA", ord = 5, wordLengths = 7)
	String getFeccNumlivia();

	/**
	 * Gets co number.
	 *
	 * @return the co number
	 */
	@CSVColumnMapping(names = "CO_NUMBER", ord = 6, wordLengths = 8)
	String getCoNumber();

	/**
	 * Gets fecc numsvp.
	 *
	 * @return the fecc numsvp
	 */
	@CSVColumnMapping(names = "FECC-NUMSVP", ord = 7, wordLengths = 6)
	String getFeccNumsvp();

	/**
	 * Gets cn last name.
	 *
	 * @return the cn last name
	 */
	@CSVColumnMapping(names = "CN_LAST_NAME", ord = 8, wordLengths = 32)
	String getCnLastName();

	/**
	 * Gets vt family code.
	 *
	 * @return the vt family code
	 */
	@CSVColumnMapping(names = "VT_FAMILY_CODE", ord = 9, wordLengths = 4)
	String getVtFamilyCode();

	/**
	 * Gets vt body code.
	 *
	 * @return the vt body code
	 */
	@CSVColumnMapping(names = "VT_BODY_CODE", ord = 10, wordLengths = 2)
	String getVtBodyCode();

	/**
	 * Gets vt badge code.
	 *
	 * @return the vt badge code
	 */
	@CSVColumnMapping(names = "VT_BADGE_CODE", ord = 11, wordLengths = 1)
	String getVtBadgeCode();

	/**
	 * Gets vt engine code.
	 *
	 * @return the vt engine code
	 */
	@CSVColumnMapping(names = "VT_ENGINE_CODE", ord = 12, wordLengths = 2)
	String getVtEngineCode();

	/**
	 * Gets vt gearbox code.
	 *
	 * @return the vt gearbox code
	 */
	@CSVColumnMapping(names = "VT_GEARBOX_CODE", ord = 13, wordLengths = 1)
	String getVtGearboxCode();

	/**
	 * Gets vt base code.
	 *
	 * @return the vt base code
	 */
	@CSVColumnMapping(names = "VT_BASE_CODE", ord = 14, wordLengths = 2)
	String getVtBaseCode();

	/**
	 * Gets vt customer code.
	 *
	 * @return the vt customer code
	 */
	@CSVColumnMapping(names = "VT_CUSTOMER_CODE", ord = 15, wordLengths = 2)
	String getVtCustomerCode();

	/**
	 * Gets vt year code.
	 *
	 * @return the vt year code
	 */
	@CSVColumnMapping(names = "VT_YEAR_CODE", ord = 16, wordLengths = 2)
	String getVtYearCode();

	/**
	 * Gets vt paint code.
	 *
	 * @return the vt paint code
	 */
	@CSVColumnMapping(names = "VT_PAINT_CODE", ord = 17, wordLengths = 4)
	String getVtPaintCode();

	/**
	 * Gets vt trim code.
	 *
	 * @return the vt trim code
	 */
	@CSVColumnMapping(names = "VT_TRIM_CODE", ord = 18, wordLengths = 4)
	String getVtTrimCode();

	/**
	 * Gets filler 2.
	 *
	 * @return the filler 2
	 */
	@CSVColumnMapping(names = "FILLER", ord = 19, wordLengths = 4)
	BCiDataFiller getFiller2();

	/**
	 * Gets co creation date.
	 *
	 * @return the co creation date
	 */
	@CSVColumnMapping(names = "CO_CREATION_DATE", metadata = "yyyyMMdd", ord = 20, wordLengths = 8)
	Date getCoCreationDate();

	/**
	 * Gets co trade in.
	 *
	 * @return the co trade in
	 */
	@CSVColumnMapping(names = "CO_TRADE_IN", ord = 21, wordLengths = 1)
	String getCoTradeIn();

	/**
	 * Gets code vendeur.
	 *
	 * @return the code vendeur
	 */
	@CSVColumnMapping(names = "CODE_VENDEUR", ord = 22, wordLengths = 3)
	String getCodeVendeur();

	/**
	 * Gets co broker.
	 *
	 * @return the co broker
	 */
	@CSVColumnMapping(names = "CO_BROKER", ord = 23, wordLengths = 6)
	String getCoBroker();

	/**
	 * Gets co origin.
	 *
	 * @return the co origin
	 */
	@CSVColumnMapping(names = "CO_ORIGIN", ord = 24, wordLengths = 1)
	String getCoOrigin();

	/**
	 * Gets typutil.
	 *
	 * @return the typutil
	 */
	@CSVColumnMapping(names = "TYPUTIL", ord = 25, wordLengths = 1)
	String getTyputil();

	/**
	 * Gets vt equipments flat 4.
	 *
	 * @return the vt equipments flat 4
	 */
	@CSVColumnMapping(names = "VT_EQUIPMENTS_FLAT4", ord = 26, wordLengths = 100)
	String getVtEquipmentsFlat4();

	/**
	 * Gets vt commercial.
	 *
	 * @return the vt commercial
	 */
	@CSVColumnMapping(names = "VT_COMMERCIAL", ord = 27, wordLengths = 1)
	String getVtCommercial();

	/**
	 * Gets fecc libmoteur.
	 *
	 * @return the fecc libmoteur
	 */
	@CSVColumnMapping(names = "FECC-LIBMOTEUR", ord = 28, wordLengths = 4)
	String getFeccLibmoteur();

	/**
	 * Gets fecc codop 1.
	 *
	 * @return the fecc codop 1
	 */
	@CSVColumnMapping(names = "FECC-CODOP1", ord = 29, wordLengths = 10)
	String getFeccCodop1();

	/**
	 * Gets fecc codop 2.
	 *
	 * @return the fecc codop 2
	 */
	@CSVColumnMapping(names = "FECC-CODOP2", ord = 30, wordLengths = 10)
	String getFeccCodop2();

	/**
	 * Gets fecc codop 3.
	 *
	 * @return the fecc codop 3
	 */
	@CSVColumnMapping(names = "FECC-CODOP3", ord = 31, wordLengths = 10)
	String getFeccCodop3();

	/**
	 * Gets fecc codop 4.
	 *
	 * @return the fecc codop 4
	 */
	@CSVColumnMapping(names = "FECC-CODOP4", ord = 32, wordLengths = 10)
	String getFeccCodop4();

	/**
	 * Gets fecc codop 5.
	 *
	 * @return the fecc codop 5
	 */
	@CSVColumnMapping(names = "FECC-CODOP5", ord = 33, wordLengths = 10)
	String getFeccCodop5();

	/**
	 * Gets fecc origop 1.
	 *
	 * @return the fecc origop 1
	 */
	@CSVColumnMapping(names = "FECC-ORIGOP1", ord = 34, wordLengths = 1)
	String getFeccOrigop1();

	/**
	 * Gets fecc origop 2.
	 *
	 * @return the fecc origop 2
	 */
	@CSVColumnMapping(names = "FECC-ORIGOP2", ord = 35, wordLengths = 1)
	String getFeccOrigop2();

	/**
	 * Gets fecc origop 3.
	 *
	 * @return the fecc origop 3
	 */
	@CSVColumnMapping(names = "FECC-ORIGOP3", ord = 36, wordLengths = 1)
	String getFeccOrigop3();

	/**
	 * Gets fecc origop 4.
	 *
	 * @return the fecc origop 4
	 */
	@CSVColumnMapping(names = "FECC-ORIGOP4", ord = 37, wordLengths = 1)
	String getFeccOrigop4();

	/**
	 * Gets fecc origop 5.
	 *
	 * @return the fecc origop 5
	 */
	@CSVColumnMapping(names = "FECC-ORIGOP5", ord = 38, wordLengths = 1)
	String getFeccOrigop5();

	/**
	 * Gets remise pourcen.
	 *
	 * @return the remise pourcen
	 */
	@CSVColumnMapping(names = "REMISE_POURCEN", ord = 39, wordLengths = 5)
	String getRemisePourcen();

	/**
	 * Gets co discount.
	 *
	 * @return the co discount
	 */
	@CSVColumnMapping(names = "CO_DISCOUNT", ord = 40, wordLengths = 12)
	String getCoDiscount();

	/**
	 * Gets filler 1.
	 *
	 * @return the filler 1
	 */
	@CSVColumnMapping(names = "FILLER", ord = 41, wordLengths = 8)
	BCiDataFiller getFiller1();

	/**
	 * Gets co promotion code 1.
	 *
	 * @return the co promotion code 1
	 */
	@CSVColumnMapping(names = "CO_PROMOTION_CODE1", ord = 42, wordLengths = 2)
	String getCoPromotionCode1();

	/**
	 * Gets co promotion code 2.
	 *
	 * @return the co promotion code 2
	 */
	@CSVColumnMapping(names = "CO_PROMOTION_CODE2", ord = 43, wordLengths = 2)
	String getCoPromotionCode2();

	/**
	 * Gets co dis channel.
	 *
	 * @return the co dis channel
	 */
	@CSVColumnMapping(names = "CO_DIS_CHANNEL", ord = 44, wordLengths = 30)
	String getCoDisChannel();

	/**
	 * Gets dis libelle.
	 *
	 * @return the dis libelle
	 */
	@CSVColumnMapping(names = "DIS_LIBELLE", ord = 45, wordLengths = 30)
	String getDisLibelle();

	/**
	 * Gets co sub dis channel.
	 *
	 * @return the co sub dis channel
	 */
	@CSVColumnMapping(names = "CO_SUB_DIS_CHANNEL", ord = 46, wordLengths = 30)
	String getCoSubDisChannel();

	/**
	 * Gets subdis libelle.
	 *
	 * @return the subdis libelle
	 */
	@CSVColumnMapping(names = "SUBDIS_LIBELLE", ord = 47, wordLengths = 30)
	String getSubdisLibelle();

	/**
	 * Gets co ssub dis chan.
	 *
	 * @return the co ssub dis chan
	 */
	@CSVColumnMapping(names = "CO_SSUB_DIS_CHAN", ord = 48, wordLengths = 30)
	String getCoSsubDisChan();

	/**
	 * Gets ssubdis libelle.
	 *
	 * @return the ssubdis libelle
	 */
	@CSVColumnMapping(names = "SSUBDIS_LIBELLE", ord = 49, wordLengths = 30)
	String getSsubdisLibelle();

	/**
	 * Gets vt equipments 4.
	 *
	 * @return the vt equipments 4
	 */
	@CSVColumnMapping(names = "VT_EQUIPMENTS4", ord = 50, wordLengths = 100)
	String getVtEquipments4();

	/**
	 * Gets fecc numprot.
	 *
	 * @return the fecc numprot
	 */
	@CSVColumnMapping(names = "FECC-NUMPROT", ord = 51, wordLengths = 30)
	String getFeccNumprot();

	/**
	 * Gets fecc numligprot.
	 *
	 * @return the fecc numligprot
	 */
	@CSVColumnMapping(names = "FECC-NUMLIGPROT", ord = 52, wordLengths = 30)
	String getFeccNumligprot();

	/**
	 * Gets co acquisition type.
	 *
	 * @return the co acquisition type
	 */
	@CSVColumnMapping(names = "CO_ACQUISITION_TYPE", ord = 53, wordLengths = 1)
	String getCoAcquisitionType();

	@Override
	default String getMandantCode() {
		return getBrandId();
	}

	@Override
	default String getMarketCode() {
		return getCountryId();
	}
}
